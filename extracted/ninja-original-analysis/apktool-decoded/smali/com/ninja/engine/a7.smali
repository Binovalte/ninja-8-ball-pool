.class public Lcom/ninja/engine/a7;
.super Lcom/ninja/engine/c7;
.source "SourceFile"


# static fields
.field public static final Oooo:I = -0x1

.field public static final Oooo0oo:Ljava/lang/String; = "FadeMove"

.field public static final OoooO:I = 0x3

.field public static final OoooO0:I = 0x1

.field public static final OoooO00:I = 0x0

.field public static final OoooO0O:I = 0x2

.field public static final OoooOO0:I = -0x1


# instance fields
.field public Oooo0:I

.field public Oooo00O:F

.field public Oooo00o:I

.field public Oooo0O0:I

.field public Oooo0OO:I

.field public Oooo0o:I

.field public Oooo0o0:Z

.field public Oooo0oO:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/c7;-><init>(Landroid/content/Context;)V

    const p1, 0x3dcccccd    # 0.1f

    iput p1, p0, Lcom/ninja/engine/a7;->Oooo00O:F

    const/16 p1, 0x31

    iput p1, p0, Lcom/ninja/engine/a7;->Oooo00o:I

    const/16 p1, 0x32

    iput p1, p0, Lcom/ninja/engine/a7;->Oooo0:I

    const/4 p1, 0x0

    iput p1, p0, Lcom/ninja/engine/a7;->Oooo0O0:I

    iput p1, p0, Lcom/ninja/engine/a7;->Oooo0OO:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/ninja/engine/a7;->Oooo0o0:Z

    const/4 p1, -0x1

    iput p1, p0, Lcom/ninja/engine/a7;->Oooo0o:I

    iput p1, p0, Lcom/ninja/engine/a7;->Oooo0oO:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/c7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const v0, 0x3dcccccd    # 0.1f

    iput v0, p0, Lcom/ninja/engine/a7;->Oooo00O:F

    const/16 v0, 0x31

    iput v0, p0, Lcom/ninja/engine/a7;->Oooo00o:I

    const/16 v0, 0x32

    iput v0, p0, Lcom/ninja/engine/a7;->Oooo0:I

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/a7;->Oooo0O0:I

    iput v0, p0, Lcom/ninja/engine/a7;->Oooo0OO:I

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/a7;->Oooo0o0:Z

    const/4 v0, -0x1

    iput v0, p0, Lcom/ninja/engine/a7;->Oooo0o:I

    iput v0, p0, Lcom/ninja/engine/a7;->Oooo0oO:I

    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/a7;->Oooo0o(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/c7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const p3, 0x3dcccccd    # 0.1f

    iput p3, p0, Lcom/ninja/engine/a7;->Oooo00O:F

    const/16 p3, 0x31

    iput p3, p0, Lcom/ninja/engine/a7;->Oooo00o:I

    const/16 p3, 0x32

    iput p3, p0, Lcom/ninja/engine/a7;->Oooo0:I

    const/4 p3, 0x0

    iput p3, p0, Lcom/ninja/engine/a7;->Oooo0O0:I

    iput p3, p0, Lcom/ninja/engine/a7;->Oooo0OO:I

    const/4 p3, 0x1

    iput-boolean p3, p0, Lcom/ninja/engine/a7;->Oooo0o0:Z

    const/4 p3, -0x1

    iput p3, p0, Lcom/ninja/engine/a7;->Oooo0o:I

    iput p3, p0, Lcom/ninja/engine/a7;->Oooo0oO:I

    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/a7;->Oooo0o(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method private Oooo0o(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 5

    .line 1
    if-eqz p2, :cond_b

    .line 2
    .line 3
    sget-object v0, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0o0Oo0:[I

    .line 4
    .line 5
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    const/4 v0, 0x0

    .line 14
    const/4 v1, 0x0

    .line 15
    :goto_0
    if-ge v1, p2, :cond_8

    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0o0OoOO:I

    .line 22
    .line 23
    const/16 v4, 0x63

    .line 24
    .line 25
    if-ne v2, v3, :cond_0

    .line 26
    .line 27
    iget v3, p0, Lcom/ninja/engine/a7;->Oooo00o:I

    .line 28
    .line 29
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    iput v2, p0, Lcom/ninja/engine/a7;->Oooo00o:I

    .line 34
    .line 35
    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    iput v2, p0, Lcom/ninja/engine/a7;->Oooo00o:I

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0o0Oo0o:I

    .line 47
    .line 48
    if-ne v2, v3, :cond_1

    .line 49
    .line 50
    iget v3, p0, Lcom/ninja/engine/a7;->Oooo0:I

    .line 51
    .line 52
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    iput v2, p0, Lcom/ninja/engine/a7;->Oooo0:I

    .line 57
    .line 58
    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    iput v2, p0, Lcom/ninja/engine/a7;->Oooo0:I

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0o0Ooo0:I

    .line 70
    .line 71
    if-ne v2, v3, :cond_2

    .line 72
    .line 73
    iget v3, p0, Lcom/ninja/engine/a7;->Oooo0O0:I

    .line 74
    .line 75
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    iput v2, p0, Lcom/ninja/engine/a7;->Oooo0O0:I

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0oOOoOO:I

    .line 83
    .line 84
    if-ne v2, v3, :cond_3

    .line 85
    .line 86
    iget v3, p0, Lcom/ninja/engine/a7;->Oooo0OO:I

    .line 87
    .line 88
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    iput v2, p0, Lcom/ninja/engine/a7;->Oooo0OO:I

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0o0Oo0O:I

    .line 96
    .line 97
    if-ne v2, v3, :cond_4

    .line 98
    .line 99
    iget v3, p0, Lcom/ninja/engine/a7;->Oooo00O:F

    .line 100
    .line 101
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    iput v2, p0, Lcom/ninja/engine/a7;->Oooo00O:F

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_4
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0o0OoO:I

    .line 109
    .line 110
    if-ne v2, v3, :cond_5

    .line 111
    .line 112
    iget v3, p0, Lcom/ninja/engine/a7;->Oooo0oO:I

    .line 113
    .line 114
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    iput v2, p0, Lcom/ninja/engine/a7;->Oooo0oO:I

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_5
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0o0OoOo:I

    .line 122
    .line 123
    if-ne v2, v3, :cond_6

    .line 124
    .line 125
    iget-boolean v3, p0, Lcom/ninja/engine/a7;->Oooo0o0:Z

    .line 126
    .line 127
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    iput-boolean v2, p0, Lcom/ninja/engine/a7;->Oooo0o0:Z

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_6
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0oOooOO:I

    .line 135
    .line 136
    if-ne v2, v3, :cond_7

    .line 137
    .line 138
    iget v3, p0, Lcom/ninja/engine/a7;->Oooo0o:I

    .line 139
    .line 140
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    iput v2, p0, Lcom/ninja/engine/a7;->Oooo0o:I

    .line 145
    .line 146
    :cond_7
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 147
    .line 148
    goto/16 :goto_0

    .line 149
    .line 150
    :cond_8
    iget p2, p0, Lcom/ninja/engine/a7;->Oooo00o:I

    .line 151
    .line 152
    iget v0, p0, Lcom/ninja/engine/a7;->Oooo0:I

    .line 153
    .line 154
    if-ne p2, v0, :cond_a

    .line 155
    .line 156
    if-lez p2, :cond_9

    .line 157
    .line 158
    add-int/lit8 p2, p2, -0x1

    .line 159
    .line 160
    iput p2, p0, Lcom/ninja/engine/a7;->Oooo00o:I

    .line 161
    .line 162
    goto :goto_2

    .line 163
    :cond_9
    add-int/lit8 v0, v0, 0x1

    .line 164
    .line 165
    iput v0, p0, Lcom/ninja/engine/a7;->Oooo0:I

    .line 166
    .line 167
    :cond_a
    :goto_2
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 168
    .line 169
    .line 170
    :cond_b
    return-void
.end method


# virtual methods
.method public OooO()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public OooO00o(Lcom/ninja/engine/m7;Ljava/util/HashMap;)V
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/m7;",
            "Ljava/util/HashMap<",
            "Landroid/view/View;",
            "Lcom/ninja/engine/Z6;",
            ">;)V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    .line 1
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    check-cast v2, Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {v0, v2}, Landroidx/constraintlayout/widget/OooO0OO;->OooOo(Landroidx/constraintlayout/widget/ConstraintLayout;)[Landroid/view/View;

    move-result-object v2

    if-nez v2, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Lcom/ninja/engine/oO0ooO0o;->OooO0o()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " views = null"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void

    :cond_0
    new-instance v3, Lcom/ninja/engine/ooooo000;

    invoke-direct {v3}, Lcom/ninja/engine/ooooo000;-><init>()V

    new-instance v4, Lcom/ninja/engine/ooooo000;

    invoke-direct {v4}, Lcom/ninja/engine/ooooo000;-><init>()V

    iget v5, v0, Lcom/ninja/engine/a7;->Oooo00O:F

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    const-string v6, "alpha"

    invoke-virtual {v3, v6, v5}, Lcom/ninja/engine/ooooo000;->OooOO0(Ljava/lang/String;Ljava/lang/Object;)V

    iget v5, v0, Lcom/ninja/engine/a7;->Oooo00O:F

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v4, v6, v5}, Lcom/ninja/engine/ooooo000;->OooOO0(Ljava/lang/String;Ljava/lang/Object;)V

    iget v5, v0, Lcom/ninja/engine/a7;->Oooo00o:I

    invoke-virtual {v3, v5}, Lcom/ninja/engine/ooooOoo;->OooO0oo(I)V

    iget v5, v0, Lcom/ninja/engine/a7;->Oooo0:I

    invoke-virtual {v4, v5}, Lcom/ninja/engine/ooooOoo;->OooO0oo(I)V

    new-instance v5, Lcom/ninja/engine/ooooooOO;

    invoke-direct {v5}, Lcom/ninja/engine/ooooooOO;-><init>()V

    iget v6, v0, Lcom/ninja/engine/a7;->Oooo00o:I

    invoke-virtual {v5, v6}, Lcom/ninja/engine/ooooOoo;->OooO0oo(I)V

    const/4 v6, 0x0

    invoke-virtual {v5, v6}, Lcom/ninja/engine/ooooooOO;->OooOoOO(I)V

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    const-string v8, "percentX"

    invoke-virtual {v5, v8, v7}, Lcom/ninja/engine/ooooooOO;->OooOO0(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    const-string v9, "percentY"

    invoke-virtual {v5, v9, v7}, Lcom/ninja/engine/ooooooOO;->OooOO0(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v7, Lcom/ninja/engine/ooooooOO;

    invoke-direct {v7}, Lcom/ninja/engine/ooooooOO;-><init>()V

    iget v10, v0, Lcom/ninja/engine/a7;->Oooo0:I

    invoke-virtual {v7, v10}, Lcom/ninja/engine/ooooOoo;->OooO0oo(I)V

    invoke-virtual {v7, v6}, Lcom/ninja/engine/ooooooOO;->OooOoOO(I)V

    const/4 v10, 0x1

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-virtual {v7, v8, v11}, Lcom/ninja/engine/ooooooOO;->OooOO0(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v7, v9, v8}, Lcom/ninja/engine/ooooooOO;->OooOO0(Ljava/lang/String;Ljava/lang/Object;)V

    iget v8, v0, Lcom/ninja/engine/a7;->Oooo0O0:I

    const/4 v9, 0x0

    if-lez v8, :cond_1

    new-instance v8, Lcom/ninja/engine/ooooo000;

    invoke-direct {v8}, Lcom/ninja/engine/ooooo000;-><init>()V

    new-instance v11, Lcom/ninja/engine/ooooo000;

    invoke-direct {v11}, Lcom/ninja/engine/ooooo000;-><init>()V

    iget v12, v0, Lcom/ninja/engine/a7;->Oooo0O0:I

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    const-string v13, "translationX"

    invoke-virtual {v8, v13, v12}, Lcom/ninja/engine/ooooo000;->OooOO0(Ljava/lang/String;Ljava/lang/Object;)V

    iget v12, v0, Lcom/ninja/engine/a7;->Oooo0:I

    invoke-virtual {v8, v12}, Lcom/ninja/engine/ooooOoo;->OooO0oo(I)V

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-virtual {v11, v13, v12}, Lcom/ninja/engine/ooooo000;->OooOO0(Ljava/lang/String;Ljava/lang/Object;)V

    iget v12, v0, Lcom/ninja/engine/a7;->Oooo0:I

    sub-int/2addr v12, v10

    invoke-virtual {v11, v12}, Lcom/ninja/engine/ooooOoo;->OooO0oo(I)V

    goto :goto_0

    :cond_1
    move-object v8, v9

    move-object v11, v8

    :goto_0
    iget v12, v0, Lcom/ninja/engine/a7;->Oooo0OO:I

    if-lez v12, :cond_2

    new-instance v9, Lcom/ninja/engine/ooooo000;

    invoke-direct {v9}, Lcom/ninja/engine/ooooo000;-><init>()V

    new-instance v12, Lcom/ninja/engine/ooooo000;

    invoke-direct {v12}, Lcom/ninja/engine/ooooo000;-><init>()V

    iget v13, v0, Lcom/ninja/engine/a7;->Oooo0OO:I

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    const-string v14, "translationY"

    invoke-virtual {v9, v14, v13}, Lcom/ninja/engine/ooooo000;->OooOO0(Ljava/lang/String;Ljava/lang/Object;)V

    iget v13, v0, Lcom/ninja/engine/a7;->Oooo0:I

    invoke-virtual {v9, v13}, Lcom/ninja/engine/ooooOoo;->OooO0oo(I)V

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-virtual {v12, v14, v13}, Lcom/ninja/engine/ooooo000;->OooOO0(Ljava/lang/String;Ljava/lang/Object;)V

    iget v13, v0, Lcom/ninja/engine/a7;->Oooo0:I

    sub-int/2addr v13, v10

    invoke-virtual {v12, v13}, Lcom/ninja/engine/ooooOoo;->OooO0oo(I)V

    goto :goto_1

    :cond_2
    move-object v12, v9

    :goto_1
    iget v13, v0, Lcom/ninja/engine/a7;->Oooo0oO:I

    const/4 v14, -0x1

    const/16 v17, 0x0

    if-ne v13, v14, :cond_a

    const/4 v13, 0x4

    new-array v14, v13, [I

    const/4 v13, 0x0

    :goto_2
    array-length v15, v2

    if-ge v13, v15, :cond_8

    aget-object v15, v2, v13

    invoke-virtual {v1, v15}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lcom/ninja/engine/Z6;

    if-nez v15, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {v15}, Lcom/ninja/engine/Z6;->OooOo00()F

    move-result v20

    invoke-virtual {v15}, Lcom/ninja/engine/Z6;->Oooo00O()F

    move-result v21

    sub-float v20, v20, v21

    invoke-virtual {v15}, Lcom/ninja/engine/Z6;->OooOo0()F

    move-result v21

    invoke-virtual {v15}, Lcom/ninja/engine/Z6;->Oooo00o()F

    move-result v15

    sub-float v21, v21, v15

    cmpg-float v15, v21, v17

    if-gez v15, :cond_4

    aget v15, v14, v10

    add-int/2addr v15, v10

    aput v15, v14, v10

    :cond_4
    cmpl-float v15, v21, v17

    if-lez v15, :cond_5

    aget v15, v14, v6

    add-int/2addr v15, v10

    aput v15, v14, v6

    :cond_5
    cmpl-float v15, v20, v17

    if-lez v15, :cond_6

    const/4 v15, 0x3

    aget v19, v14, v15

    add-int/lit8 v19, v19, 0x1

    aput v19, v14, v15

    :cond_6
    cmpg-float v15, v20, v17

    if-gez v15, :cond_7

    const/4 v15, 0x2

    aget v16, v14, v15

    add-int/lit8 v16, v16, 0x1

    aput v16, v14, v15

    :cond_7
    :goto_3
    add-int/lit8 v13, v13, 0x1

    goto :goto_2

    :cond_8
    aget v13, v14, v6

    move v15, v13

    const/4 v6, 0x4

    const/4 v13, 0x0

    :goto_4
    if-ge v10, v6, :cond_a

    aget v6, v14, v10

    if-ge v15, v6, :cond_9

    move v15, v6

    move v13, v10

    :cond_9
    add-int/lit8 v10, v10, 0x1

    const/4 v6, 0x4

    goto :goto_4

    :cond_a
    const/4 v6, 0x0

    :goto_5
    array-length v10, v2

    if-ge v6, v10, :cond_16

    aget-object v10, v2, v6

    invoke-virtual {v1, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/ninja/engine/Z6;

    if-nez v10, :cond_c

    :cond_b
    :goto_6
    move-object/from16 v1, p1

    const/4 v15, -0x1

    goto/16 :goto_a

    :cond_c
    invoke-virtual {v10}, Lcom/ninja/engine/Z6;->OooOo00()F

    move-result v14

    invoke-virtual {v10}, Lcom/ninja/engine/Z6;->Oooo00O()F

    move-result v15

    sub-float/2addr v14, v15

    invoke-virtual {v10}, Lcom/ninja/engine/Z6;->OooOo0()F

    move-result v15

    invoke-virtual {v10}, Lcom/ninja/engine/Z6;->Oooo00o()F

    move-result v18

    sub-float v15, v15, v18

    if-nez v13, :cond_f

    cmpl-float v15, v15, v17

    if-lez v15, :cond_d

    iget-boolean v15, v0, Lcom/ninja/engine/a7;->Oooo0o0:Z

    if-eqz v15, :cond_e

    cmpl-float v14, v14, v17

    if-nez v14, :cond_d

    goto :goto_7

    :cond_d
    const/4 v1, 0x3

    goto :goto_9

    :cond_e
    :goto_7
    const/4 v1, 0x3

    goto :goto_8

    :cond_f
    const/4 v1, 0x1

    if-ne v13, v1, :cond_10

    cmpg-float v15, v15, v17

    if-gez v15, :cond_d

    iget-boolean v15, v0, Lcom/ninja/engine/a7;->Oooo0o0:Z

    if-eqz v15, :cond_e

    cmpl-float v14, v14, v17

    if-nez v14, :cond_d

    goto :goto_7

    :cond_10
    const/4 v1, 0x2

    if-ne v13, v1, :cond_11

    cmpg-float v14, v14, v17

    if-gez v14, :cond_d

    iget-boolean v14, v0, Lcom/ninja/engine/a7;->Oooo0o0:Z

    if-eqz v14, :cond_e

    cmpl-float v14, v15, v17

    if-nez v14, :cond_d

    goto :goto_7

    :cond_11
    const/4 v1, 0x3

    if-ne v13, v1, :cond_12

    cmpl-float v14, v14, v17

    if-lez v14, :cond_12

    iget-boolean v14, v0, Lcom/ninja/engine/a7;->Oooo0o0:Z

    if-eqz v14, :cond_b

    cmpl-float v14, v15, v17

    if-nez v14, :cond_12

    :goto_8
    goto :goto_6

    :cond_12
    :goto_9
    iget v14, v0, Lcom/ninja/engine/a7;->Oooo0o:I

    const/4 v15, -0x1

    if-ne v14, v15, :cond_15

    invoke-virtual {v10, v3}, Lcom/ninja/engine/Z6;->OooO00o(Lcom/ninja/engine/ooooOoo;)V

    invoke-virtual {v10, v4}, Lcom/ninja/engine/Z6;->OooO00o(Lcom/ninja/engine/ooooOoo;)V

    invoke-virtual {v10, v5}, Lcom/ninja/engine/Z6;->OooO00o(Lcom/ninja/engine/ooooOoo;)V

    invoke-virtual {v10, v7}, Lcom/ninja/engine/Z6;->OooO00o(Lcom/ninja/engine/ooooOoo;)V

    iget v14, v0, Lcom/ninja/engine/a7;->Oooo0O0:I

    if-lez v14, :cond_13

    invoke-virtual {v10, v8}, Lcom/ninja/engine/Z6;->OooO00o(Lcom/ninja/engine/ooooOoo;)V

    invoke-virtual {v10, v11}, Lcom/ninja/engine/Z6;->OooO00o(Lcom/ninja/engine/ooooOoo;)V

    :cond_13
    iget v14, v0, Lcom/ninja/engine/a7;->Oooo0OO:I

    if-lez v14, :cond_14

    invoke-virtual {v10, v9}, Lcom/ninja/engine/Z6;->OooO00o(Lcom/ninja/engine/ooooOoo;)V

    invoke-virtual {v10, v12}, Lcom/ninja/engine/Z6;->OooO00o(Lcom/ninja/engine/ooooOoo;)V

    :cond_14
    move-object/from16 v1, p1

    goto :goto_a

    :cond_15
    move-object/from16 v1, p1

    invoke-virtual {v1, v14, v10}, Lcom/ninja/engine/m7;->o00O0O(ILcom/ninja/engine/Z6;)Z

    :goto_a
    add-int/lit8 v6, v6, 0x1

    move-object/from16 v1, p2

    goto/16 :goto_5

    :cond_16
    return-void
.end method
