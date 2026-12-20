.class public Lcom/ninja/engine/oOOOOoOO;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"

# interfaces
.implements Landroid/graphics/drawable/Drawable$Callback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oOOOOoOO$OooO0Oo;,
        Lcom/ninja/engine/oOOOOoOO$OooO0O0;,
        Lcom/ninja/engine/oOOOOoOO$OooO0OO;
    }
.end annotation


# static fields
.field public static final OooOooo:Z = false

.field public static final Oooo000:Ljava/lang/String; = "DrawableContainerCompat"

.field public static final Oooo00O:Z = true


# instance fields
.field public OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

.field public OooOo:Z

.field public OooOo0:Landroid/graphics/drawable/Drawable;

.field public OooOo00:Landroid/graphics/Rect;

.field public OooOo0O:Landroid/graphics/drawable/Drawable;

.field public OooOo0o:I

.field public OooOoO:Z

.field public OooOoO0:I

.field public OooOoOO:Ljava/lang/Runnable;

.field public OooOoo:J

.field public OooOoo0:J

.field public OooOooO:Lcom/ninja/engine/oOOOOoOO$OooO0OO;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0xff

    .line 5
    .line 6
    iput v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0o:I

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoO0:I

    .line 10
    .line 11
    return-void
.end method

.method public static OooO0oO(Landroid/content/res/Resources;I)I
    .locals 0
    .param p0    # Landroid/content/res/Resources;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    iget p1, p0, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 9
    .line 10
    :goto_0
    if-nez p1, :cond_1

    .line 11
    .line 12
    const/16 p1, 0xa0

    .line 13
    .line 14
    :cond_1
    return p1
.end method


# virtual methods
.method public OooO(Lcom/ninja/engine/oOOOOoOO$OooO0Oo;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    iget v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoO0:I

    .line 4
    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooO0oo(I)Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOOOoOO;->OooO0o0(Landroid/graphics/drawable/Drawable;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    iput-object p1, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    return-void
.end method

.method public OooO00o(Z)V
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo:Z

    .line 3
    .line 4
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 5
    .line 6
    .line 7
    move-result-wide v1

    .line 8
    iget-object v3, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    const-wide/16 v4, 0xff

    .line 11
    .line 12
    const-wide/16 v6, 0x0

    .line 13
    .line 14
    const/4 v8, 0x0

    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    iget-wide v9, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoo0:J

    .line 18
    .line 19
    cmp-long v11, v9, v6

    .line 20
    .line 21
    if-eqz v11, :cond_2

    .line 22
    .line 23
    cmp-long v11, v9, v1

    .line 24
    .line 25
    if-gtz v11, :cond_1

    .line 26
    .line 27
    iget v9, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0o:I

    .line 28
    .line 29
    invoke-virtual {v3, v9}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 30
    .line 31
    .line 32
    :cond_0
    iput-wide v6, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoo0:J

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    sub-long/2addr v9, v1

    .line 36
    mul-long v9, v9, v4

    .line 37
    .line 38
    long-to-int v10, v9

    .line 39
    iget-object v9, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 40
    .line 41
    iget v9, v9, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOoOO:I

    .line 42
    .line 43
    div-int/2addr v10, v9

    .line 44
    rsub-int v9, v10, 0xff

    .line 45
    .line 46
    iget v10, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0o:I

    .line 47
    .line 48
    mul-int v9, v9, v10

    .line 49
    .line 50
    div-int/lit16 v9, v9, 0xff

    .line 51
    .line 52
    invoke-virtual {v3, v9}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 53
    .line 54
    .line 55
    const/4 v3, 0x1

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    :goto_0
    const/4 v3, 0x0

    .line 58
    :goto_1
    iget-object v9, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 59
    .line 60
    if-eqz v9, :cond_3

    .line 61
    .line 62
    iget-wide v10, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoo:J

    .line 63
    .line 64
    cmp-long v12, v10, v6

    .line 65
    .line 66
    if-eqz v12, :cond_5

    .line 67
    .line 68
    cmp-long v12, v10, v1

    .line 69
    .line 70
    if-gtz v12, :cond_4

    .line 71
    .line 72
    invoke-virtual {v9, v8, v8}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 73
    .line 74
    .line 75
    const/4 v0, 0x0

    .line 76
    iput-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 77
    .line 78
    :cond_3
    iput-wide v6, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoo:J

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_4
    sub-long/2addr v10, v1

    .line 82
    mul-long v10, v10, v4

    .line 83
    .line 84
    long-to-int v3, v10

    .line 85
    iget-object v4, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 86
    .line 87
    iget v4, v4, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOoo0:I

    .line 88
    .line 89
    div-int/2addr v3, v4

    .line 90
    iget v4, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0o:I

    .line 91
    .line 92
    mul-int v3, v3, v4

    .line 93
    .line 94
    div-int/lit16 v3, v3, 0xff

    .line 95
    .line 96
    invoke-virtual {v9, v3}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 97
    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_5
    :goto_2
    move v0, v3

    .line 101
    :goto_3
    if-eqz p1, :cond_6

    .line 102
    .line 103
    if-eqz v0, :cond_6

    .line 104
    .line 105
    iget-object p1, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoOO:Ljava/lang/Runnable;

    .line 106
    .line 107
    const-wide/16 v3, 0x10

    .line 108
    .line 109
    add-long/2addr v1, v3

    .line 110
    invoke-virtual {p0, p1, v1, v2}, Landroid/graphics/drawable/Drawable;->scheduleSelf(Ljava/lang/Runnable;J)V

    .line 111
    .line 112
    .line 113
    :cond_6
    return-void
.end method

.method public OooO0O0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooO0Oo()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoO:Z

    .line 8
    .line 9
    return-void
.end method

.method public OooO0OO()Lcom/ninja/engine/oOOOOoOO$OooO0Oo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoO0:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0o()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOOoOO;->isAutoMirrored()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/ninja/engine/oOOOOoO;->OooO0o(Landroid/graphics/drawable/Drawable;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    :goto_0
    return v1
.end method

.method public final OooO0o0(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOooO:Lcom/ninja/engine/oOOOOoOO$OooO0OO;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/oOOOOoOO$OooO0OO;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0OO;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOooO:Lcom/ninja/engine/oOOOOoOO$OooO0OO;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOooO:Lcom/ninja/engine/oOOOOoOO$OooO0OO;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOOoOO$OooO0OO;->OooO0O0(Landroid/graphics/drawable/Drawable$Callback;)Lcom/ninja/engine/oOOOOoOO$OooO0OO;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 23
    .line 24
    .line 25
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 26
    .line 27
    iget v0, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOoOO:I

    .line 28
    .line 29
    if-gtz v0, :cond_1

    .line 30
    .line 31
    iget-boolean v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo:Z

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0o:I

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 44
    .line 45
    iget-boolean v1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOooo:Z

    .line 46
    .line 47
    if-eqz v1, :cond_2

    .line 48
    .line 49
    iget-object v0, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOooO:Landroid/graphics/ColorFilter;

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    iget-boolean v1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->Oooo00o:Z

    .line 56
    .line 57
    if-eqz v1, :cond_3

    .line 58
    .line 59
    iget-object v0, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->Oooo000:Landroid/content/res/ColorStateList;

    .line 60
    .line 61
    invoke-static {p1, v0}, Lcom/ninja/engine/oOOOOoO;->OooOOOO(Landroid/graphics/drawable/Drawable;Landroid/content/res/ColorStateList;)V

    .line 62
    .line 63
    .line 64
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 65
    .line 66
    iget-boolean v1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->Oooo0:Z

    .line 67
    .line 68
    if-eqz v1, :cond_4

    .line 69
    .line 70
    iget-object v0, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->Oooo00O:Landroid/graphics/PorterDuff$Mode;

    .line 71
    .line 72
    invoke-static {p1, v0}, Lcom/ninja/engine/oOOOOoO;->OooOOOo(Landroid/graphics/drawable/Drawable;Landroid/graphics/PorterDuff$Mode;)V

    .line 73
    .line 74
    .line 75
    :cond_4
    :goto_1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    const/4 v1, 0x1

    .line 80
    invoke-virtual {p1, v0, v1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 84
    .line 85
    iget-boolean v0, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOo:Z

    .line 86
    .line 87
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setDither(Z)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLevel()I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 109
    .line 110
    .line 111
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 112
    .line 113
    const/16 v1, 0x17

    .line 114
    .line 115
    if-lt v0, v1, :cond_5

    .line 116
    .line 117
    invoke-static {p0}, Lcom/ninja/engine/oOOOOoO;->OooO0o(Landroid/graphics/drawable/Drawable;)I

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    invoke-static {p1, v0}, Lcom/ninja/engine/oOOOOoO;->OooOOO0(Landroid/graphics/drawable/Drawable;I)Z

    .line 122
    .line 123
    .line 124
    :cond_5
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 125
    .line 126
    iget-boolean v0, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOoo:Z

    .line 127
    .line 128
    invoke-static {p1, v0}, Lcom/ninja/engine/oOOOOoO;->OooOO0(Landroid/graphics/drawable/Drawable;Z)V

    .line 129
    .line 130
    .line 131
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo00:Landroid/graphics/Rect;

    .line 132
    .line 133
    if-eqz v0, :cond_6

    .line 134
    .line 135
    iget v1, v0, Landroid/graphics/Rect;->left:I

    .line 136
    .line 137
    iget v2, v0, Landroid/graphics/Rect;->top:I

    .line 138
    .line 139
    iget v3, v0, Landroid/graphics/Rect;->right:I

    .line 140
    .line 141
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 142
    .line 143
    invoke-static {p1, v1, v2, v3, v0}, Lcom/ninja/engine/oOOOOoO;->OooOO0o(Landroid/graphics/drawable/Drawable;IIII)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 144
    .line 145
    .line 146
    :cond_6
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOooO:Lcom/ninja/engine/oOOOOoOO$OooO0OO;

    .line 147
    .line 148
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0OO;->OooO00o()Landroid/graphics/drawable/Drawable$Callback;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 153
    .line 154
    .line 155
    return-void

    .line 156
    :goto_2
    iget-object v1, p0, Lcom/ninja/engine/oOOOOoOO;->OooOooO:Lcom/ninja/engine/oOOOOoOO$OooO0OO;

    .line 157
    .line 158
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOOoOO$OooO0OO;->OooO00o()Landroid/graphics/drawable/Drawable$Callback;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {p1, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 163
    .line 164
    .line 165
    throw v0
.end method

.method public OooO0oo(I)Z
    .locals 9

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoO0:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 12
    .line 13
    iget v0, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOoo0:I

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    const-wide/16 v5, 0x0

    .line 17
    .line 18
    if-lez v0, :cond_3

    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0, v1, v1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iput-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 34
    .line 35
    iget v0, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOoo0:I

    .line 36
    .line 37
    int-to-long v0, v0

    .line 38
    add-long/2addr v0, v2

    .line 39
    iput-wide v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoo:J

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iput-object v4, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 43
    .line 44
    iput-wide v5, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoo:J

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 48
    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    invoke-virtual {v0, v1, v1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 52
    .line 53
    .line 54
    :cond_4
    :goto_0
    if-ltz p1, :cond_6

    .line 55
    .line 56
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 57
    .line 58
    iget v1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooO0oo:I

    .line 59
    .line 60
    if-ge p1, v1, :cond_6

    .line 61
    .line 62
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooO0oo(I)Landroid/graphics/drawable/Drawable;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iput-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 67
    .line 68
    iput p1, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoO0:I

    .line 69
    .line 70
    if-eqz v0, :cond_7

    .line 71
    .line 72
    iget-object p1, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 73
    .line 74
    iget p1, p1, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOoOO:I

    .line 75
    .line 76
    if-lez p1, :cond_5

    .line 77
    .line 78
    int-to-long v7, p1

    .line 79
    add-long/2addr v2, v7

    .line 80
    iput-wide v2, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoo0:J

    .line 81
    .line 82
    :cond_5
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oOOOOoOO;->OooO0o0(Landroid/graphics/drawable/Drawable;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_6
    iput-object v4, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 87
    .line 88
    const/4 p1, -0x1

    .line 89
    iput p1, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoO0:I

    .line 90
    .line 91
    :cond_7
    :goto_1
    iget-wide v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoo0:J

    .line 92
    .line 93
    const/4 p1, 0x1

    .line 94
    cmp-long v2, v0, v5

    .line 95
    .line 96
    if-nez v2, :cond_8

    .line 97
    .line 98
    iget-wide v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoo:J

    .line 99
    .line 100
    cmp-long v2, v0, v5

    .line 101
    .line 102
    if-eqz v2, :cond_a

    .line 103
    .line 104
    :cond_8
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoOO:Ljava/lang/Runnable;

    .line 105
    .line 106
    if-nez v0, :cond_9

    .line 107
    .line 108
    new-instance v0, Lcom/ninja/engine/oOOOOoOO$OooO00o;

    .line 109
    .line 110
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOOOOoOO$OooO00o;-><init>(Lcom/ninja/engine/oOOOOoOO;)V

    .line 111
    .line 112
    .line 113
    iput-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoOO:Ljava/lang/Runnable;

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_9
    invoke-virtual {p0, v0}, Landroid/graphics/drawable/Drawable;->unscheduleSelf(Ljava/lang/Runnable;)V

    .line 117
    .line 118
    .line 119
    :goto_2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOOOoOO;->OooO00o(Z)V

    .line 120
    .line 121
    .line 122
    :cond_a
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 123
    .line 124
    .line 125
    return p1
.end method

.method public OooOO0(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOOOoOO;->OooO0oo(I)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooOO0O(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOoOO:I

    .line 4
    .line 5
    return-void
.end method

.method public OooOO0o(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOoo0:I

    .line 4
    .line 5
    return-void
.end method

.method public final OooOOO0(Landroid/content/res/Resources;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOoo(Landroid/content/res/Resources;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public applyTheme(Landroid/content/res/Resources$Theme;)V
    .locals 1
    .param p1    # Landroid/content/res/Resources$Theme;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x15
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooO0O0(Landroid/content/res/Resources$Theme;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public canApplyTheme()Z
    .locals 1
    .annotation build Lcom/ninja/engine/am;
        value = 0x15
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->canApplyTheme()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 1
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public getAlpha()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0o:I

    .line 2
    .line 3
    return v0
.end method

.method public getChangingConfigurations()I
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->getChangingConfigurations()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->getChangingConfigurations()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    or-int/2addr v0, v1

    .line 12
    return v0
.end method

.method public final getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooO0OO()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOOoOO;->getChangingConfigurations()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iput v1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooO0Oo:I

    .line 16
    .line 17
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return-object v0
.end method

.method public getCurrent()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHotspotBounds(Landroid/graphics/Rect;)V
    .locals 1
    .param p1    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo00:Landroid/graphics/Rect;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->getHotspotBounds(Landroid/graphics/Rect;)V

    .line 10
    .line 11
    .line 12
    :goto_0
    return-void
.end method

.method public getIntrinsicHeight()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOo00()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOO0()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v0, -0x1

    .line 26
    :goto_0
    return v0
.end method

.method public getIntrinsicWidth()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOo00()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOOO()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v0, -0x1

    .line 26
    :goto_0
    return v0
.end method

.method public getMinimumHeight()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOo00()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOO0O()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getMinimumHeight()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    :goto_0
    return v0
.end method

.method public getMinimumWidth()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOo00()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOO0o()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getMinimumWidth()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    :goto_0
    return v0
.end method

.method public getOpacity()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOOo0()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    :goto_0
    const/4 v0, -0x2

    .line 20
    :goto_1
    return v0
.end method

.method public getOutline(Landroid/graphics/Outline;)V
    .locals 1
    .param p1    # Landroid/graphics/Outline;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x15
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/ninja/engine/oOOOOoOO$OooO0O0;->OooO0O0(Landroid/graphics/drawable/Drawable;Landroid/graphics/Outline;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getPadding(Landroid/graphics/Rect;)Z
    .locals 3
    .param p1    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOOO0()Landroid/graphics/Rect;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 10
    .line 11
    .line 12
    iget v1, v0, Landroid/graphics/Rect;->left:I

    .line 13
    .line 14
    iget v2, v0, Landroid/graphics/Rect;->top:I

    .line 15
    .line 16
    or-int/2addr v1, v2

    .line 17
    iget v2, v0, Landroid/graphics/Rect;->bottom:I

    .line 18
    .line 19
    or-int/2addr v1, v2

    .line 20
    iget v0, v0, Landroid/graphics/Rect;->right:I

    .line 21
    .line 22
    or-int/2addr v0, v1

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOOoOO;->OooO0o()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    iget v1, p1, Landroid/graphics/Rect;->left:I

    .line 49
    .line 50
    iget v2, p1, Landroid/graphics/Rect;->right:I

    .line 51
    .line 52
    iput v2, p1, Landroid/graphics/Rect;->left:I

    .line 53
    .line 54
    iput v1, p1, Landroid/graphics/Rect;->right:I

    .line 55
    .line 56
    :cond_3
    return v0
.end method

.method public invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOOoo()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    if-ne p1, v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p1, p0}, Landroid/graphics/drawable/Drawable$Callback;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public isAutoMirrored()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOoo:Z

    .line 4
    .line 5
    return v0
.end method

.method public isStateful()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOo0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public jumpToCurrentState()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->jumpToCurrentState()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->jumpToCurrentState()V

    .line 20
    .line 21
    .line 22
    iget-boolean v2, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo:Z

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    iget-object v2, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    iget v3, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0o:I

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 31
    .line 32
    .line 33
    :cond_1
    iget-wide v2, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoo:J

    .line 34
    .line 35
    const-wide/16 v4, 0x0

    .line 36
    .line 37
    cmp-long v6, v2, v4

    .line 38
    .line 39
    if-eqz v6, :cond_2

    .line 40
    .line 41
    iput-wide v4, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoo:J

    .line 42
    .line 43
    const/4 v0, 0x1

    .line 44
    :cond_2
    iget-wide v2, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoo0:J

    .line 45
    .line 46
    cmp-long v6, v2, v4

    .line 47
    .line 48
    if-eqz v6, :cond_3

    .line 49
    .line 50
    iput-wide v4, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoo0:J

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    move v1, v0

    .line 54
    :goto_1
    if-eqz v1, :cond_4

    .line 55
    .line 56
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 57
    .line 58
    .line 59
    :cond_4
    return-void
.end method

.method public mutate()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoO:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-ne v0, p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOOoOO;->OooO0OO()Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOo0O()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oOOOOoOO;->OooO(Lcom/ninja/engine/oOOOOoOO$OooO0Oo;)V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoO:Z

    .line 23
    .line 24
    :cond_0
    return-object p0
.end method

.method public onBoundsChange(Landroid/graphics/Rect;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public onLayoutDirectionChanged(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOOoOO;->OooO0Oo()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, p1, v1}, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOoOO(II)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public onLevelChange(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :cond_1
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method public onStateChange([I)Z
    .locals 1
    .param p1    # [I
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :cond_1
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method public scheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p1, p0, p2, p3, p4}, Landroid/graphics/drawable/Drawable$Callback;->scheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public setAlpha(I)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0o:I

    .line 6
    .line 7
    if-eq v0, p1, :cond_2

    .line 8
    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo:Z

    .line 11
    .line 12
    iput p1, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0o:I

    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    iget-wide v1, p0, Lcom/ninja/engine/oOOOOoOO;->OooOoo0:J

    .line 19
    .line 20
    const-wide/16 v3, 0x0

    .line 21
    .line 22
    cmp-long v5, v1, v3

    .line 23
    .line 24
    if-nez v5, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOOOoOO;->OooO00o(Z)V

    .line 32
    .line 33
    .line 34
    :cond_2
    :goto_0
    return-void
.end method

.method public setAutoMirrored(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOoo:Z

    .line 4
    .line 5
    if-eq v1, p1, :cond_0

    .line 6
    .line 7
    iput-boolean p1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOoo:Z

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {v0, p1}, Lcom/ninja/engine/oOOOOoO;->OooOO0(Landroid/graphics/drawable/Drawable;Z)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOooo:Z

    .line 5
    .line 6
    iget-object v1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOooO:Landroid/graphics/ColorFilter;

    .line 7
    .line 8
    if-eq v1, p1, :cond_0

    .line 9
    .line 10
    iput-object p1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOooO:Landroid/graphics/ColorFilter;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public setDither(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOo:Z

    .line 4
    .line 5
    if-eq v1, p1, :cond_0

    .line 6
    .line 7
    iput-boolean p1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->OooOo:Z

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setDither(Z)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public setHotspot(FF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0, p1, p2}, Lcom/ninja/engine/oOOOOoO;->OooOO0O(Landroid/graphics/drawable/Drawable;FF)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setHotspotBounds(IIII)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo00:Landroid/graphics/Rect;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/graphics/Rect;

    .line 6
    .line 7
    invoke-direct {v0, p1, p2, p3, p4}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo00:Landroid/graphics/Rect;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 14
    .line 15
    .line 16
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-static {v0, p1, p2, p3, p4}, Lcom/ninja/engine/oOOOOoO;->OooOO0o(Landroid/graphics/drawable/Drawable;IIII)V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public setTint(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOOOoOO;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setTintList(Landroid/content/res/ColorStateList;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->Oooo00o:Z

    .line 5
    .line 6
    iget-object v1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->Oooo000:Landroid/content/res/ColorStateList;

    .line 7
    .line 8
    if-eq v1, p1, :cond_0

    .line 9
    .line 10
    iput-object p1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->Oooo000:Landroid/content/res/ColorStateList;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    invoke-static {v0, p1}, Lcom/ninja/engine/oOOOOoO;->OooOOOO(Landroid/graphics/drawable/Drawable;Landroid/content/res/ColorStateList;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public setTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 2
    .param p1    # Landroid/graphics/PorterDuff$Mode;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOOoo:Lcom/ninja/engine/oOOOOoOO$OooO0Oo;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->Oooo0:Z

    .line 5
    .line 6
    iget-object v1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->Oooo00O:Landroid/graphics/PorterDuff$Mode;

    .line 7
    .line 8
    if-eq v1, p1, :cond_0

    .line 9
    .line 10
    iput-object p1, v0, Lcom/ninja/engine/oOOOOoOO$OooO0Oo;->Oooo00O:Landroid/graphics/PorterDuff$Mode;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    invoke-static {v0, p1}, Lcom/ninja/engine/oOOOOoO;->OooOOOo(Landroid/graphics/drawable/Drawable;Landroid/graphics/PorterDuff$Mode;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public setVisible(ZZ)Z
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1, p1, p2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1, p1, p2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 17
    .line 18
    .line 19
    :cond_1
    return v0
.end method

.method public unscheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoOO;->OooOo0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p1, p0, p2}, Landroid/graphics/drawable/Drawable$Callback;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
