.class public Lcom/ninja/engine/oOO0OO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO:Z = false

.field public static final OooO0oO:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final OooO0oo:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final OooOO0:Z = false

.field public static final OooOO0O:Ljava/lang/String; = "DesignTool"


# instance fields
.field public final OooO00o:Lcom/ninja/engine/m7;

.field public OooO0O0:Lcom/ninja/engine/q7;

.field public OooO0OO:Ljava/lang/String;

.field public OooO0Oo:Ljava/lang/String;

.field public OooO0o:I

.field public OooO0o0:I


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/oOO0OO0o;->OooO0oO:Ljava/util/HashMap;

    .line 7
    .line 8
    new-instance v1, Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lcom/ninja/engine/oOO0OO0o;->OooO0oo:Ljava/util/HashMap;

    .line 14
    .line 15
    const/4 v2, 0x4

    .line 16
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-static {v2, v2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const-string v4, "layout_constraintBottom_toBottomOf"

    .line 25
    .line 26
    invoke-virtual {v0, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    const/4 v3, 0x3

    .line 30
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-static {v2, v3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    const-string v6, "layout_constraintBottom_toTopOf"

    .line 39
    .line 40
    invoke-virtual {v0, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    invoke-static {v3, v2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const-string v5, "layout_constraintTop_toBottomOf"

    .line 48
    .line 49
    invoke-virtual {v0, v2, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    invoke-static {v3, v3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    const-string v3, "layout_constraintTop_toTopOf"

    .line 57
    .line 58
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    const/4 v2, 0x6

    .line 62
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-static {v2, v2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    const-string v8, "layout_constraintStart_toStartOf"

    .line 71
    .line 72
    invoke-virtual {v0, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    const/4 v7, 0x7

    .line 76
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    invoke-static {v2, v7}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 81
    .line 82
    .line 83
    move-result-object v9

    .line 84
    const-string v10, "layout_constraintStart_toEndOf"

    .line 85
    .line 86
    invoke-virtual {v0, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    invoke-static {v7, v2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    const-string v9, "layout_constraintEnd_toStartOf"

    .line 94
    .line 95
    invoke-virtual {v0, v2, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    invoke-static {v7, v7}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    const-string v7, "layout_constraintEnd_toEndOf"

    .line 103
    .line 104
    invoke-virtual {v0, v2, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    const/4 v2, 0x1

    .line 108
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-static {v2, v2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 113
    .line 114
    .line 115
    move-result-object v11

    .line 116
    const-string v12, "layout_constraintLeft_toLeftOf"

    .line 117
    .line 118
    invoke-virtual {v0, v11, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    const/4 v11, 0x2

    .line 122
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object v11

    .line 126
    invoke-static {v2, v11}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 127
    .line 128
    .line 129
    move-result-object v13

    .line 130
    const-string v14, "layout_constraintLeft_toRightOf"

    .line 131
    .line 132
    invoke-virtual {v0, v13, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    invoke-static {v11, v11}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 136
    .line 137
    .line 138
    move-result-object v13

    .line 139
    const-string v15, "layout_constraintRight_toRightOf"

    .line 140
    .line 141
    invoke-virtual {v0, v13, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    invoke-static {v11, v2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    const-string v11, "layout_constraintRight_toLeftOf"

    .line 149
    .line 150
    invoke-virtual {v0, v2, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    const/4 v2, 0x5

    .line 154
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-static {v2, v2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    const-string v13, "layout_constraintBaseline_toBaselineOf"

    .line 163
    .line 164
    invoke-virtual {v0, v2, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    const-string v0, "layout_marginBottom"

    .line 168
    .line 169
    invoke-virtual {v1, v4, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v1, v6, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    const-string v0, "layout_marginTop"

    .line 176
    .line 177
    invoke-virtual {v1, v5, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v1, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    const-string v0, "layout_marginStart"

    .line 184
    .line 185
    invoke-virtual {v1, v8, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v1, v10, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    const-string v0, "layout_marginEnd"

    .line 192
    .line 193
    invoke-virtual {v1, v9, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    const-string v0, "layout_marginEnd"

    .line 197
    .line 198
    invoke-virtual {v1, v7, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    const-string v0, "layout_marginLeft"

    .line 202
    .line 203
    invoke-virtual {v1, v12, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    const-string v0, "layout_marginLeft"

    .line 207
    .line 208
    invoke-virtual {v1, v14, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    const-string v0, "layout_marginRight"

    .line 212
    .line 213
    invoke-virtual {v1, v15, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    const-string v0, "layout_marginRight"

    .line 217
    .line 218
    invoke-virtual {v1, v11, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/m7;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0OO:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0Oo:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    iput v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0o0:I

    .line 11
    .line 12
    iput v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0o:I

    .line 13
    .line 14
    iput-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 15
    .line 16
    return-void
.end method

.method public static OooO00o(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;II)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/constraintlayout/widget/OooO0o;",
            "Landroid/view/View;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;II)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oOO0OO0o;->OooO0oO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-static {v1, v2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p3, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Ljava/lang/String;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    sget-object v2, Lcom/ninja/engine/oOO0OO0o;->OooO0oo:Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-virtual {p3, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    check-cast p3, Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {p0, p3}, Lcom/ninja/engine/oOO0OO0o;->OooOOo0(ILjava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    move v7, p0

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    const/4 p0, 0x0

    .line 52
    const/4 v7, 0x0

    .line 53
    :goto_0
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    move-object v2, p1

    .line 62
    move v4, p4

    .line 63
    move v6, p5

    .line 64
    invoke-virtual/range {v2 .. v7}, Landroidx/constraintlayout/widget/OooO0o;->Oooo0o0(IIIII)V

    .line 65
    .line 66
    .line 67
    :cond_1
    return-void
.end method

.method public static OooOOo0(ILjava/lang/String;)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/16 v1, 0x64

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Ljava/lang/String;->indexOf(I)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, -0x1

    .line 12
    if-ne v1, v2, :cond_1

    .line 13
    .line 14
    return v0

    .line 15
    :cond_1
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    mul-int p1, p1, p0

    .line 28
    .line 29
    int-to-float p0, p1

    .line 30
    const/high16 p1, 0x43200000    # 160.0f

    .line 31
    .line 32
    div-float/2addr p0, p1

    .line 33
    float-to-int p0, p0

    .line 34
    return p0
.end method

.method public static OooOo(Landroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/widget/OooO0o;",
            "Landroid/view/View;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;I)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p3, v0, :cond_0

    .line 3
    .line 4
    const-string v1, "layout_constraintVertical_bias"

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const-string v1, "layout_constraintHorizontal_bias"

    .line 8
    .line 9
    :goto_0
    invoke-virtual {p2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    check-cast p2, Ljava/lang/String;

    .line 14
    .line 15
    if-eqz p2, :cond_2

    .line 16
    .line 17
    if-nez p3, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-static {p2}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/widget/OooO0o;->o0000oO0(IF)V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    if-ne p3, v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-static {p2}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/widget/OooO0o;->o0OoO0o(IF)V

    .line 42
    .line 43
    .line 44
    :cond_2
    :goto_1
    return-void
.end method

.method public static OooOo0O(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/constraintlayout/widget/OooO0o;",
            "Landroid/view/View;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "layout_editor_absoluteX"

    .line 2
    .line 3
    invoke-virtual {p3, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {p0, v0}, Lcom/ninja/engine/oOO0OO0o;->OooOOo0(ILjava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p1, v1, v0}, Landroidx/constraintlayout/widget/OooO0o;->o0000OOO(II)V

    .line 20
    .line 21
    .line 22
    :cond_0
    const-string v0, "layout_editor_absoluteY"

    .line 23
    .line 24
    invoke-virtual {p3, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    check-cast p3, Ljava/lang/String;

    .line 29
    .line 30
    if-eqz p3, :cond_1

    .line 31
    .line 32
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    invoke-static {p0, p3}, Lcom/ninja/engine/oOO0OO0o;->OooOOo0(ILjava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    invoke-virtual {p1, p2, p0}, Landroidx/constraintlayout/widget/OooO0o;->o0000OOo(II)V

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void
.end method

.method public static OooOoO0(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/constraintlayout/widget/OooO0o;",
            "Landroid/view/View;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;I)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p4, v0, :cond_0

    .line 3
    .line 4
    const-string v0, "layout_height"

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const-string v0, "layout_width"

    .line 8
    .line 9
    :goto_0
    invoke-virtual {p3, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    check-cast p3, Ljava/lang/String;

    .line 14
    .line 15
    if-eqz p3, :cond_3

    .line 16
    .line 17
    const-string v0, "wrap_content"

    .line 18
    .line 19
    invoke-virtual {p3, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    invoke-static {p0, p3}, Lcom/ninja/engine/oOO0OO0o;->OooOOo0(ILjava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 p0, -0x2

    .line 31
    :goto_1
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-nez p4, :cond_2

    .line 36
    .line 37
    invoke-virtual {p1, p2, p0}, Landroidx/constraintlayout/widget/OooO0o;->OoooOOO(II)V

    .line 38
    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    invoke-virtual {p1, p2, p0}, Landroidx/constraintlayout/widget/OooO0o;->Oooo(II)V

    .line 42
    .line 43
    .line 44
    :cond_3
    :goto_2
    return-void
.end method


# virtual methods
.method public OooO(Ljava/lang/Object;I[I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/m7;->Ooooooo:Ljava/util/HashMap;

    .line 4
    .line 5
    check-cast p1, Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/ninja/engine/Z6;

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return p1

    .line 17
    :cond_0
    invoke-virtual {p1, p2, p3}, Lcom/ninja/engine/Z6;->OooOo(I[I)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public OooO0O0(ILjava/lang/String;Ljava/lang/Object;[FI[FI)I
    .locals 2

    .line 1
    check-cast p3, Landroid/view/View;

    .line 2
    .line 3
    const/4 p4, -0x1

    .line 4
    const/4 p5, 0x0

    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 8
    .line 9
    iget-object v1, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    return p4

    .line 14
    :cond_0
    if-eqz p3, :cond_1

    .line 15
    .line 16
    iget-object v0, v0, Lcom/ninja/engine/m7;->Ooooooo:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-virtual {v0, p3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    check-cast p3, Lcom/ninja/engine/Z6;

    .line 23
    .line 24
    if-nez p3, :cond_3

    .line 25
    .line 26
    :cond_1
    return p4

    .line 27
    :cond_2
    move-object p3, p5

    .line 28
    :cond_3
    const/4 v0, 0x1

    .line 29
    if-eqz p1, :cond_7

    .line 30
    .line 31
    if-eq p1, v0, :cond_6

    .line 32
    .line 33
    const/4 v0, 0x2

    .line 34
    if-eq p1, v0, :cond_5

    .line 35
    .line 36
    const/4 p5, 0x3

    .line 37
    if-eq p1, p5, :cond_4

    .line 38
    .line 39
    return p4

    .line 40
    :cond_4
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 41
    .line 42
    iget-object p1, p1, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/ninja/engine/q7;->OooOo00()I

    .line 45
    .line 46
    .line 47
    invoke-virtual {p3, p2, p6, p7}, Lcom/ninja/engine/Z6;->OooOO0o(Ljava/lang/String;[FI)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    return p1

    .line 52
    :cond_5
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 53
    .line 54
    iget-object p1, p1, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/ninja/engine/q7;->OooOo00()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    div-int/lit8 p1, p1, 0x10

    .line 61
    .line 62
    invoke-virtual {p3, p6, p5}, Lcom/ninja/engine/Z6;->OooO0o0([F[I)I

    .line 63
    .line 64
    .line 65
    return p1

    .line 66
    :cond_6
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 67
    .line 68
    iget-object p1, p1, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 69
    .line 70
    invoke-virtual {p1}, Lcom/ninja/engine/q7;->OooOo00()I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    div-int/lit8 p1, p1, 0x10

    .line 75
    .line 76
    invoke-virtual {p3, p6, p1}, Lcom/ninja/engine/Z6;->OooO0o([FI)V

    .line 77
    .line 78
    .line 79
    return p1

    .line 80
    :cond_7
    return v0
.end method

.method public OooO0OO(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/m7;->o0ooOO0(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0Oo(Ljava/lang/String;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0O0:Lcom/ninja/engine/q7;

    .line 8
    .line 9
    iput-object v1, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 10
    .line 11
    :cond_0
    invoke-virtual {v0, p1}, Lcom/ninja/engine/m7;->o0000oO(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 16
    .line 17
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v3, " dumping  "

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v3, " ("

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v4, ")"

    .line 39
    .line 40
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 51
    .line 52
    iget-object v1, v1, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 53
    .line 54
    invoke-virtual {v1, v0}, Lcom/ninja/engine/q7;->OooOOOO(I)Landroidx/constraintlayout/widget/OooO0o;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iget-object v2, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 59
    .line 60
    iget-object v2, v2, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 61
    .line 62
    const/4 v5, 0x0

    .line 63
    new-array v5, v5, [I

    .line 64
    .line 65
    invoke-virtual {v1, v2, v5}, Landroidx/constraintlayout/widget/OooO0o;->Oooooo0(Lcom/ninja/engine/q7;[I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :catch_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string v2, "Error while dumping: "

    .line 75
    .line 76
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    :goto_0
    return-void
.end method

.method public OooO0o(Ljava/lang/Object;[FI)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    const/4 p1, -0x1

    .line 8
    return p1

    .line 9
    :cond_0
    iget-object v0, v0, Lcom/ninja/engine/m7;->Ooooooo:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/ninja/engine/Z6;

    .line 16
    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    return p1

    .line 21
    :cond_1
    invoke-virtual {p1, p2, p3}, Lcom/ninja/engine/Z6;->OooO0o([FI)V

    .line 22
    .line 23
    .line 24
    return p3
.end method

.method public OooO0o0(Ljava/lang/Object;[F)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, -0x1

    .line 8
    return p1

    .line 9
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/q7;->OooOo00()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    div-int/lit8 v0, v0, 0x10

    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 16
    .line 17
    iget-object v1, v1, Lcom/ninja/engine/m7;->Ooooooo:Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lcom/ninja/engine/Z6;

    .line 24
    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    return p1

    .line 29
    :cond_1
    const/4 v1, 0x0

    .line 30
    invoke-virtual {p1, p2, v1}, Lcom/ninja/engine/Z6;->OooO0o0([F[I)I

    .line 31
    .line 32
    .line 33
    return v0
.end method

.method public OooO0oO(Ljava/lang/Object;[F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/q7;->OooOo00()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    div-int/lit8 v0, v0, 0x10

    .line 13
    .line 14
    iget-object v1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 15
    .line 16
    iget-object v1, v1, Lcom/ninja/engine/m7;->Ooooooo:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lcom/ninja/engine/Z6;

    .line 23
    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    invoke-virtual {p1, p2, v0}, Lcom/ninja/engine/Z6;->OooO0oo([FI)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public OooO0oo()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/m7;->getEndState()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0o:I

    .line 8
    .line 9
    if-ne v1, v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0Oo:Ljava/lang/String;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lcom/ninja/engine/m7;->o00000(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iput-object v1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0Oo:Ljava/lang/String;

    .line 23
    .line 24
    iput v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0o:I

    .line 25
    .line 26
    :cond_1
    return-object v1
.end method

.method public OooOO0(Ljava/lang/Object;IFF)F
    .locals 2

    .line 1
    instance-of v0, p1, Landroid/view/View;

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
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/ninja/engine/m7;->Ooooooo:Ljava/util/HashMap;

    .line 10
    .line 11
    check-cast p1, Landroid/view/View;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/ninja/engine/Z6;

    .line 18
    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    invoke-virtual {p1, p2, p3, p4}, Lcom/ninja/engine/Z6;->OooOoO0(IFF)F

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1
.end method

.method public OooOO0O(Ljava/lang/Object;[I[F)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/m7;->Ooooooo:Ljava/util/HashMap;

    .line 4
    .line 5
    check-cast p1, Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/ninja/engine/Z6;

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return p1

    .line 17
    :cond_0
    invoke-virtual {p1, p2, p3}, Lcom/ninja/engine/Z6;->OooOoO([I[F)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public OooOO0o(III)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v1, v0, p1, p2, p3}, Lcom/ninja/engine/q7;->OooOoO0(Landroid/content/Context;III)Lcom/ninja/engine/ooooOoo;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public OooOOO(Ljava/lang/Object;FF)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    const/4 p1, -0x1

    .line 10
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    iget-object v0, v0, Lcom/ninja/engine/m7;->Ooooooo:Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/ninja/engine/Z6;

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    return-object v1

    .line 29
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Landroid/view/ViewGroup;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-virtual {v0, v1, p1, p2, p3}, Lcom/ninja/engine/Z6;->OooOoo0(IIFF)Lcom/ninja/engine/ooooooOo;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1

    .line 48
    :cond_2
    return-object v1
.end method

.method public OooOOO0(Ljava/lang/Object;II)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    check-cast p1, Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 16
    .line 17
    iget-object v1, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v1, v0, p2, p1, p3}, Lcom/ninja/engine/q7;->OooOoO0(Landroid/content/Context;III)Lcom/ninja/engine/ooooOoo;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public OooOOOO(Ljava/lang/Object;Ljava/lang/Object;FF[Ljava/lang/String;[F)Ljava/lang/Boolean;
    .locals 8

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/ooooooOo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v3, p1

    .line 6
    check-cast v3, Lcom/ninja/engine/ooooooOo;

    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/ninja/engine/m7;->Ooooooo:Ljava/util/HashMap;

    .line 11
    .line 12
    move-object v2, p2

    .line 13
    check-cast v2, Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    move-object v1, p1

    .line 20
    check-cast v1, Lcom/ninja/engine/Z6;

    .line 21
    .line 22
    move v4, p3

    .line 23
    move v5, p4

    .line 24
    move-object v6, p5

    .line 25
    move-object v7, p6

    .line 26
    invoke-virtual/range {v1 .. v7}, Lcom/ninja/engine/Z6;->Oooo0oO(Landroid/view/View;Lcom/ninja/engine/ooooooOo;FF[Ljava/lang/String;[F)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/ninja/engine/m7;->o0000OO0()V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 35
    .line 36
    const/4 p2, 0x1

    .line 37
    iput-boolean p2, p1, Lcom/ninja/engine/m7;->oo000o:Z

    .line 38
    .line 39
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 40
    .line 41
    return-object p1

    .line 42
    :cond_0
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 43
    .line 44
    return-object p1
.end method

.method public OooOOOo()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/m7;->getProgress()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOOo()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/m7;->getStartState()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0o0:I

    .line 8
    .line 9
    if-ne v1, v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0OO:Ljava/lang/String;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lcom/ninja/engine/m7;->o00000(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iput-object v1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0OO:Ljava/lang/String;

    .line 23
    .line 24
    iput v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0o0:I

    .line 25
    .line 26
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Lcom/ninja/engine/m7;->o00000(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method

.method public OooOOoo()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0OO:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0Oo:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0OO0o;->OooOOOo()F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const v1, 0x3c23d70a    # 0.01f

    .line 14
    .line 15
    .line 16
    cmpg-float v1, v0, v1

    .line 17
    .line 18
    if-gtz v1, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0OO:Ljava/lang/String;

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    const v1, 0x3f7d70a4    # 0.99f

    .line 24
    .line 25
    .line 26
    cmpl-float v0, v0, v1

    .line 27
    .line 28
    if-ltz v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0Oo:Ljava/lang/String;

    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0OO:Ljava/lang/String;

    .line 34
    .line 35
    return-object v0
.end method

.method public OooOo0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0OO:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0Oo:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public OooOo00()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/m7;->getTransitionTimeMs()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public OooOo0o(ILjava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 9

    .line 1
    check-cast p3, Landroid/view/View;

    .line 2
    .line 3
    instance-of v0, p4, Ljava/util/HashMap;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p4, Ljava/util/HashMap;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p4, Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-direct {p4}, Ljava/util/HashMap;-><init>()V

    .line 13
    .line 14
    .line 15
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 16
    .line 17
    invoke-virtual {v0, p2}, Lcom/ninja/engine/m7;->o0000oO(Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 22
    .line 23
    iget-object v0, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 24
    .line 25
    invoke-virtual {v0, p2}, Lcom/ninja/engine/q7;->OooOOOO(I)Landroidx/constraintlayout/widget/OooO0o;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    if-nez v6, :cond_1

    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    invoke-virtual {p3}, Landroid/view/View;->getId()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {v6, v0}, Landroidx/constraintlayout/widget/OooO0o;->OooOooo(I)V

    .line 37
    .line 38
    .line 39
    const/4 v7, 0x0

    .line 40
    invoke-static {p1, v6, p3, p4, v7}, Lcom/ninja/engine/oOO0OO0o;->OooOoO0(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;I)V

    .line 41
    .line 42
    .line 43
    const/4 v8, 0x1

    .line 44
    invoke-static {p1, v6, p3, p4, v8}, Lcom/ninja/engine/oOO0OO0o;->OooOoO0(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;I)V

    .line 45
    .line 46
    .line 47
    const/4 v4, 0x6

    .line 48
    const/4 v5, 0x6

    .line 49
    move v0, p1

    .line 50
    move-object v1, v6

    .line 51
    move-object v2, p3

    .line 52
    move-object v3, p4

    .line 53
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oOO0OO0o;->OooO00o(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;II)V

    .line 54
    .line 55
    .line 56
    const/4 v5, 0x7

    .line 57
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oOO0OO0o;->OooO00o(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;II)V

    .line 58
    .line 59
    .line 60
    const/4 v4, 0x7

    .line 61
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oOO0OO0o;->OooO00o(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;II)V

    .line 62
    .line 63
    .line 64
    const/4 v5, 0x6

    .line 65
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oOO0OO0o;->OooO00o(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;II)V

    .line 66
    .line 67
    .line 68
    const/4 v4, 0x1

    .line 69
    const/4 v5, 0x1

    .line 70
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oOO0OO0o;->OooO00o(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;II)V

    .line 71
    .line 72
    .line 73
    const/4 v5, 0x2

    .line 74
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oOO0OO0o;->OooO00o(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;II)V

    .line 75
    .line 76
    .line 77
    const/4 v4, 0x2

    .line 78
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oOO0OO0o;->OooO00o(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;II)V

    .line 79
    .line 80
    .line 81
    const/4 v5, 0x1

    .line 82
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oOO0OO0o;->OooO00o(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;II)V

    .line 83
    .line 84
    .line 85
    const/4 v4, 0x3

    .line 86
    const/4 v5, 0x3

    .line 87
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oOO0OO0o;->OooO00o(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;II)V

    .line 88
    .line 89
    .line 90
    const/4 v5, 0x4

    .line 91
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oOO0OO0o;->OooO00o(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;II)V

    .line 92
    .line 93
    .line 94
    const/4 v4, 0x4

    .line 95
    const/4 v5, 0x3

    .line 96
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oOO0OO0o;->OooO00o(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;II)V

    .line 97
    .line 98
    .line 99
    const/4 v5, 0x4

    .line 100
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oOO0OO0o;->OooO00o(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;II)V

    .line 101
    .line 102
    .line 103
    const/4 v4, 0x5

    .line 104
    const/4 v5, 0x5

    .line 105
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oOO0OO0o;->OooO00o(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;II)V

    .line 106
    .line 107
    .line 108
    invoke-static {v6, p3, p4, v7}, Lcom/ninja/engine/oOO0OO0o;->OooOo(Landroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;I)V

    .line 109
    .line 110
    .line 111
    invoke-static {v6, p3, p4, v8}, Lcom/ninja/engine/oOO0OO0o;->OooOo(Landroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;I)V

    .line 112
    .line 113
    .line 114
    invoke-static {p1, v6, p3, p4}, Lcom/ninja/engine/oOO0OO0o;->OooOo0O(ILandroidx/constraintlayout/widget/OooO0o;Landroid/view/View;Ljava/util/HashMap;)V

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 118
    .line 119
    invoke-virtual {p1, p2, v6}, Lcom/ninja/engine/m7;->o000O0o(ILandroidx/constraintlayout/widget/OooO0o;)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/ninja/engine/m7;->requestLayout()V

    .line 125
    .line 126
    .line 127
    return-void
.end method

.method public OooOoO(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/ninja/engine/q7;->o00O0O(Landroid/view/View;ILjava/lang/String;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 13
    .line 14
    int-to-float p2, p2

    .line 15
    const/high16 p3, 0x42c80000    # 100.0f

    .line 16
    .line 17
    div-float/2addr p2, p3

    .line 18
    iput p2, p1, Lcom/ninja/engine/m7;->o00o0O:F

    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    iput p2, p1, Lcom/ninja/engine/m7;->o00Oo0:F

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/ninja/engine/m7;->o0000OO0()V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 27
    .line 28
    const/4 p2, 0x1

    .line 29
    invoke-virtual {p1, p2}, Lcom/ninja/engine/m7;->o0Oo0oo(Z)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public OooOoOO(Ljava/lang/Object;IIFF)Z
    .locals 3

    .line 1
    instance-of p2, p1, Landroid/view/View;

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    return p3

    .line 7
    :cond_0
    iget-object p2, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 8
    .line 9
    iget-object v0, p2, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object p2, p2, Lcom/ninja/engine/m7;->Ooooooo:Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    check-cast p2, Lcom/ninja/engine/Z6;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 22
    .line 23
    iget v1, v0, Lcom/ninja/engine/m7;->o00O0O:F

    .line 24
    .line 25
    const/high16 v2, 0x42c80000    # 100.0f

    .line 26
    .line 27
    mul-float v1, v1, v2

    .line 28
    .line 29
    float-to-int v1, v1

    .line 30
    if-eqz p2, :cond_1

    .line 31
    .line 32
    iget-object v0, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 33
    .line 34
    check-cast p1, Landroid/view/View;

    .line 35
    .line 36
    invoke-virtual {v0, p1, v1}, Lcom/ninja/engine/q7;->OoooO(Landroid/view/View;I)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    const/4 p3, 0x2

    .line 43
    invoke-virtual {p2, p3, p4, p5}, Lcom/ninja/engine/Z6;->OooOoO0(IFF)F

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    const/4 v0, 0x5

    .line 48
    invoke-virtual {p2, v0, p4, p5}, Lcom/ninja/engine/Z6;->OooOoO0(IFF)F

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    iget-object p4, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 53
    .line 54
    iget-object p4, p4, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 55
    .line 56
    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 57
    .line 58
    .line 59
    move-result-object p3

    .line 60
    const-string p5, "motion:percentX"

    .line 61
    .line 62
    invoke-virtual {p4, p1, v1, p5, p3}, Lcom/ninja/engine/q7;->o00O0O(Landroid/view/View;ILjava/lang/String;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-object p3, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 66
    .line 67
    iget-object p3, p3, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 68
    .line 69
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    const-string p4, "motion:percentY"

    .line 74
    .line 75
    invoke-virtual {p3, p1, v1, p4, p2}, Lcom/ninja/engine/q7;->o00O0O(Landroid/view/View;ILjava/lang/String;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/ninja/engine/m7;->o0000OO0()V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 84
    .line 85
    const/4 p2, 0x1

    .line 86
    invoke-virtual {p1, p2}, Lcom/ninja/engine/m7;->o0Oo0oo(Z)V

    .line 87
    .line 88
    .line 89
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 90
    .line 91
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 92
    .line 93
    .line 94
    return p2

    .line 95
    :cond_1
    return p3
.end method

.method public OooOoo(Ljava/lang/String;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "motion_base"

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0OO:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    return-void

    .line 14
    :cond_1
    iput-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0OO:Ljava/lang/String;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0Oo:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 20
    .line 21
    iget-object v1, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 22
    .line 23
    if-nez v1, :cond_2

    .line 24
    .line 25
    iget-object v1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0O0:Lcom/ninja/engine/q7;

    .line 26
    .line 27
    iput-object v1, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 28
    .line 29
    :cond_2
    invoke-virtual {v0, p1}, Lcom/ninja/engine/m7;->o0000oO(Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iput p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0o0:I

    .line 34
    .line 35
    if-eqz p1, :cond_5

    .line 36
    .line 37
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/ninja/engine/m7;->getStartState()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-ne p1, v0, :cond_3

    .line 44
    .line 45
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    invoke-virtual {p1, v0}, Lcom/ninja/engine/m7;->setProgress(F)V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/ninja/engine/m7;->getEndState()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    const/high16 v1, 0x3f800000    # 1.0f

    .line 59
    .line 60
    if-ne p1, v0, :cond_4

    .line 61
    .line 62
    :goto_0
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 63
    .line 64
    invoke-virtual {p1, v1}, Lcom/ninja/engine/m7;->setProgress(F)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_4
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 69
    .line 70
    invoke-virtual {v0, p1}, Lcom/ninja/engine/m7;->o0000oo0(I)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_5
    :goto_1
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/ninja/engine/m7;->requestLayout()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public OooOoo0(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/ooooOoo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/ooooOoo;

    .line 6
    .line 7
    invoke-virtual {p1, p2, p3}, Lcom/ninja/engine/ooooOoo;->OooOO0(Ljava/lang/String;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/ninja/engine/m7;->o0000OO0()V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 16
    .line 17
    const/4 p2, 0x1

    .line 18
    iput-boolean p2, p1, Lcom/ninja/engine/m7;->oo000o:Z

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public OooOooO(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0O0:Lcom/ninja/engine/q7;

    .line 8
    .line 9
    iput-object v1, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 10
    .line 11
    :cond_0
    invoke-virtual {v0, p1}, Lcom/ninja/engine/m7;->setProgress(F)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-virtual {p1, v0}, Lcom/ninja/engine/m7;->o0Oo0oo(Z)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/ninja/engine/m7;->requestLayout()V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public OooOooo(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0O0:Lcom/ninja/engine/q7;

    .line 8
    .line 9
    iput-object v1, v0, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 10
    .line 11
    :cond_0
    invoke-virtual {v0, p1}, Lcom/ninja/engine/m7;->o0000oO(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 16
    .line 17
    invoke-virtual {v1, p2}, Lcom/ninja/engine/m7;->o0000oO(Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 22
    .line 23
    invoke-virtual {v2, v0, v1}, Lcom/ninja/engine/m7;->o0000Oo(II)V

    .line 24
    .line 25
    .line 26
    iput v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0o0:I

    .line 27
    .line 28
    iput v1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0o:I

    .line 29
    .line 30
    iput-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0OO:Ljava/lang/String;

    .line 31
    .line 32
    iput-object p2, p0, Lcom/ninja/engine/oOO0OO0o;->OooO0Oo:Ljava/lang/String;

    .line 33
    .line 34
    return-void
.end method

.method public Oooo000(Ljava/lang/Object;I)V
    .locals 1

    .line 1
    instance-of v0, p1, Landroid/view/View;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/ninja/engine/m7;->Ooooooo:Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/ninja/engine/Z6;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lcom/ninja/engine/Z6;->OoooO0O(I)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/ninja/engine/oOO0OO0o;->OooO00o:Lcom/ninja/engine/m7;

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method
