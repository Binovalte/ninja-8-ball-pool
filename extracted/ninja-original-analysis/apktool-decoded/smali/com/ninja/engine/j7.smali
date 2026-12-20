.class public Lcom/ninja/engine/j7;
.super Lcom/ninja/engine/f7;
.source "SourceFile"


# static fields
.field public static final OoooO0:Ljava/lang/String; = "KeyTimeCycle"

.field public static final OoooO00:Ljava/lang/String; = "KeyTimeCycle"

.field public static final OoooO0O:I = 0x3


# instance fields
.field public OooOoO:I

.field public OooOoO0:Ljava/lang/String;

.field public OooOoOO:F

.field public OooOoo:F

.field public OooOoo0:F

.field public OooOooO:F

.field public OooOooo:F

.field public Oooo:F

.field public Oooo0:F

.field public Oooo000:F

.field public Oooo00O:F

.field public Oooo00o:F

.field public Oooo0O0:F

.field public Oooo0OO:F

.field public Oooo0o:I

.field public Oooo0o0:F

.field public Oooo0oO:Ljava/lang/String;

.field public Oooo0oo:F


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/f7;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/ninja/engine/j7;->OooOoO:I

    .line 6
    .line 7
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 8
    .line 9
    iput v0, p0, Lcom/ninja/engine/j7;->OooOoOO:F

    .line 10
    .line 11
    iput v0, p0, Lcom/ninja/engine/j7;->OooOoo0:F

    .line 12
    .line 13
    iput v0, p0, Lcom/ninja/engine/j7;->OooOoo:F

    .line 14
    .line 15
    iput v0, p0, Lcom/ninja/engine/j7;->OooOooO:F

    .line 16
    .line 17
    iput v0, p0, Lcom/ninja/engine/j7;->OooOooo:F

    .line 18
    .line 19
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo000:F

    .line 20
    .line 21
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo00O:F

    .line 22
    .line 23
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo00o:F

    .line 24
    .line 25
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo0:F

    .line 26
    .line 27
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo0O0:F

    .line 28
    .line 29
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo0OO:F

    .line 30
    .line 31
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo0o0:F

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    iput v1, p0, Lcom/ninja/engine/j7;->Oooo0o:I

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    iput-object v1, p0, Lcom/ninja/engine/j7;->Oooo0oO:Ljava/lang/String;

    .line 38
    .line 39
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo0oo:F

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo:F

    .line 43
    .line 44
    const/4 v0, 0x3

    .line 45
    iput v0, p0, Lcom/ninja/engine/f7;->OooOO0O:I

    .line 46
    .line 47
    new-instance v0, Ljava/util/HashMap;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lcom/ninja/engine/f7;->OooOO0o:Ljava/util/HashMap;

    .line 53
    .line 54
    return-void
.end method


# virtual methods
.method public OooO(Ljava/util/HashSet;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/j7;->OooOoOO:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "alpha"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    iget v0, p0, Lcom/ninja/engine/j7;->OooOoo0:F

    .line 15
    .line 16
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    const-string v0, "elevation"

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    :cond_1
    iget v0, p0, Lcom/ninja/engine/j7;->OooOoo:F

    .line 28
    .line 29
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    const-string v0, "rotationZ"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    :cond_2
    iget v0, p0, Lcom/ninja/engine/j7;->OooOooO:F

    .line 41
    .line 42
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_3

    .line 47
    .line 48
    const-string v0, "rotationX"

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    :cond_3
    iget v0, p0, Lcom/ninja/engine/j7;->OooOooo:F

    .line 54
    .line 55
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_4

    .line 60
    .line 61
    const-string v0, "rotationY"

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    :cond_4
    iget v0, p0, Lcom/ninja/engine/j7;->Oooo00O:F

    .line 67
    .line 68
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_5

    .line 73
    .line 74
    const-string v0, "scaleX"

    .line 75
    .line 76
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    :cond_5
    iget v0, p0, Lcom/ninja/engine/j7;->Oooo00o:F

    .line 80
    .line 81
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-nez v0, :cond_6

    .line 86
    .line 87
    const-string v0, "scaleY"

    .line 88
    .line 89
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    :cond_6
    iget v0, p0, Lcom/ninja/engine/j7;->Oooo000:F

    .line 93
    .line 94
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_7

    .line 99
    .line 100
    const-string v0, "pathRotate"

    .line 101
    .line 102
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    :cond_7
    iget v0, p0, Lcom/ninja/engine/j7;->Oooo0:F

    .line 106
    .line 107
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-nez v0, :cond_8

    .line 112
    .line 113
    const-string v0, "translationX"

    .line 114
    .line 115
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    :cond_8
    iget v0, p0, Lcom/ninja/engine/j7;->Oooo0O0:F

    .line 119
    .line 120
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-nez v0, :cond_9

    .line 125
    .line 126
    const-string v0, "translationY"

    .line 127
    .line 128
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    :cond_9
    iget v0, p0, Lcom/ninja/engine/j7;->Oooo0OO:F

    .line 132
    .line 133
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-nez v0, :cond_a

    .line 138
    .line 139
    const-string v0, "translationZ"

    .line 140
    .line 141
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    :cond_a
    iget-object v0, p0, Lcom/ninja/engine/f7;->OooOO0o:Ljava/util/HashMap;

    .line 145
    .line 146
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-lez v0, :cond_b

    .line 151
    .line 152
    iget-object v0, p0, Lcom/ninja/engine/f7;->OooOO0o:Ljava/util/HashMap;

    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    if-eqz v1, :cond_b

    .line 167
    .line 168
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    check-cast v1, Ljava/lang/String;

    .line 173
    .line 174
    new-instance v2, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    const-string v3, "CUSTOM,"

    .line 180
    .line 181
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-virtual {p1, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    goto :goto_0

    .line 195
    :cond_b
    return-void
.end method

.method public OooO00o(II)Z
    .locals 1

    .line 1
    const/16 v0, 0x64

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    const/16 v0, 0x1a5

    .line 6
    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/f7;->OooO00o(II)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    iput p2, p0, Lcom/ninja/engine/j7;->Oooo0o:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    iput p2, p0, Lcom/ninja/engine/f7;->OooO0oo:I

    .line 18
    .line 19
    :goto_0
    const/4 p1, 0x1

    .line 20
    return p1
.end method

.method public OooO0O0(IF)Z
    .locals 1

    .line 1
    const/16 v0, 0x13b

    .line 2
    .line 3
    if-eq p1, v0, :cond_5

    .line 4
    .line 5
    const/16 v0, 0x191

    .line 6
    .line 7
    if-eq p1, v0, :cond_4

    .line 8
    .line 9
    const/16 v0, 0x193

    .line 10
    .line 11
    if-eq p1, v0, :cond_3

    .line 12
    .line 13
    const/16 v0, 0x1a0

    .line 14
    .line 15
    if-eq p1, v0, :cond_2

    .line 16
    .line 17
    const/16 v0, 0x1a7

    .line 18
    .line 19
    if-eq p1, v0, :cond_1

    .line 20
    .line 21
    const/16 v0, 0x1a8

    .line 22
    .line 23
    if-eq p1, v0, :cond_0

    .line 24
    .line 25
    packed-switch p1, :pswitch_data_0

    .line 26
    .line 27
    .line 28
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/f7;->OooO0O0(IF)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    return p1

    .line 33
    :pswitch_0
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p0, p1}, Lcom/ninja/engine/f7;->OooOo00(Ljava/lang/Object;)F

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    iput p1, p0, Lcom/ninja/engine/j7;->Oooo00o:F

    .line 42
    .line 43
    goto/16 :goto_0

    .line 44
    .line 45
    :pswitch_1
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p0, p1}, Lcom/ninja/engine/f7;->OooOo00(Ljava/lang/Object;)F

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    iput p1, p0, Lcom/ninja/engine/j7;->Oooo00O:F

    .line 54
    .line 55
    goto/16 :goto_0

    .line 56
    .line 57
    :pswitch_2
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p0, p1}, Lcom/ninja/engine/f7;->OooOo00(Ljava/lang/Object;)F

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    iput p1, p0, Lcom/ninja/engine/j7;->OooOoo:F

    .line 66
    .line 67
    goto/16 :goto_0

    .line 68
    .line 69
    :pswitch_3
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p0, p1}, Lcom/ninja/engine/f7;->OooOo00(Ljava/lang/Object;)F

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    iput p1, p0, Lcom/ninja/engine/j7;->OooOooo:F

    .line 78
    .line 79
    goto/16 :goto_0

    .line 80
    .line 81
    :pswitch_4
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p0, p1}, Lcom/ninja/engine/f7;->OooOo00(Ljava/lang/Object;)F

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    iput p1, p0, Lcom/ninja/engine/j7;->OooOooO:F

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :pswitch_5
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p0, p1}, Lcom/ninja/engine/f7;->OooOo00(Ljava/lang/Object;)F

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    iput p1, p0, Lcom/ninja/engine/j7;->OooOoo0:F

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :pswitch_6
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p0, p1}, Lcom/ninja/engine/f7;->OooOo00(Ljava/lang/Object;)F

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    iput p1, p0, Lcom/ninja/engine/j7;->Oooo0OO:F

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :pswitch_7
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {p0, p1}, Lcom/ninja/engine/f7;->OooOo00(Ljava/lang/Object;)F

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    iput p1, p0, Lcom/ninja/engine/j7;->Oooo0O0:F

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :pswitch_8
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p0, p1}, Lcom/ninja/engine/f7;->OooOo00(Ljava/lang/Object;)F

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    iput p1, p0, Lcom/ninja/engine/j7;->Oooo0:F

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_0
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-virtual {p0, p1}, Lcom/ninja/engine/f7;->OooOo00(Ljava/lang/Object;)F

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    iput p1, p0, Lcom/ninja/engine/j7;->Oooo:F

    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_1
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p0, p1}, Lcom/ninja/engine/f7;->OooOo00(Ljava/lang/Object;)F

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    iput p1, p0, Lcom/ninja/engine/j7;->Oooo0oo:F

    .line 156
    .line 157
    goto :goto_0

    .line 158
    :cond_2
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-virtual {p0, p1}, Lcom/ninja/engine/f7;->OooOo00(Ljava/lang/Object;)F

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    iput p1, p0, Lcom/ninja/engine/j7;->Oooo000:F

    .line 167
    .line 168
    goto :goto_0

    .line 169
    :cond_3
    iput p2, p0, Lcom/ninja/engine/j7;->OooOoOO:F

    .line 170
    .line 171
    goto :goto_0

    .line 172
    :cond_4
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-virtual {p0, p1}, Lcom/ninja/engine/f7;->OooOo0(Ljava/lang/Object;)I

    .line 177
    .line 178
    .line 179
    move-result p1

    .line 180
    iput p1, p0, Lcom/ninja/engine/j7;->OooOoO:I

    .line 181
    .line 182
    goto :goto_0

    .line 183
    :cond_5
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    invoke-virtual {p0, p1}, Lcom/ninja/engine/f7;->OooOo00(Ljava/lang/Object;)F

    .line 188
    .line 189
    .line 190
    move-result p1

    .line 191
    iput p1, p0, Lcom/ninja/engine/j7;->Oooo0o0:F

    .line 192
    .line 193
    :goto_0
    const/4 p1, 0x1

    .line 194
    return p1

    .line 195
    :pswitch_data_0
    .packed-switch 0x130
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

.method public OooO0OO(ILjava/lang/String;)Z
    .locals 1

    .line 1
    const/16 v0, 0x1a4

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    const/16 v0, 0x1a5

    .line 6
    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/f7;->OooO0OO(ILjava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, 0x7

    .line 15
    iput p1, p0, Lcom/ninja/engine/j7;->Oooo0o:I

    .line 16
    .line 17
    iput-object p2, p0, Lcom/ninja/engine/j7;->Oooo0oO:Ljava/lang/String;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    iput-object p2, p0, Lcom/ninja/engine/j7;->OooOoO0:Ljava/lang/String;

    .line 21
    .line 22
    :goto_0
    const/4 p1, 0x1

    .line 23
    return p1
.end method

.method public OooO0Oo(IZ)Z
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/f7;->OooO0Oo(IZ)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public OooO0o(Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/Au;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OooO0o0(Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/mC;->OooO00o(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public OooO0oO()Lcom/ninja/engine/f7;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/j7;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/j7;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/j7;->OooOo0o(Lcom/ninja/engine/f7;)Lcom/ninja/engine/j7;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public bridge synthetic OooO0oo(Lcom/ninja/engine/f7;)Lcom/ninja/engine/f7;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j7;->OooOo0o(Lcom/ninja/engine/f7;)Lcom/ninja/engine/j7;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooOo0O(Ljava/util/HashMap;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/wz;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/ninja/engine/wz;

    if-nez v3, :cond_1

    goto :goto_0

    :cond_1
    const-string v2, "CUSTOM"

    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    const/4 v4, 0x7

    if-eqz v2, :cond_2

    invoke-virtual {v1, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/ninja/engine/f7;->OooOO0o:Ljava/util/HashMap;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Lcom/ninja/engine/oO0oO00o;

    if-eqz v6, :cond_0

    move-object v4, v3

    check-cast v4, Lcom/ninja/engine/wz$OooO0O0;

    iget v5, p0, Lcom/ninja/engine/f7;->OooO0oo:I

    iget v7, p0, Lcom/ninja/engine/j7;->Oooo0oo:F

    iget v8, p0, Lcom/ninja/engine/j7;->Oooo0o:I

    iget v9, p0, Lcom/ninja/engine/j7;->Oooo:F

    invoke-virtual/range {v4 .. v9}, Lcom/ninja/engine/wz$OooO0O0;->OooO0oO(ILcom/ninja/engine/oO0oO00o;FIF)V

    goto :goto_0

    :cond_2
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    const/4 v5, -0x1

    sparse-switch v2, :sswitch_data_0

    :goto_1
    const/4 v4, -0x1

    goto/16 :goto_2

    :sswitch_0
    const-string v2, "pathRotate"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    goto :goto_1

    :cond_3
    const/16 v4, 0xb

    goto/16 :goto_2

    :sswitch_1
    const-string v2, "alpha"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_1

    :cond_4
    const/16 v4, 0xa

    goto/16 :goto_2

    :sswitch_2
    const-string v2, "elevation"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_5

    goto :goto_1

    :cond_5
    const/16 v4, 0x9

    goto/16 :goto_2

    :sswitch_3
    const-string v2, "scaleY"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    goto :goto_1

    :cond_6
    const/16 v4, 0x8

    goto :goto_2

    :sswitch_4
    const-string v2, "scaleX"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_e

    goto :goto_1

    :sswitch_5
    const-string v2, "progress"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    goto :goto_1

    :cond_7
    const/4 v4, 0x6

    goto :goto_2

    :sswitch_6
    const-string v2, "translationZ"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8

    goto :goto_1

    :cond_8
    const/4 v4, 0x5

    goto :goto_2

    :sswitch_7
    const-string v2, "translationY"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    goto :goto_1

    :cond_9
    const/4 v4, 0x4

    goto :goto_2

    :sswitch_8
    const-string v2, "translationX"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_a

    goto :goto_1

    :cond_a
    const/4 v4, 0x3

    goto :goto_2

    :sswitch_9
    const-string v2, "rotationZ"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_b

    goto :goto_1

    :cond_b
    const/4 v4, 0x2

    goto :goto_2

    :sswitch_a
    const-string v2, "rotationY"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_c

    goto :goto_1

    :cond_c
    const/4 v4, 0x1

    goto :goto_2

    :sswitch_b
    const-string v2, "rotationX"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    goto/16 :goto_1

    :cond_d
    const/4 v4, 0x0

    :cond_e
    :goto_2
    packed-switch v4, :pswitch_data_0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "UNKNOWN addValues \""

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "KeyTimeCycles"

    invoke-static {v2, v1}, Lcom/ninja/engine/iF;->OooO0o(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_0
    iget v1, p0, Lcom/ninja/engine/j7;->Oooo000:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    iget v4, p0, Lcom/ninja/engine/f7;->OooO0oo:I

    iget v5, p0, Lcom/ninja/engine/j7;->Oooo000:F

    :goto_3
    iget v6, p0, Lcom/ninja/engine/j7;->Oooo0oo:F

    iget v7, p0, Lcom/ninja/engine/j7;->Oooo0o:I

    iget v8, p0, Lcom/ninja/engine/j7;->Oooo:F

    invoke-virtual/range {v3 .. v8}, Lcom/ninja/engine/wz;->OooO0OO(IFFIF)V

    goto/16 :goto_0

    :pswitch_1
    iget v1, p0, Lcom/ninja/engine/j7;->OooOoOO:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    iget v4, p0, Lcom/ninja/engine/f7;->OooO0oo:I

    iget v5, p0, Lcom/ninja/engine/j7;->OooOoOO:F

    goto :goto_3

    :pswitch_2
    iget v1, p0, Lcom/ninja/engine/j7;->Oooo0OO:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    :goto_4
    iget v4, p0, Lcom/ninja/engine/f7;->OooO0oo:I

    iget v5, p0, Lcom/ninja/engine/j7;->Oooo0OO:F

    goto :goto_3

    :pswitch_3
    iget v1, p0, Lcom/ninja/engine/j7;->Oooo00o:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    iget v4, p0, Lcom/ninja/engine/f7;->OooO0oo:I

    iget v5, p0, Lcom/ninja/engine/j7;->Oooo00o:F

    goto :goto_3

    :pswitch_4
    iget v1, p0, Lcom/ninja/engine/j7;->Oooo00O:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    iget v4, p0, Lcom/ninja/engine/f7;->OooO0oo:I

    iget v5, p0, Lcom/ninja/engine/j7;->Oooo00O:F

    goto :goto_3

    :pswitch_5
    iget v1, p0, Lcom/ninja/engine/j7;->Oooo0o0:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    iget v4, p0, Lcom/ninja/engine/f7;->OooO0oo:I

    iget v5, p0, Lcom/ninja/engine/j7;->Oooo0o0:F

    goto :goto_3

    :pswitch_6
    iget v1, p0, Lcom/ninja/engine/j7;->Oooo0OO:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_4

    :pswitch_7
    iget v1, p0, Lcom/ninja/engine/j7;->Oooo0O0:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    iget v4, p0, Lcom/ninja/engine/f7;->OooO0oo:I

    iget v5, p0, Lcom/ninja/engine/j7;->Oooo0O0:F

    goto :goto_3

    :pswitch_8
    iget v1, p0, Lcom/ninja/engine/j7;->Oooo0:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    iget v4, p0, Lcom/ninja/engine/f7;->OooO0oo:I

    iget v5, p0, Lcom/ninja/engine/j7;->Oooo0:F

    goto :goto_3

    :pswitch_9
    iget v1, p0, Lcom/ninja/engine/j7;->OooOoo:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    iget v4, p0, Lcom/ninja/engine/f7;->OooO0oo:I

    iget v5, p0, Lcom/ninja/engine/j7;->OooOoo:F

    goto :goto_3

    :pswitch_a
    iget v1, p0, Lcom/ninja/engine/j7;->OooOooo:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    iget v4, p0, Lcom/ninja/engine/f7;->OooO0oo:I

    iget v5, p0, Lcom/ninja/engine/j7;->OooOooo:F

    goto/16 :goto_3

    :pswitch_b
    iget v1, p0, Lcom/ninja/engine/j7;->OooOooO:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    iget v4, p0, Lcom/ninja/engine/f7;->OooO0oo:I

    iget v5, p0, Lcom/ninja/engine/j7;->OooOooO:F

    goto/16 :goto_3

    :cond_f
    return-void

    :sswitch_data_0
    .sparse-switch
        -0x4a771f66 -> :sswitch_b
        -0x4a771f65 -> :sswitch_a
        -0x4a771f64 -> :sswitch_9
        -0x490b9c39 -> :sswitch_8
        -0x490b9c38 -> :sswitch_7
        -0x490b9c37 -> :sswitch_6
        -0x3bab3dd3 -> :sswitch_5
        -0x3621dfb2 -> :sswitch_4
        -0x3621dfb1 -> :sswitch_3
        -0x42d1a3 -> :sswitch_2
        0x589b15e -> :sswitch_1
        0x2fdfbde0 -> :sswitch_0
    .end sparse-switch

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

.method public OooOo0o(Lcom/ninja/engine/f7;)Lcom/ninja/engine/j7;
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/f7;->OooO0oo(Lcom/ninja/engine/f7;)Lcom/ninja/engine/f7;

    .line 2
    .line 3
    .line 4
    check-cast p1, Lcom/ninja/engine/j7;

    .line 5
    .line 6
    iget-object v0, p1, Lcom/ninja/engine/j7;->OooOoO0:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/ninja/engine/j7;->OooOoO0:Ljava/lang/String;

    .line 9
    .line 10
    iget v0, p1, Lcom/ninja/engine/j7;->OooOoO:I

    .line 11
    .line 12
    iput v0, p0, Lcom/ninja/engine/j7;->OooOoO:I

    .line 13
    .line 14
    iget v0, p1, Lcom/ninja/engine/j7;->Oooo0o:I

    .line 15
    .line 16
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo0o:I

    .line 17
    .line 18
    iget v0, p1, Lcom/ninja/engine/j7;->Oooo0oo:F

    .line 19
    .line 20
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo0oo:F

    .line 21
    .line 22
    iget v0, p1, Lcom/ninja/engine/j7;->Oooo:F

    .line 23
    .line 24
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo:F

    .line 25
    .line 26
    iget v0, p1, Lcom/ninja/engine/j7;->Oooo0o0:F

    .line 27
    .line 28
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo0o0:F

    .line 29
    .line 30
    iget v0, p1, Lcom/ninja/engine/j7;->OooOoOO:F

    .line 31
    .line 32
    iput v0, p0, Lcom/ninja/engine/j7;->OooOoOO:F

    .line 33
    .line 34
    iget v0, p1, Lcom/ninja/engine/j7;->OooOoo0:F

    .line 35
    .line 36
    iput v0, p0, Lcom/ninja/engine/j7;->OooOoo0:F

    .line 37
    .line 38
    iget v0, p1, Lcom/ninja/engine/j7;->OooOoo:F

    .line 39
    .line 40
    iput v0, p0, Lcom/ninja/engine/j7;->OooOoo:F

    .line 41
    .line 42
    iget v0, p1, Lcom/ninja/engine/j7;->Oooo000:F

    .line 43
    .line 44
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo000:F

    .line 45
    .line 46
    iget v0, p1, Lcom/ninja/engine/j7;->OooOooO:F

    .line 47
    .line 48
    iput v0, p0, Lcom/ninja/engine/j7;->OooOooO:F

    .line 49
    .line 50
    iget v0, p1, Lcom/ninja/engine/j7;->OooOooo:F

    .line 51
    .line 52
    iput v0, p0, Lcom/ninja/engine/j7;->OooOooo:F

    .line 53
    .line 54
    iget v0, p1, Lcom/ninja/engine/j7;->Oooo00O:F

    .line 55
    .line 56
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo00O:F

    .line 57
    .line 58
    iget v0, p1, Lcom/ninja/engine/j7;->Oooo00o:F

    .line 59
    .line 60
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo00o:F

    .line 61
    .line 62
    iget v0, p1, Lcom/ninja/engine/j7;->Oooo0:F

    .line 63
    .line 64
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo0:F

    .line 65
    .line 66
    iget v0, p1, Lcom/ninja/engine/j7;->Oooo0O0:F

    .line 67
    .line 68
    iput v0, p0, Lcom/ninja/engine/j7;->Oooo0O0:F

    .line 69
    .line 70
    iget p1, p1, Lcom/ninja/engine/j7;->Oooo0OO:F

    .line 71
    .line 72
    iput p1, p0, Lcom/ninja/engine/j7;->Oooo0OO:F

    .line 73
    .line 74
    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/j7;->OooO0oO()Lcom/ninja/engine/f7;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
