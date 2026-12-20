.class public Lcom/ninja/engine/gH;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/gH$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooOo:Ljava/lang/String; = "ViewTransition"

.field public static final OooOoO:Ljava/lang/String; = "KeyFrameSet"

.field public static final OooOoO0:Ljava/lang/String; = "ViewTransition"

.field public static final OooOoOO:Ljava/lang/String; = "ConstraintOverride"

.field public static final OooOoo:Ljava/lang/String; = "CustomMethod"

.field public static final OooOoo0:Ljava/lang/String; = "CustomAttribute"

.field public static final OooOooO:I = -0x1

.field public static final OooOooo:I = 0x1

.field public static final Oooo:I = 0x1

.field public static final Oooo0:I = 0x5

.field public static final Oooo000:I = 0x2

.field public static final Oooo00O:I = 0x3

.field public static final Oooo00o:I = 0x4

.field public static final Oooo0O0:I = 0x0

.field public static final Oooo0OO:I = 0x1

.field public static final Oooo0o:I = -0x1

.field public static final Oooo0o0:I = 0x2

.field public static final Oooo0oO:I = -0x2

.field public static final Oooo0oo:I = 0x0

.field public static final OoooO:I = 0x5

.field public static final OoooO0:I = 0x3

.field public static final OoooO00:I = 0x2

.field public static final OoooO0O:I = 0x4

.field public static final OoooOO0:I = 0x6


# instance fields
.field public OooO:I

.field public OooO00o:Landroidx/constraintlayout/widget/OooO0o;

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:Z

.field public OooO0o:I

.field public OooO0o0:I

.field public OooO0oO:Lcom/ninja/engine/oooooOO;

.field public OooO0oo:Landroidx/constraintlayout/widget/OooO0o$OooO00o;

.field public OooOO0:I

.field public OooOO0O:I

.field public OooOO0o:Ljava/lang/String;

.field public OooOOO:Ljava/lang/String;

.field public OooOOO0:I

.field public OooOOOO:I

.field public OooOOOo:Landroid/content/Context;

.field public OooOOo:I

.field public OooOOo0:I

.field public OooOOoo:I

.field public OooOo0:I

.field public OooOo00:I

.field public OooOo0O:I

.field public OooOo0o:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/ninja/engine/gH;->OooO0OO:I

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-boolean v1, p0, Lcom/ninja/engine/gH;->OooO0Oo:Z

    .line 9
    .line 10
    iput v1, p0, Lcom/ninja/engine/gH;->OooO0o0:I

    .line 11
    .line 12
    iput v0, p0, Lcom/ninja/engine/gH;->OooO:I

    .line 13
    .line 14
    iput v0, p0, Lcom/ninja/engine/gH;->OooOO0:I

    .line 15
    .line 16
    iput v1, p0, Lcom/ninja/engine/gH;->OooOOO0:I

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    iput-object v2, p0, Lcom/ninja/engine/gH;->OooOOO:Ljava/lang/String;

    .line 20
    .line 21
    iput v0, p0, Lcom/ninja/engine/gH;->OooOOOO:I

    .line 22
    .line 23
    iput v0, p0, Lcom/ninja/engine/gH;->OooOOo0:I

    .line 24
    .line 25
    iput v0, p0, Lcom/ninja/engine/gH;->OooOOo:I

    .line 26
    .line 27
    iput v0, p0, Lcom/ninja/engine/gH;->OooOOoo:I

    .line 28
    .line 29
    iput v0, p0, Lcom/ninja/engine/gH;->OooOo00:I

    .line 30
    .line 31
    iput v0, p0, Lcom/ninja/engine/gH;->OooOo0:I

    .line 32
    .line 33
    iput v0, p0, Lcom/ninja/engine/gH;->OooOo0O:I

    .line 34
    .line 35
    iput v0, p0, Lcom/ninja/engine/gH;->OooOo0o:I

    .line 36
    .line 37
    iput-object p1, p0, Lcom/ninja/engine/gH;->OooOOOo:Landroid/content/Context;

    .line 38
    .line 39
    :try_start_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 40
    .line 41
    .line 42
    move-result v2
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    :goto_0
    const/4 v3, 0x1

    .line 44
    if-eq v2, v3, :cond_8

    .line 45
    .line 46
    const-string v4, "ViewTransition"

    .line 47
    .line 48
    const/4 v5, 0x3

    .line 49
    const/4 v6, 0x2

    .line 50
    if-eq v2, v6, :cond_1

    .line 51
    .line 52
    if-eq v2, v5, :cond_0

    .line 53
    .line 54
    goto/16 :goto_3

    .line 55
    .line 56
    :cond_0
    :try_start_1
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_7

    .line 65
    .line 66
    return-void

    .line 67
    :cond_1
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    const/4 v8, 0x4

    .line 76
    sparse-switch v7, :sswitch_data_0

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :sswitch_0
    const-string v4, "CustomAttribute"

    .line 81
    .line 82
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-eqz v4, :cond_2

    .line 87
    .line 88
    const/4 v4, 0x3

    .line 89
    goto :goto_2

    .line 90
    :sswitch_1
    const-string v4, "CustomMethod"

    .line 91
    .line 92
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    if-eqz v4, :cond_2

    .line 97
    .line 98
    const/4 v4, 0x4

    .line 99
    goto :goto_2

    .line 100
    :sswitch_2
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    if-eqz v4, :cond_2

    .line 105
    .line 106
    const/4 v4, 0x0

    .line 107
    goto :goto_2

    .line 108
    :sswitch_3
    const-string v4, "KeyFrameSet"

    .line 109
    .line 110
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    if-eqz v4, :cond_2

    .line 115
    .line 116
    const/4 v4, 0x1

    .line 117
    goto :goto_2

    .line 118
    :sswitch_4
    const-string v4, "ConstraintOverride"

    .line 119
    .line 120
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    if-eqz v4, :cond_2

    .line 125
    .line 126
    const/4 v4, 0x2

    .line 127
    goto :goto_2

    .line 128
    :cond_2
    :goto_1
    const/4 v4, -0x1

    .line 129
    :goto_2
    if-eqz v4, :cond_6

    .line 130
    .line 131
    if-eq v4, v3, :cond_5

    .line 132
    .line 133
    if-eq v4, v6, :cond_4

    .line 134
    .line 135
    if-eq v4, v5, :cond_3

    .line 136
    .line 137
    if-eq v4, v8, :cond_3

    .line 138
    .line 139
    new-instance v3, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 142
    .line 143
    .line 144
    invoke-static {}, Lcom/ninja/engine/oO0ooO0o;->OooO0o()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    const-string v4, " unknown tag "

    .line 152
    .line 153
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    new-instance v2, Ljava/lang/StringBuilder;

    .line 160
    .line 161
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 162
    .line 163
    .line 164
    const-string v3, ".xml:"

    .line 165
    .line 166
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_3
    iget-object v2, p0, Lcom/ninja/engine/gH;->OooO0oo:Landroidx/constraintlayout/widget/OooO0o$OooO00o;

    .line 178
    .line 179
    iget-object v2, v2, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0oO:Ljava/util/HashMap;

    .line 180
    .line 181
    invoke-static {p1, p2, v2}, Landroidx/constraintlayout/widget/OooO0O0;->OooOOo0(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Ljava/util/HashMap;)V

    .line 182
    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_4
    invoke-static {p1, p2}, Landroidx/constraintlayout/widget/OooO0o;->OooOo0o(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)Landroidx/constraintlayout/widget/OooO0o$OooO00o;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    iput-object v2, p0, Lcom/ninja/engine/gH;->OooO0oo:Landroidx/constraintlayout/widget/OooO0o$OooO00o;

    .line 190
    .line 191
    goto :goto_3

    .line 192
    :cond_5
    new-instance v2, Lcom/ninja/engine/oooooOO;

    .line 193
    .line 194
    invoke-direct {v2, p1, p2}, Lcom/ninja/engine/oooooOO;-><init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    .line 195
    .line 196
    .line 197
    iput-object v2, p0, Lcom/ninja/engine/gH;->OooO0oO:Lcom/ninja/engine/oooooOO;

    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_6
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/gH;->OooOOO(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    .line 201
    .line 202
    .line 203
    :cond_7
    :goto_3
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 204
    .line 205
    .line 206
    move-result v2
    :try_end_1
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 207
    goto/16 :goto_0

    .line 208
    .line 209
    :catch_0
    :cond_8
    return-void

    .line 210
    nop

    .line 211
    :sswitch_data_0
    .sparse-switch
        -0x74f4db17 -> :sswitch_4
        -0x49df9cec -> :sswitch_3
        0x3b205fa -> :sswitch_2
        0x15d883d2 -> :sswitch_1
        0x6acd460b -> :sswitch_0
    .end sparse-switch
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/gH;[Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/gH;->OooOO0o([Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public OooO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/gH;->OooOo0O:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0O0(Lcom/ninja/engine/iH;Lcom/ninja/engine/m7;Landroid/view/View;)V
    .locals 9

    .line 1
    new-instance v6, Lcom/ninja/engine/Z6;

    .line 2
    .line 3
    invoke-direct {v6, p3}, Lcom/ninja/engine/Z6;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v6, p3}, Lcom/ninja/engine/Z6;->OoooO0(Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    iget-object p3, p0, Lcom/ninja/engine/gH;->OooO0oO:Lcom/ninja/engine/oooooOO;

    .line 10
    .line 11
    invoke-virtual {p3, v6}, Lcom/ninja/engine/oooooOO;->OooO00o(Lcom/ninja/engine/Z6;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    iget p3, p0, Lcom/ninja/engine/gH;->OooO:I

    .line 23
    .line 24
    int-to-float v3, p3

    .line 25
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 26
    .line 27
    .line 28
    move-result-wide v4

    .line 29
    move-object v0, v6

    .line 30
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/Z6;->OoooOoo(IIFJ)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Lcom/ninja/engine/gH$OooO0O0;

    .line 34
    .line 35
    iget v3, p0, Lcom/ninja/engine/gH;->OooO:I

    .line 36
    .line 37
    iget v4, p0, Lcom/ninja/engine/gH;->OooOO0:I

    .line 38
    .line 39
    iget v5, p0, Lcom/ninja/engine/gH;->OooO0OO:I

    .line 40
    .line 41
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {p0, p2}, Lcom/ninja/engine/gH;->OooO0o(Landroid/content/Context;)Landroid/view/animation/Interpolator;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    iget v7, p0, Lcom/ninja/engine/gH;->OooOOo0:I

    .line 50
    .line 51
    iget v8, p0, Lcom/ninja/engine/gH;->OooOOo:I

    .line 52
    .line 53
    move-object v1, p1

    .line 54
    move-object v2, v6

    .line 55
    move-object v6, p2

    .line 56
    invoke-direct/range {v0 .. v8}, Lcom/ninja/engine/gH$OooO0O0;-><init>(Lcom/ninja/engine/iH;Lcom/ninja/engine/Z6;IIILandroid/view/animation/Interpolator;II)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public varargs OooO0OO(Lcom/ninja/engine/iH;Lcom/ninja/engine/m7;ILandroidx/constraintlayout/widget/OooO0o;[Landroid/view/View;)V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/gH;->OooO0Oo:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Lcom/ninja/engine/gH;->OooO0o:I

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    aget-object p3, p5, v2

    .line 13
    .line 14
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/gH;->OooO0O0(Lcom/ninja/engine/iH;Lcom/ninja/engine/m7;Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    const/4 p1, 0x1

    .line 19
    if-ne v0, p1, :cond_5

    .line 20
    .line 21
    invoke-virtual {p2}, Lcom/ninja/engine/m7;->getConstraintSetIds()[I

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/4 v0, 0x0

    .line 26
    :goto_0
    array-length v1, p1

    .line 27
    if-ge v0, v1, :cond_5

    .line 28
    .line 29
    aget v1, p1, v0

    .line 30
    .line 31
    if-ne v1, p3, :cond_2

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_2
    invoke-virtual {p2, v1}, Lcom/ninja/engine/m7;->o000000o(I)Landroidx/constraintlayout/widget/OooO0o;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    array-length v3, p5

    .line 39
    const/4 v4, 0x0

    .line 40
    :goto_1
    if-ge v4, v3, :cond_4

    .line 41
    .line 42
    aget-object v5, p5, v4

    .line 43
    .line 44
    invoke-virtual {v5}, Landroid/view/View;->getId()I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    invoke-virtual {v1, v5}, Landroidx/constraintlayout/widget/OooO0o;->o0OoOo0(I)Landroidx/constraintlayout/widget/OooO0o$OooO00o;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    iget-object v6, p0, Lcom/ninja/engine/gH;->OooO0oo:Landroidx/constraintlayout/widget/OooO0o$OooO00o;

    .line 53
    .line 54
    if-eqz v6, :cond_3

    .line 55
    .line 56
    invoke-virtual {v6, v5}, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0oo(Landroidx/constraintlayout/widget/OooO0o$OooO00o;)V

    .line 57
    .line 58
    .line 59
    iget-object v5, v5, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0oO:Ljava/util/HashMap;

    .line 60
    .line 61
    iget-object v6, p0, Lcom/ninja/engine/gH;->OooO0oo:Landroidx/constraintlayout/widget/OooO0o$OooO00o;

    .line 62
    .line 63
    iget-object v6, v6, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0oO:Ljava/util/HashMap;

    .line 64
    .line 65
    invoke-virtual {v5, v6}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 66
    .line 67
    .line 68
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_4
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_5
    new-instance p1, Landroidx/constraintlayout/widget/OooO0o;

    .line 75
    .line 76
    invoke-direct {p1}, Landroidx/constraintlayout/widget/OooO0o;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, p4}, Landroidx/constraintlayout/widget/OooO0o;->Oooo0(Landroidx/constraintlayout/widget/OooO0o;)V

    .line 80
    .line 81
    .line 82
    array-length v0, p5

    .line 83
    const/4 v1, 0x0

    .line 84
    :goto_3
    if-ge v1, v0, :cond_7

    .line 85
    .line 86
    aget-object v3, p5, v1

    .line 87
    .line 88
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    invoke-virtual {p1, v3}, Landroidx/constraintlayout/widget/OooO0o;->o0OoOo0(I)Landroidx/constraintlayout/widget/OooO0o$OooO00o;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    iget-object v4, p0, Lcom/ninja/engine/gH;->OooO0oo:Landroidx/constraintlayout/widget/OooO0o$OooO00o;

    .line 97
    .line 98
    if-eqz v4, :cond_6

    .line 99
    .line 100
    invoke-virtual {v4, v3}, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0oo(Landroidx/constraintlayout/widget/OooO0o$OooO00o;)V

    .line 101
    .line 102
    .line 103
    iget-object v3, v3, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0oO:Ljava/util/HashMap;

    .line 104
    .line 105
    iget-object v4, p0, Lcom/ninja/engine/gH;->OooO0oo:Landroidx/constraintlayout/widget/OooO0o$OooO00o;

    .line 106
    .line 107
    iget-object v4, v4, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0oO:Ljava/util/HashMap;

    .line 108
    .line 109
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 110
    .line 111
    .line 112
    :cond_6
    add-int/lit8 v1, v1, 0x1

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_7
    invoke-virtual {p2, p3, p1}, Lcom/ninja/engine/m7;->o000O0o(ILandroidx/constraintlayout/widget/OooO0o;)V

    .line 116
    .line 117
    .line 118
    sget p1, Landroidx/constraintlayout/widget/OooOO0O$OooO0O0;->o0000oOO:I

    .line 119
    .line 120
    invoke-virtual {p2, p1, p4}, Lcom/ninja/engine/m7;->o000O0o(ILandroidx/constraintlayout/widget/OooO0o;)V

    .line 121
    .line 122
    .line 123
    sget p1, Landroidx/constraintlayout/widget/OooOO0O$OooO0O0;->o0000oOO:I

    .line 124
    .line 125
    const/4 p4, -0x1

    .line 126
    invoke-virtual {p2, p1, p4, p4}, Lcom/ninja/engine/m7;->Oooo0O0(III)V

    .line 127
    .line 128
    .line 129
    new-instance p1, Lcom/ninja/engine/q7$OooO0O0;

    .line 130
    .line 131
    iget-object v0, p2, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 132
    .line 133
    sget v1, Landroidx/constraintlayout/widget/OooOO0O$OooO0O0;->o0000oOO:I

    .line 134
    .line 135
    invoke-direct {p1, p4, v0, v1, p3}, Lcom/ninja/engine/q7$OooO0O0;-><init>(ILcom/ninja/engine/q7;II)V

    .line 136
    .line 137
    .line 138
    array-length p3, p5

    .line 139
    :goto_4
    if-ge v2, p3, :cond_8

    .line 140
    .line 141
    aget-object p4, p5, v2

    .line 142
    .line 143
    invoke-virtual {p0, p1, p4}, Lcom/ninja/engine/gH;->OooOo0O(Lcom/ninja/engine/q7$OooO0O0;Landroid/view/View;)V

    .line 144
    .line 145
    .line 146
    add-int/lit8 v2, v2, 0x1

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_8
    invoke-virtual {p2, p1}, Lcom/ninja/engine/m7;->setTransition(Lcom/ninja/engine/q7$OooO0O0;)V

    .line 150
    .line 151
    .line 152
    new-instance p1, Lcom/ninja/engine/fH;

    .line 153
    .line 154
    invoke-direct {p1, p0, p5}, Lcom/ninja/engine/fH;-><init>(Lcom/ninja/engine/gH;[Landroid/view/View;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p2, p1}, Lcom/ninja/engine/m7;->o0000oO0(Ljava/lang/Runnable;)V

    .line 158
    .line 159
    .line 160
    return-void
.end method

.method public OooO0Oo(Landroid/view/View;)Z
    .locals 5

    .line 1
    iget v0, p0, Lcom/ninja/engine/gH;->OooOOoo:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, -0x1

    .line 6
    if-ne v0, v3, :cond_0

    .line 7
    .line 8
    :goto_0
    const/4 v0, 0x1

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    :goto_1
    iget v4, p0, Lcom/ninja/engine/gH;->OooOo00:I

    .line 19
    .line 20
    if-ne v4, v3, :cond_2

    .line 21
    .line 22
    :goto_2
    const/4 p1, 0x1

    .line 23
    goto :goto_3

    .line 24
    :cond_2
    invoke-virtual {p1, v4}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-nez p1, :cond_3

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_3
    const/4 p1, 0x0

    .line 32
    :goto_3
    if-eqz v0, :cond_4

    .line 33
    .line 34
    if-eqz p1, :cond_4

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    :cond_4
    return v1
.end method

.method public OooO0o(Landroid/content/Context;)Landroid/view/animation/Interpolator;
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/gH;->OooOOO0:I

    .line 2
    .line 3
    const/4 v1, -0x2

    .line 4
    if-eq v0, v1, :cond_7

    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    if-eq v0, p1, :cond_6

    .line 8
    .line 9
    if-eqz v0, :cond_5

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    if-eq v0, p1, :cond_4

    .line 13
    .line 14
    const/4 p1, 0x2

    .line 15
    if-eq v0, p1, :cond_3

    .line 16
    .line 17
    const/4 p1, 0x4

    .line 18
    if-eq v0, p1, :cond_2

    .line 19
    .line 20
    const/4 p1, 0x5

    .line 21
    if-eq v0, p1, :cond_1

    .line 22
    .line 23
    const/4 p1, 0x6

    .line 24
    if-eq v0, p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    return-object p1

    .line 28
    :cond_0
    new-instance p1, Landroid/view/animation/AnticipateInterpolator;

    .line 29
    .line 30
    invoke-direct {p1}, Landroid/view/animation/AnticipateInterpolator;-><init>()V

    .line 31
    .line 32
    .line 33
    return-object p1

    .line 34
    :cond_1
    new-instance p1, Landroid/view/animation/OvershootInterpolator;

    .line 35
    .line 36
    invoke-direct {p1}, Landroid/view/animation/OvershootInterpolator;-><init>()V

    .line 37
    .line 38
    .line 39
    return-object p1

    .line 40
    :cond_2
    new-instance p1, Landroid/view/animation/BounceInterpolator;

    .line 41
    .line 42
    invoke-direct {p1}, Landroid/view/animation/BounceInterpolator;-><init>()V

    .line 43
    .line 44
    .line 45
    return-object p1

    .line 46
    :cond_3
    new-instance p1, Landroid/view/animation/DecelerateInterpolator;

    .line 47
    .line 48
    invoke-direct {p1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 49
    .line 50
    .line 51
    return-object p1

    .line 52
    :cond_4
    new-instance p1, Landroid/view/animation/AccelerateInterpolator;

    .line 53
    .line 54
    invoke-direct {p1}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 55
    .line 56
    .line 57
    return-object p1

    .line 58
    :cond_5
    new-instance p1, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 59
    .line 60
    invoke-direct {p1}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 61
    .line 62
    .line 63
    return-object p1

    .line 64
    :cond_6
    iget-object p1, p0, Lcom/ninja/engine/gH;->OooOOO:Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/ninja/engine/oOOoO;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oOOoO;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    new-instance v0, Lcom/ninja/engine/gH$OooO00o;

    .line 71
    .line 72
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/gH$OooO00o;-><init>(Lcom/ninja/engine/gH;Lcom/ninja/engine/oOOoO;)V

    .line 73
    .line 74
    .line 75
    return-object v0

    .line 76
    :cond_7
    iget v0, p0, Lcom/ninja/engine/gH;->OooOOOO:I

    .line 77
    .line 78
    invoke-static {p1, v0}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    return-object p1
.end method

.method public OooO0o0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/gH;->OooO0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0oO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/gH;->OooOo0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0oo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/gH;->OooOo0o:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/gH;->OooO0OO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0O()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/gH;->OooO0Oo:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    return v0
.end method

.method public final synthetic OooOO0o([Landroid/view/View;)V
    .locals 8

    .line 1
    iget v0, p0, Lcom/ninja/engine/gH;->OooOOo0:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, -0x1

    .line 5
    if-eq v0, v2, :cond_0

    .line 6
    .line 7
    array-length v0, p1

    .line 8
    const/4 v3, 0x0

    .line 9
    :goto_0
    if-ge v3, v0, :cond_0

    .line 10
    .line 11
    aget-object v4, p1, v3

    .line 12
    .line 13
    iget v5, p0, Lcom/ninja/engine/gH;->OooOOo0:I

    .line 14
    .line 15
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 16
    .line 17
    .line 18
    move-result-wide v6

    .line 19
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    invoke-virtual {v4, v5, v6}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v3, v3, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget v0, p0, Lcom/ninja/engine/gH;->OooOOo:I

    .line 30
    .line 31
    if-eq v0, v2, :cond_1

    .line 32
    .line 33
    array-length v0, p1

    .line 34
    :goto_1
    if-ge v1, v0, :cond_1

    .line 35
    .line 36
    aget-object v2, p1, v1

    .line 37
    .line 38
    iget v3, p0, Lcom/ninja/engine/gH;->OooOOo:I

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    invoke-virtual {v2, v3, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    add-int/lit8 v1, v1, 0x1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    return-void
.end method

.method public final OooOOO(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 7

    .line 1
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object p2

    sget-object v0, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO000O0O:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result p2

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p2, :cond_14

    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v1

    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0Ooooo:I

    if-ne v1, v2, :cond_0

    iget v2, p0, Lcom/ninja/engine/gH;->OooO0O0:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/gH;->OooO0O0:I

    goto/16 :goto_3

    :cond_0
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0Oo0oo:I

    const/4 v3, 0x3

    const/4 v4, -0x1

    if-ne v1, v2, :cond_3

    sget-boolean v2, Lcom/ninja/engine/m7;->o000Oo00:Z

    if-eqz v2, :cond_1

    iget v2, p0, Lcom/ninja/engine/gH;->OooOO0O:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    iput v2, p0, Lcom/ninja/engine/gH;->OooOO0O:I

    if-ne v2, v4, :cond_13

    :goto_1
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/ninja/engine/gH;->OooOO0o:Ljava/lang/String;

    goto/16 :goto_3

    :cond_1
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object v2

    iget v2, v2, Landroid/util/TypedValue;->type:I

    if-ne v2, v3, :cond_2

    goto :goto_1

    :cond_2
    iget v2, p0, Lcom/ninja/engine/gH;->OooOO0O:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/gH;->OooOO0O:I

    goto/16 :goto_3

    :cond_3
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0OO0oo:I

    if-ne v1, v2, :cond_4

    iget v2, p0, Lcom/ninja/engine/gH;->OooO0OO:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/gH;->OooO0OO:I

    goto/16 :goto_3

    :cond_4
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0OoOoO:I

    if-ne v1, v2, :cond_5

    iget-boolean v2, p0, Lcom/ninja/engine/gH;->OooO0Oo:Z

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, p0, Lcom/ninja/engine/gH;->OooO0Oo:Z

    goto/16 :goto_3

    :cond_5
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0OOooO:I

    if-ne v1, v2, :cond_6

    iget v2, p0, Lcom/ninja/engine/gH;->OooO0o0:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/gH;->OooO0o0:I

    goto/16 :goto_3

    :cond_6
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0OoOO0:I

    if-ne v1, v2, :cond_7

    iget v2, p0, Lcom/ninja/engine/gH;->OooO:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/gH;->OooO:I

    goto/16 :goto_3

    :cond_7
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->ooOOOOoo:I

    if-ne v1, v2, :cond_8

    iget v2, p0, Lcom/ninja/engine/gH;->OooOO0:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/gH;->OooOO0:I

    goto/16 :goto_3

    :cond_8
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0OOo0o:I

    if-ne v1, v2, :cond_9

    iget v2, p0, Lcom/ninja/engine/gH;->OooO0o:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/gH;->OooO0o:I

    goto/16 :goto_3

    :cond_9
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0OOoO0:I

    if-ne v1, v2, :cond_d

    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    move-result-object v2

    iget v2, v2, Landroid/util/TypedValue;->type:I

    const/4 v5, -0x2

    const/4 v6, 0x1

    if-ne v2, v6, :cond_a

    invoke-virtual {p1, v1, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/gH;->OooOOOO:I

    if-eq v1, v4, :cond_13

    :goto_2
    iput v5, p0, Lcom/ninja/engine/gH;->OooOOO0:I

    goto/16 :goto_3

    :cond_a
    if-ne v2, v3, :cond_c

    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lcom/ninja/engine/gH;->OooOOO:Ljava/lang/String;

    if-eqz v2, :cond_b

    const-string v3, "/"

    invoke-virtual {v2, v3}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v2

    if-lez v2, :cond_b

    invoke-virtual {p1, v1, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/gH;->OooOOOO:I

    goto :goto_2

    :cond_b
    iput v4, p0, Lcom/ninja/engine/gH;->OooOOO0:I

    goto :goto_3

    :cond_c
    iget v2, p0, Lcom/ninja/engine/gH;->OooOOO0:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/gH;->OooOOO0:I

    goto :goto_3

    :cond_d
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO000OOo:I

    if-ne v1, v2, :cond_e

    iget v2, p0, Lcom/ninja/engine/gH;->OooOOo0:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/gH;->OooOOo0:I

    goto :goto_3

    :cond_e
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO000O:I

    if-ne v1, v2, :cond_f

    iget v2, p0, Lcom/ninja/engine/gH;->OooOOo:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/gH;->OooOOo:I

    goto :goto_3

    :cond_f
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0OoOOO:I

    if-ne v1, v2, :cond_10

    iget v2, p0, Lcom/ninja/engine/gH;->OooOOoo:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/gH;->OooOOoo:I

    goto :goto_3

    :cond_10
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0OOooo:I

    if-ne v1, v2, :cond_11

    iget v2, p0, Lcom/ninja/engine/gH;->OooOo00:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/gH;->OooOo00:I

    goto :goto_3

    :cond_11
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO0o0o:I

    if-ne v1, v2, :cond_12

    iget v2, p0, Lcom/ninja/engine/gH;->OooOo0O:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/gH;->OooOo0O:I

    goto :goto_3

    :cond_12
    sget v2, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO000O0o:I

    if-ne v1, v2, :cond_13

    iget v2, p0, Lcom/ninja/engine/gH;->OooOo0:I

    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/gH;->OooOo0:I

    :cond_13
    :goto_3
    add-int/lit8 v0, v0, 0x1

    goto/16 :goto_0

    :cond_14
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public OooOOO0(Landroid/view/View;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget v1, p0, Lcom/ninja/engine/gH;->OooOO0O:I

    .line 6
    .line 7
    const/4 v2, -0x1

    .line 8
    if-ne v1, v2, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/gH;->OooOO0o:Ljava/lang/String;

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    return v0

    .line 15
    :cond_1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/gH;->OooO0Oo(Landroid/view/View;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_2

    .line 20
    .line 21
    return v0

    .line 22
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iget v2, p0, Lcom/ninja/engine/gH;->OooOO0O:I

    .line 27
    .line 28
    const/4 v3, 0x1

    .line 29
    if-ne v1, v2, :cond_3

    .line 30
    .line 31
    return v3

    .line 32
    :cond_3
    iget-object v1, p0, Lcom/ninja/engine/gH;->OooOO0o:Ljava/lang/String;

    .line 33
    .line 34
    if-nez v1, :cond_4

    .line 35
    .line 36
    return v0

    .line 37
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    instance-of v1, v1, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    .line 42
    .line 43
    if-eqz v1, :cond_5

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    .line 50
    .line 51
    iget-object p1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->Ooooo0o:Ljava/lang/String;

    .line 52
    .line 53
    if-eqz p1, :cond_5

    .line 54
    .line 55
    iget-object v1, p0, Lcom/ninja/engine/gH;->OooOO0o:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p1, v1}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_5

    .line 62
    .line 63
    return v3

    .line 64
    :cond_5
    return v0
.end method

.method public OooOOOO(Z)V
    .locals 0

    .line 1
    xor-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    iput-boolean p1, p0, Lcom/ninja/engine/gH;->OooO0Oo:Z

    .line 4
    .line 5
    return-void
.end method

.method public OooOOOo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/gH;->OooO0O0:I

    .line 2
    .line 3
    return-void
.end method

.method public OooOOo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/gH;->OooOo0o:I

    .line 2
    .line 3
    return-void
.end method

.method public OooOOo0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/gH;->OooOo0:I

    .line 2
    .line 3
    return-void
.end method

.method public OooOOoo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/gH;->OooOo0O:I

    .line 2
    .line 3
    return-void
.end method

.method public OooOo0(I)Z
    .locals 4

    .line 1
    iget v0, p0, Lcom/ninja/engine/gH;->OooO0OO:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne v0, v2, :cond_1

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    :cond_0
    return v1

    .line 11
    :cond_1
    const/4 v3, 0x2

    .line 12
    if-ne v0, v3, :cond_3

    .line 13
    .line 14
    if-ne p1, v2, :cond_2

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    :cond_2
    return v1

    .line 18
    :cond_3
    const/4 v3, 0x3

    .line 19
    if-ne v0, v3, :cond_4

    .line 20
    .line 21
    if-nez p1, :cond_4

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    :cond_4
    return v1
.end method

.method public OooOo00(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/gH;->OooO0OO:I

    .line 2
    .line 3
    return-void
.end method

.method public final OooOo0O(Lcom/ninja/engine/q7$OooO0O0;Landroid/view/View;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/ninja/engine/gH;->OooO:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lcom/ninja/engine/q7$OooO0O0;->Oooo0oo(I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget v0, p0, Lcom/ninja/engine/gH;->OooO0o0:I

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lcom/ninja/engine/q7$OooO0O0;->OoooOO0(I)V

    .line 12
    .line 13
    .line 14
    iget v0, p0, Lcom/ninja/engine/gH;->OooOOO0:I

    .line 15
    .line 16
    iget-object v2, p0, Lcom/ninja/engine/gH;->OooOOO:Ljava/lang/String;

    .line 17
    .line 18
    iget v3, p0, Lcom/ninja/engine/gH;->OooOOOO:I

    .line 19
    .line 20
    invoke-virtual {p1, v0, v2, v3}, Lcom/ninja/engine/q7$OooO0O0;->OoooO00(ILjava/lang/String;I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    iget-object v0, p0, Lcom/ninja/engine/gH;->OooO0oO:Lcom/ninja/engine/oooooOO;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oooooOO;->OooO0Oo(I)Ljava/util/ArrayList;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, Lcom/ninja/engine/oooooOO;

    .line 36
    .line 37
    invoke-direct {v1}, Lcom/ninja/engine/oooooOO;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_1

    .line 49
    .line 50
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Lcom/ninja/engine/ooooOoo;

    .line 55
    .line 56
    invoke-virtual {v2}, Lcom/ninja/engine/ooooOoo;->OooO0O0()Lcom/ninja/engine/ooooOoo;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v2, p2}, Lcom/ninja/engine/ooooOoo;->OooOO0O(I)Lcom/ninja/engine/ooooOoo;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v1, v2}, Lcom/ninja/engine/oooooOO;->OooO0OO(Lcom/ninja/engine/ooooOoo;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    invoke-virtual {p1, v1}, Lcom/ninja/engine/q7$OooO0O0;->OooOo00(Lcom/ninja/engine/oooooOO;)V

    .line 69
    .line 70
    .line 71
    :cond_2
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "ViewTransition("

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/gH;->OooOOOo:Landroid/content/Context;

    .line 12
    .line 13
    iget v2, p0, Lcom/ninja/engine/gH;->OooO0O0:I

    .line 14
    .line 15
    invoke-static {v1, v2}, Lcom/ninja/engine/oO0ooO0o;->OooO(Landroid/content/Context;I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, ")"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method
