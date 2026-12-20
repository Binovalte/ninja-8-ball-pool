.class public Lcom/ninja/engine/H1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO:I = 0xa

.field public static final OooO00o:F = 1.0f

.field public static final OooO0O0:F = 0.54f

.field public static final OooO0OO:F = 0.38f

.field public static final OooO0Oo:F = 0.32f

.field public static final OooO0o:I = 0x28

.field public static final OooO0o0:F = 0.12f

.field public static final OooO0oO:I = 0x64

.field public static final OooO0oo:I = 0x5a

.field public static final OooOO0:I = 0x5e

.field public static final OooOO0O:I = 0x5c

.field public static final OooOO0o:I = 0x50

.field public static final OooOOO:I = 0x1e

.field public static final OooOOO0:I = 0x14

.field public static final OooOOOO:I = 0x5a

.field public static final OooOOOo:I = 0xc

.field public static final OooOOo:I = 0x6

.field public static final OooOOo0:I = 0x11


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO(IZ)Lcom/ninja/engine/oO000o0;
    .locals 4
    .param p0    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/16 v0, 0x5a

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Lcom/ninja/engine/oO000o0;

    .line 6
    .line 7
    const/16 v1, 0x28

    .line 8
    .line 9
    invoke-static {p0, v1}, Lcom/ninja/engine/H1;->OooO0oO(II)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/16 v2, 0x64

    .line 14
    .line 15
    invoke-static {p0, v2}, Lcom/ninja/engine/H1;->OooO0oO(II)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-static {p0, v0}, Lcom/ninja/engine/H1;->OooO0oO(II)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/16 v3, 0xa

    .line 24
    .line 25
    invoke-static {p0, v3}, Lcom/ninja/engine/H1;->OooO0oO(II)I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    invoke-direct {p1, v1, v2, v0, p0}, Lcom/ninja/engine/oO000o0;-><init>(IIII)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance p1, Lcom/ninja/engine/oO000o0;

    .line 34
    .line 35
    const/16 v1, 0x50

    .line 36
    .line 37
    invoke-static {p0, v1}, Lcom/ninja/engine/H1;->OooO0oO(II)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/16 v2, 0x14

    .line 42
    .line 43
    invoke-static {p0, v2}, Lcom/ninja/engine/H1;->OooO0oO(II)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    const/16 v3, 0x1e

    .line 48
    .line 49
    invoke-static {p0, v3}, Lcom/ninja/engine/H1;->OooO0oO(II)I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    invoke-static {p0, v0}, Lcom/ninja/engine/H1;->OooO0oO(II)I

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    invoke-direct {p1, v1, v2, v3, p0}, Lcom/ninja/engine/oO000o0;-><init>(IIII)V

    .line 58
    .line 59
    .line 60
    :goto_0
    return-object p1
.end method

.method public static OooO00o(II)I
    .locals 1
    .param p0    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-static {p0}, Landroid/graphics/Color;->alpha(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    mul-int v0, v0, p1

    .line 6
    .line 7
    div-int/lit16 v0, v0, 0xff

    .line 8
    .line 9
    invoke-static {p0, v0}, Lcom/ninja/engine/oO000o0o;->OooOooO(II)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static OooO0O0(Landroid/content/Context;II)I
    .locals 0
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/H1;->OooO0o(Landroid/content/Context;I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    :cond_0
    return p2
.end method

.method public static OooO0OO(Landroid/content/Context;ILjava/lang/String;)I
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/m1;->OooO(Landroid/content/Context;ILjava/lang/String;)Landroid/util/TypedValue;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1}, Lcom/ninja/engine/H1;->OooOo0o(Landroid/content/Context;Landroid/util/TypedValue;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static OooO0Oo(Landroid/view/View;I)I
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, p1}, Lcom/ninja/engine/m1;->OooOO0(Landroid/view/View;I)Landroid/util/TypedValue;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {v0, p0}, Lcom/ninja/engine/H1;->OooOo0o(Landroid/content/Context;Landroid/util/TypedValue;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static OooO0o(Landroid/content/Context;I)Ljava/lang/Integer;
    .locals 0
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/m1;->OooO00o(Landroid/content/Context;I)Landroid/util/TypedValue;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/ninja/engine/H1;->OooOo0o(Landroid/content/Context;Landroid/util/TypedValue;)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    :goto_0
    return-object p0
.end method

.method public static OooO0o0(Landroid/view/View;II)I
    .locals 0
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/H1;->OooO0O0(Landroid/content/Context;II)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static OooO0oO(II)I
    .locals 2
    .param p0    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
            to = 0x64L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/ooO0O000;->OooO0O0(I)Lcom/ninja/engine/ooO0O000;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    int-to-double v0, p1

    .line 6
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/ooO0O000;->OooOO0(D)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/ooO0O000;->OooOO0O()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static OooO0oo(III)I
    .locals 0
    .param p0    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
            to = 0x64L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/H1;->OooO0oO(II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Lcom/ninja/engine/ooO0O000;->OooO0O0(I)Lcom/ninja/engine/ooO0O000;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    int-to-double p1, p2

    .line 10
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/ooO0O000;->OooO0oO(D)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/ooO0O000;->OooOO0O()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static OooOO0(Landroid/content/Context;I)Lcom/ninja/engine/oO000o0;
    .locals 0
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/H1;->OooOOo(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p1, p0}, Lcom/ninja/engine/H1;->OooO(IZ)Lcom/ninja/engine/oO000o0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static OooOO0O(Landroid/content/Context;ILandroid/content/res/ColorStateList;)Landroid/content/res/ColorStateList;
    .locals 0
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .param p2    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/m1;->OooO00o(Landroid/content/Context;I)Landroid/util/TypedValue;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/ninja/engine/H1;->OooOo(Landroid/content/Context;Landroid/util/TypedValue;)Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    if-nez p0, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move-object p2, p0

    .line 17
    :goto_1
    return-object p2
.end method

.method public static OooOO0o(Landroid/content/Context;I)Landroid/content/res/ColorStateList;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/m1;->OooO00o(Landroid/content/Context;I)Landroid/util/TypedValue;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    iget v1, p1, Landroid/util/TypedValue;->resourceId:I

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-static {p0, v1}, Lcom/ninja/engine/oO0O0oO;->OooO0oo(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_1
    iget p0, p1, Landroid/util/TypedValue;->data:I

    .line 19
    .line 20
    if-eqz p0, :cond_2

    .line 21
    .line 22
    invoke-static {p0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_2
    return-object v0
.end method

.method public static OooOOO(Landroid/content/Context;I)I
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/H1;->OooOOo(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/16 p0, 0x5c

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/16 p0, 0x11

    .line 11
    .line 12
    :goto_0
    const/4 v0, 0x6

    .line 13
    invoke-static {p1, p0, v0}, Lcom/ninja/engine/H1;->OooO0oo(III)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static OooOOO0(Landroid/content/Context;I)I
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/H1;->OooOOo(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/16 p0, 0x5e

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/16 p0, 0xc

    .line 11
    .line 12
    :goto_0
    const/4 v0, 0x6

    .line 13
    invoke-static {p1, p0, v0}, Lcom/ninja/engine/H1;->OooO0oo(III)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static OooOOOO(II)I
    .locals 0
    .param p0    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/o0OOoOOO;->OooO0O0(II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static OooOOOo(Landroid/content/Context;I)I
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o00Oo0O:I

    .line 2
    .line 3
    const-class v1, Lcom/ninja/engine/H1;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {p0, v0, v1}, Lcom/ninja/engine/H1;->OooO0OO(Landroid/content/Context;ILjava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    invoke-static {p1, p0}, Lcom/ninja/engine/H1;->OooOOOO(II)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static OooOOo(Landroid/content/Context;)Z
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0OooOo:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {p0, v0, v1}, Lcom/ninja/engine/m1;->OooO0O0(Landroid/content/Context;IZ)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public static OooOOo0(I)Z
    .locals 4
    .param p0    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/oO000o0o;->OooOOO(I)D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    .line 8
    .line 9
    cmpl-double p0, v0, v2

    .line 10
    .line 11
    if-lez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    :goto_0
    return p0
.end method

.method public static OooOOoo(II)I
    .locals 0
    .param p0    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-static {p1, p0}, Lcom/ninja/engine/oO000o0o;->OooOo0O(II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static OooOo(Landroid/content/Context;Landroid/util/TypedValue;)Landroid/content/res/ColorStateList;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/util/TypedValue;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget v0, p1, Landroid/util/TypedValue;->resourceId:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0, v0}, Lcom/ninja/engine/oO0O0oO;->OooO0oo(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget p0, p1, Landroid/util/TypedValue;->data:I

    .line 11
    .line 12
    invoke-static {p0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static OooOo0(Landroid/view/View;II)I
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-static {p0, p1, p2, v0}, Lcom/ninja/engine/H1;->OooOo0O(Landroid/view/View;IIF)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static OooOo00(IIF)I
    .locals 1
    .param p0    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p2    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    mul-float v0, v0, p2

    .line 7
    .line 8
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    invoke-static {p1, p2}, Lcom/ninja/engine/oO000o0o;->OooOooO(II)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-static {p0, p1}, Lcom/ninja/engine/H1;->OooOOoo(II)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public static OooOo0O(Landroid/view/View;IIF)I
    .locals 0
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .param p3    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/H1;->OooO0Oo(Landroid/view/View;I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p0, p2}, Lcom/ninja/engine/H1;->OooO0Oo(Landroid/view/View;I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {p1, p0, p3}, Lcom/ninja/engine/H1;->OooOo00(IIF)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static OooOo0o(Landroid/content/Context;Landroid/util/TypedValue;)I
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/util/TypedValue;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget v0, p1, Landroid/util/TypedValue;->resourceId:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0, v0}, Lcom/ninja/engine/oO0O0oO;->OooO0oO(Landroid/content/Context;I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    iget p0, p1, Landroid/util/TypedValue;->data:I

    .line 11
    .line 12
    return p0
.end method
