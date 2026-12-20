.class public Lcom/ninja/engine/o0OO0o00$OooO0o0;
.super Lcom/ninja/engine/oOoOoO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0OO0o00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o0"
.end annotation


# instance fields
.field public final OooOo0:Landroid/graphics/Rect;

.field public final OooOo00:Lcom/ninja/engine/o0OO0o00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OO0o00<",
            "***>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0OO0o00;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0OO0o00<",
            "***>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/oOoOoO;-><init>(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Rect;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo0:Landroid/graphics/Rect;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public OooOoo(FF)I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 3
    .line 4
    invoke-virtual {v1}, Lcom/ninja/engine/o0OO0o00;->getValues()Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-ge v0, v1, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo0:Landroid/graphics/Rect;

    .line 17
    .line 18
    invoke-virtual {v1, v0, v2}, Lcom/ninja/engine/o0OO0o00;->o0OO00O(ILandroid/graphics/Rect;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo0:Landroid/graphics/Rect;

    .line 22
    .line 23
    float-to-int v2, p1

    .line 24
    float-to-int v3, p2

    .line 25
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Rect;->contains(II)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    return v0

    .line 32
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 p1, -0x1

    .line 36
    return p1
.end method

.method public OooOooO(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 3
    .line 4
    invoke-virtual {v1}, Lcom/ninja/engine/o0OO0o00;->getValues()Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-ge v0, v1, :cond_0

    .line 13
    .line 14
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public Oooo0oO(IILandroid/os/Bundle;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->isEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    const/16 v0, 0x1000

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    const/16 v3, 0x2000

    .line 15
    .line 16
    if-eq p2, v0, :cond_4

    .line 17
    .line 18
    if-eq p2, v3, :cond_4

    .line 19
    .line 20
    const v0, 0x102003d

    .line 21
    .line 22
    .line 23
    if-eq p2, v0, :cond_1

    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    if-eqz p3, :cond_3

    .line 27
    .line 28
    const-string p2, "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"

    .line 29
    .line 30
    invoke-virtual {p3, p2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    invoke-virtual {p3, p2}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    iget-object p3, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 42
    .line 43
    invoke-static {p3, p1, p2}, Lcom/ninja/engine/o0OO0o00;->OooO0o0(Lcom/ninja/engine/o0OO0o00;IF)Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_3

    .line 48
    .line 49
    :goto_0
    iget-object p2, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 50
    .line 51
    invoke-static {p2}, Lcom/ninja/engine/o0OO0o00;->OooO0o(Lcom/ninja/engine/o0OO0o00;)V

    .line 52
    .line 53
    .line 54
    iget-object p2, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 55
    .line 56
    invoke-virtual {p2}, Landroid/view/View;->postInvalidate()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOoOoO;->Oooo00O(I)V

    .line 60
    .line 61
    .line 62
    return v2

    .line 63
    :cond_3
    :goto_1
    return v1

    .line 64
    :cond_4
    iget-object p3, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 65
    .line 66
    const/16 v0, 0x14

    .line 67
    .line 68
    invoke-static {p3, v0}, Lcom/ninja/engine/o0OO0o00;->OooO0oO(Lcom/ninja/engine/o0OO0o00;I)F

    .line 69
    .line 70
    .line 71
    move-result p3

    .line 72
    if-ne p2, v3, :cond_5

    .line 73
    .line 74
    neg-float p3, p3

    .line 75
    :cond_5
    iget-object p2, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 76
    .line 77
    invoke-virtual {p2}, Lcom/ninja/engine/o0OO0o00;->o000oOoO()Z

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    if-eqz p2, :cond_6

    .line 82
    .line 83
    neg-float p3, p3

    .line 84
    :cond_6
    iget-object p2, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 85
    .line 86
    invoke-virtual {p2}, Lcom/ninja/engine/o0OO0o00;->getValues()Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    check-cast p2, Ljava/lang/Float;

    .line 95
    .line 96
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    add-float/2addr p2, p3

    .line 101
    iget-object p3, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 102
    .line 103
    invoke-virtual {p3}, Lcom/ninja/engine/o0OO0o00;->getValueFrom()F

    .line 104
    .line 105
    .line 106
    move-result p3

    .line 107
    iget-object v0, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 108
    .line 109
    invoke-virtual {v0}, Lcom/ninja/engine/o0OO0o00;->getValueTo()F

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    invoke-static {p2, p3, v0}, Lcom/ninja/engine/B5;->OooO0Oo(FFF)F

    .line 114
    .line 115
    .line 116
    move-result p2

    .line 117
    iget-object p3, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 118
    .line 119
    invoke-static {p3, p1, p2}, Lcom/ninja/engine/o0OO0o00;->OooO0o0(Lcom/ninja/engine/o0OO0o00;IF)Z

    .line 120
    .line 121
    .line 122
    move-result p2

    .line 123
    if-eqz p2, :cond_7

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_7
    return v1
.end method

.method public OoooO0(ILcom/ninja/engine/o0000OOO;)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lcom/ninja/engine/o0000OOO$OooO00o;->Oooo0o:Lcom/ninja/engine/o0000OOO$OooO00o;

    .line 3
    .line 4
    invoke-virtual {p2, v1}, Lcom/ninja/engine/o0000OOO;->OooO0O0(Lcom/ninja/engine/o0000OOO$OooO00o;)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/ninja/engine/o0OO0o00;->getValues()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Ljava/lang/Float;

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iget-object v3, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 24
    .line 25
    invoke-virtual {v3}, Lcom/ninja/engine/o0OO0o00;->getValueFrom()F

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    iget-object v4, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 30
    .line 31
    invoke-virtual {v4}, Lcom/ninja/engine/o0OO0o00;->getValueTo()F

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    iget-object v5, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 36
    .line 37
    invoke-virtual {v5}, Landroid/view/View;->isEnabled()Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_1

    .line 42
    .line 43
    cmpl-float v5, v2, v3

    .line 44
    .line 45
    if-lez v5, :cond_0

    .line 46
    .line 47
    const/16 v5, 0x2000

    .line 48
    .line 49
    invoke-virtual {p2, v5}, Lcom/ninja/engine/o0000OOO;->OooO00o(I)V

    .line 50
    .line 51
    .line 52
    :cond_0
    cmpg-float v5, v2, v4

    .line 53
    .line 54
    if-gez v5, :cond_1

    .line 55
    .line 56
    const/16 v5, 0x1000

    .line 57
    .line 58
    invoke-virtual {p2, v5}, Lcom/ninja/engine/o0000OOO;->OooO00o(I)V

    .line 59
    .line 60
    .line 61
    :cond_1
    invoke-static {v0, v3, v4, v2}, Lcom/ninja/engine/o0000OOO$OooO0oo;->OooO0o0(IFFF)Lcom/ninja/engine/o0000OOO$OooO0oo;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {p2, v3}, Lcom/ninja/engine/o0000OOO;->o000o000(Lcom/ninja/engine/o0000OOO$OooO0oo;)V

    .line 66
    .line 67
    .line 68
    const-class v3, Landroid/widget/SeekBar;

    .line 69
    .line 70
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-virtual {p2, v3}, Lcom/ninja/engine/o0000OOO;->o0000oOO(Ljava/lang/CharSequence;)V

    .line 75
    .line 76
    .line 77
    new-instance v3, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    iget-object v4, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 83
    .line 84
    invoke-virtual {v4}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    if-eqz v4, :cond_2

    .line 89
    .line 90
    iget-object v4, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 91
    .line 92
    invoke-virtual {v4}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v4, ","

    .line 100
    .line 101
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    :cond_2
    iget-object v4, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 105
    .line 106
    invoke-static {v4, v2}, Lcom/ninja/engine/o0OO0o00;->OooO0Oo(Lcom/ninja/engine/o0OO0o00;F)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    iget-object v4, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 111
    .line 112
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    sget v5, Lcom/ninja/engine/ak$OooOOO0;->o000000o:I

    .line 117
    .line 118
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-le v1, v0, :cond_3

    .line 127
    .line 128
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OoooOoo(I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    :cond_3
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 133
    .line 134
    const-string v5, "%s, %s"

    .line 135
    .line 136
    const/4 v6, 0x2

    .line 137
    new-array v6, v6, [Ljava/lang/Object;

    .line 138
    .line 139
    const/4 v7, 0x0

    .line 140
    aput-object v4, v6, v7

    .line 141
    .line 142
    aput-object v2, v6, v0

    .line 143
    .line 144
    invoke-static {v1, v5, v6}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {p2, v0}, Lcom/ninja/engine/o0000OOO;->o000O000(Ljava/lang/CharSequence;)V

    .line 156
    .line 157
    .line 158
    iget-object v0, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 159
    .line 160
    iget-object v1, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo0:Landroid/graphics/Rect;

    .line 161
    .line 162
    invoke-virtual {v0, p1, v1}, Lcom/ninja/engine/o0OO0o00;->o0OO00O(ILandroid/graphics/Rect;)V

    .line 163
    .line 164
    .line 165
    iget-object p1, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo0:Landroid/graphics/Rect;

    .line 166
    .line 167
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o0000OoO(Landroid/graphics/Rect;)V

    .line 168
    .line 169
    .line 170
    return-void
.end method

.method public final OoooOoo(I)Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0OO0o00;->getValues()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    sget v0, Lcom/ninja/engine/ak$OooOOO0;->o000000:I

    .line 22
    .line 23
    :goto_0
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_0
    if-nez p1, :cond_1

    .line 29
    .line 30
    iget-object p1, p0, Lcom/ninja/engine/o0OO0o00$OooO0o0;->OooOo00:Lcom/ninja/engine/o0OO0o00;

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    sget v0, Lcom/ninja/engine/ak$OooOOO0;->o000000O:I

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const-string p1, ""

    .line 40
    .line 41
    return-object p1
.end method
