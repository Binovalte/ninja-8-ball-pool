.class public Lcom/ninja/engine/o0O0oo00;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/vy$OooO0O0;


# annotations
.annotation build Lcom/ninja/engine/sc;
    markerClass = {
        Lcom/ninja/engine/oOoOo0;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0O0oo00$OooO0O0;
    }
.end annotation


# static fields
.field public static final Oooo:I = 0x1

.field public static final Oooo0:I = 0x800055
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final Oooo000:Ljava/lang/String; = "Badge"

.field public static final Oooo00O:I = 0x800035

.field public static final Oooo00o:I = 0x800033

.field public static final Oooo0O0:I = 0x800053
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final Oooo0OO:I
    .annotation build Lcom/ninja/engine/ww;
    .end annotation
.end field

.field public static final Oooo0o:Ljava/lang/String; = "+"

.field public static final Oooo0o0:I
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation
.end field

.field public static final Oooo0oO:Ljava/lang/String; = "\u2026"

.field public static final Oooo0oo:I = 0x0

.field public static final OoooO0:I = -0x2

.field public static final OoooO00:I = -0x1

.field public static final OoooO0O:F = 0.3f


# instance fields
.field public final OooOOoo:Ljava/lang/ref/WeakReference;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field public OooOo:F

.field public final OooOo0:Lcom/ninja/engine/vy;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooOo00:Lcom/ninja/engine/j5;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooOo0O:Landroid/graphics/Rect;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooOo0o:Lcom/ninja/engine/oo0oOOo;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooOoO:I

.field public OooOoO0:F

.field public OooOoOO:F

.field public OooOoo:F

.field public OooOoo0:F

.field public OooOooO:Ljava/lang/ref/WeakReference;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public OooOooo:Ljava/lang/ref/WeakReference;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/widget/FrameLayout;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooOOO;->oOo0o0oO:I

    .line 2
    .line 3
    sput v0, Lcom/ninja/engine/o0O0oo00;->Oooo0OO:I

    .line 4
    .line 5
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o000000O:I

    .line 6
    .line 7
    sput v0, Lcom/ninja/engine/o0O0oo00;->Oooo0o0:I

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;IIILcom/ninja/engine/oo0oOOo$OooO00o;)V
    .locals 8
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/EK;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param
    .param p5    # Lcom/ninja/engine/oo0oOOo$OooO00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOOoo:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/ninja/engine/Ry;->OooO0OO(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Landroid/graphics/Rect;

    .line 15
    .line 16
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0O:Landroid/graphics/Rect;

    .line 20
    .line 21
    new-instance v0, Lcom/ninja/engine/vy;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/ninja/engine/vy;-><init>(Lcom/ninja/engine/vy$OooO0O0;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0:Lcom/ninja/engine/vy;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/ninja/engine/vy;->OooO0oO()Landroid/text/TextPaint;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Lcom/ninja/engine/oo0oOOo;

    .line 38
    .line 39
    move-object v2, v0

    .line 40
    move-object v3, p1

    .line 41
    move v4, p2

    .line 42
    move v5, p3

    .line 43
    move v6, p4

    .line 44
    move-object v7, p5

    .line 45
    invoke-direct/range {v2 .. v7}, Lcom/ninja/engine/oo0oOOo;-><init>(Landroid/content/Context;IIILcom/ninja/engine/oo0oOOo$OooO00o;)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 49
    .line 50
    new-instance p2, Lcom/ninja/engine/j5;

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO0()Z

    .line 53
    .line 54
    .line 55
    move-result p3

    .line 56
    if-eqz p3, :cond_0

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOOOO()I

    .line 59
    .line 60
    .line 61
    move-result p3

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOO0O()I

    .line 64
    .line 65
    .line 66
    move-result p3

    .line 67
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO0()Z

    .line 68
    .line 69
    .line 70
    move-result p4

    .line 71
    if-eqz p4, :cond_1

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOOO()I

    .line 74
    .line 75
    .line 76
    move-result p4

    .line 77
    goto :goto_1

    .line 78
    :cond_1
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOO0()I

    .line 79
    .line 80
    .line 81
    move-result p4

    .line 82
    :goto_1
    invoke-static {p1, p3, p4}, Lcom/ninja/engine/Iq;->OooO0O0(Landroid/content/Context;II)Lcom/ninja/engine/Iq$OooO0O0;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p1}, Lcom/ninja/engine/Iq$OooO0O0;->OooOOO0()Lcom/ninja/engine/Iq;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-direct {p2, p1}, Lcom/ninja/engine/j5;-><init>(Lcom/ninja/engine/Iq;)V

    .line 91
    .line 92
    .line 93
    iput-object p2, p0, Lcom/ninja/engine/o0O0oo00;->OooOo00:Lcom/ninja/engine/j5;

    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->Oooooo0()V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public static OooO0o(Landroid/content/Context;)Lcom/ninja/engine/o0O0oo00;
    .locals 7
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v6, Lcom/ninja/engine/o0O0oo00;

    .line 2
    .line 3
    sget v3, Lcom/ninja/engine/o0O0oo00;->Oooo0o0:I

    .line 4
    .line 5
    sget v4, Lcom/ninja/engine/o0O0oo00;->Oooo0OO:I

    .line 6
    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    move-object v0, v6

    .line 10
    move-object v1, p0

    .line 11
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/o0O0oo00;-><init>(Landroid/content/Context;IIILcom/ninja/engine/oo0oOOo$OooO00o;)V

    .line 12
    .line 13
    .line 14
    return-object v6
.end method

.method public static OooO0oO(Landroid/content/Context;I)Lcom/ninja/engine/o0O0oo00;
    .locals 7
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/EK;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v6, Lcom/ninja/engine/o0O0oo00;

    .line 2
    .line 3
    sget v3, Lcom/ninja/engine/o0O0oo00;->Oooo0o0:I

    .line 4
    .line 5
    sget v4, Lcom/ninja/engine/o0O0oo00;->Oooo0OO:I

    .line 6
    .line 7
    const/4 v5, 0x0

    .line 8
    move-object v0, v6

    .line 9
    move-object v1, p0

    .line 10
    move v2, p1

    .line 11
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/o0O0oo00;-><init>(Landroid/content/Context;IIILcom/ninja/engine/oo0oOOo$OooO00o;)V

    .line 12
    .line 13
    .line 14
    return-object v6
.end method

.method public static OooO0oo(Landroid/content/Context;Lcom/ninja/engine/oo0oOOo$OooO00o;)Lcom/ninja/engine/o0O0oo00;
    .locals 7
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0oOOo$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v6, Lcom/ninja/engine/o0O0oo00;

    .line 2
    .line 3
    sget v3, Lcom/ninja/engine/o0O0oo00;->Oooo0o0:I

    .line 4
    .line 5
    sget v4, Lcom/ninja/engine/o0O0oo00;->Oooo0OO:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    move-object v0, v6

    .line 9
    move-object v1, p0

    .line 10
    move-object v5, p1

    .line 11
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/o0O0oo00;-><init>(Landroid/content/Context;IIILcom/ninja/engine/oo0oOOo$OooO00o;)V

    .line 12
    .line 13
    .line 14
    return-object v6
.end method

.method public static o0000Ooo(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroid/view/ViewGroup;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final OooO(Landroid/graphics/Canvas;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOOO0()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    new-instance v1, Landroid/graphics/Rect;

    .line 8
    .line 9
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-object v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0:Lcom/ninja/engine/vy;

    .line 13
    .line 14
    invoke-virtual {v2}, Lcom/ninja/engine/vy;->OooO0oO()Landroid/text/TextPaint;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    invoke-virtual {v2, v0, v3, v4, v1}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 24
    .line 25
    .line 26
    iget v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOoO0:F

    .line 27
    .line 28
    invoke-virtual {v1}, Landroid/graphics/Rect;->exactCenterY()F

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    sub-float/2addr v2, v3

    .line 33
    iget v3, p0, Lcom/ninja/engine/o0O0oo00;->OooOo:F

    .line 34
    .line 35
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 36
    .line 37
    if-gtz v1, :cond_0

    .line 38
    .line 39
    float-to-int v1, v2

    .line 40
    :goto_0
    int-to-float v1, v1

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    goto :goto_0

    .line 47
    :goto_1
    iget-object v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0:Lcom/ninja/engine/vy;

    .line 48
    .line 49
    invoke-virtual {v2}, Lcom/ninja/engine/vy;->OooO0oO()Landroid/text/TextPaint;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {p1, v0, v3, v1, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    return-void
.end method

.method public OooO00o()V
    .locals 0
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final OooO0O0(Landroid/view/View;)V
    .locals 6
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOOoo()Landroid/widget/FrameLayout;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    instance-of v0, v0, Landroid/view/View;

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getY()F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Landroid/view/View;

    .line 30
    .line 31
    move v5, v0

    .line 32
    move-object v0, p1

    .line 33
    move p1, v5

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooOO0()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_3

    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    instance-of p1, p1, Landroid/view/View;

    .line 46
    .line 47
    if-nez p1, :cond_2

    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getY()F

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    invoke-virtual {v0}, Landroid/view/View;->getX()F

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroid/view/View;

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    const/4 p1, 0x0

    .line 66
    const/4 v2, 0x0

    .line 67
    :goto_0
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/o0O0oo00;->Oooo0OO(Landroid/view/View;F)F

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    invoke-virtual {p0, v0, v2}, Lcom/ninja/engine/o0O0oo00;->OooOoO(Landroid/view/View;F)F

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/o0O0oo00;->OooOOo0(Landroid/view/View;F)F

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    invoke-virtual {p0, v0, v2}, Lcom/ninja/engine/o0O0oo00;->Oooo000(Landroid/view/View;F)F

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    cmpg-float v2, v3, v1

    .line 84
    .line 85
    if-gez v2, :cond_4

    .line 86
    .line 87
    iget v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOoO0:F

    .line 88
    .line 89
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    add-float/2addr v2, v3

    .line 94
    iput v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOoO0:F

    .line 95
    .line 96
    :cond_4
    cmpg-float v2, v4, v1

    .line 97
    .line 98
    if-gez v2, :cond_5

    .line 99
    .line 100
    iget v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOo:F

    .line 101
    .line 102
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    add-float/2addr v2, v3

    .line 107
    iput v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOo:F

    .line 108
    .line 109
    :cond_5
    cmpl-float v2, p1, v1

    .line 110
    .line 111
    if-lez v2, :cond_6

    .line 112
    .line 113
    iget v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOoO0:F

    .line 114
    .line 115
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    sub-float/2addr v2, p1

    .line 120
    iput v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOoO0:F

    .line 121
    .line 122
    :cond_6
    cmpl-float p1, v0, v1

    .line 123
    .line 124
    if-lez p1, :cond_7

    .line 125
    .line 126
    iget p1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo:F

    .line 127
    .line 128
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    sub-float/2addr p1, v0

    .line 133
    iput p1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo:F

    .line 134
    .line 135
    :cond_7
    return-void
.end method

.method public final OooO0OO(Landroid/graphics/Rect;Landroid/view/View;)V
    .locals 5
    .param p1    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 8
    .line 9
    iget v0, v0, Lcom/ninja/engine/oo0oOOo;->OooO0Oo:F

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 13
    .line 14
    iget v0, v0, Lcom/ninja/engine/oo0oOOo;->OooO0OO:F

    .line 15
    .line 16
    :goto_0
    iput v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOoOO:F

    .line 17
    .line 18
    const/high16 v1, -0x40800000    # -1.0f

    .line 19
    .line 20
    const/high16 v2, 0x40000000    # 2.0f

    .line 21
    .line 22
    cmpl-float v1, v0, v1

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    iput v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo0:F

    .line 27
    .line 28
    :goto_1
    iput v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo:F

    .line 29
    .line 30
    goto :goto_6

    .line 31
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO0()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 38
    .line 39
    iget v0, v0, Lcom/ninja/engine/oo0oOOo;->OooO0oO:F

    .line 40
    .line 41
    :goto_2
    div-float/2addr v0, v2

    .line 42
    goto :goto_3

    .line 43
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 44
    .line 45
    iget v0, v0, Lcom/ninja/engine/oo0oOOo;->OooO0o0:F

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :goto_3
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    int-to-float v0, v0

    .line 53
    iput v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo0:F

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO0()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 62
    .line 63
    iget v0, v0, Lcom/ninja/engine/oo0oOOo;->OooO0oo:F

    .line 64
    .line 65
    :goto_4
    div-float/2addr v0, v2

    .line 66
    goto :goto_5

    .line 67
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 68
    .line 69
    iget v0, v0, Lcom/ninja/engine/oo0oOOo;->OooO0o:F

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :goto_5
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    int-to-float v0, v0

    .line 77
    goto :goto_1

    .line 78
    :goto_6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO0()Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_4

    .line 83
    .line 84
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOOO0()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    iget v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo0:F

    .line 89
    .line 90
    iget-object v3, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0:Lcom/ninja/engine/vy;

    .line 91
    .line 92
    invoke-virtual {v3, v0}, Lcom/ninja/engine/vy;->OooO0oo(Ljava/lang/String;)F

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    div-float/2addr v3, v2

    .line 97
    iget-object v4, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 98
    .line 99
    invoke-virtual {v4}, Lcom/ninja/engine/oo0oOOo;->OooO()I

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    int-to-float v4, v4

    .line 104
    add-float/2addr v3, v4

    .line 105
    invoke-static {v1, v3}, Ljava/lang/Math;->max(FF)F

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    iput v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo0:F

    .line 110
    .line 111
    iget v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo:F

    .line 112
    .line 113
    iget-object v3, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0:Lcom/ninja/engine/vy;

    .line 114
    .line 115
    invoke-virtual {v3, v0}, Lcom/ninja/engine/vy;->OooO0o(Ljava/lang/String;)F

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    div-float/2addr v0, v2

    .line 120
    iget-object v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 121
    .line 122
    invoke-virtual {v2}, Lcom/ninja/engine/oo0oOOo;->OooOOO0()I

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    int-to-float v2, v2

    .line 127
    add-float/2addr v0, v2

    .line 128
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    iput v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo:F

    .line 133
    .line 134
    iget v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo0:F

    .line 135
    .line 136
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    iput v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo0:F

    .line 141
    .line 142
    :cond_4
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->Oooo0o()I

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 147
    .line 148
    invoke-virtual {v1}, Lcom/ninja/engine/oo0oOOo;->OooO0oo()I

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    const v2, 0x800053

    .line 153
    .line 154
    .line 155
    if-eq v1, v2, :cond_5

    .line 156
    .line 157
    const v3, 0x800055

    .line 158
    .line 159
    .line 160
    if-eq v1, v3, :cond_5

    .line 161
    .line 162
    iget v1, p1, Landroid/graphics/Rect;->top:I

    .line 163
    .line 164
    add-int/2addr v1, v0

    .line 165
    :goto_7
    int-to-float v0, v1

    .line 166
    iput v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOoO0:F

    .line 167
    .line 168
    goto :goto_8

    .line 169
    :cond_5
    iget v1, p1, Landroid/graphics/Rect;->bottom:I

    .line 170
    .line 171
    sub-int/2addr v1, v0

    .line 172
    goto :goto_7

    .line 173
    :goto_8
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->Oooo0o0()I

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 178
    .line 179
    invoke-virtual {v1}, Lcom/ninja/engine/oo0oOOo;->OooO0oo()I

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    const v3, 0x800033

    .line 184
    .line 185
    .line 186
    if-eq v1, v3, :cond_8

    .line 187
    .line 188
    if-eq v1, v2, :cond_8

    .line 189
    .line 190
    invoke-static {p2}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    if-nez v1, :cond_7

    .line 195
    .line 196
    :cond_6
    iget p1, p1, Landroid/graphics/Rect;->right:I

    .line 197
    .line 198
    int-to-float p1, p1

    .line 199
    iget v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo0:F

    .line 200
    .line 201
    add-float/2addr p1, v1

    .line 202
    int-to-float v0, v0

    .line 203
    sub-float/2addr p1, v0

    .line 204
    goto :goto_a

    .line 205
    :cond_7
    :goto_9
    iget p1, p1, Landroid/graphics/Rect;->left:I

    .line 206
    .line 207
    int-to-float p1, p1

    .line 208
    iget v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo0:F

    .line 209
    .line 210
    sub-float/2addr p1, v1

    .line 211
    int-to-float v0, v0

    .line 212
    add-float/2addr p1, v0

    .line 213
    :goto_a
    iput p1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo:F

    .line 214
    .line 215
    goto :goto_b

    .line 216
    :cond_8
    invoke-static {p2}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    .line 217
    .line 218
    .line 219
    move-result v1

    .line 220
    if-nez v1, :cond_6

    .line 221
    .line 222
    goto :goto_9

    .line 223
    :goto_b
    iget-object p1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 224
    .line 225
    invoke-virtual {p1}, Lcom/ninja/engine/oo0oOOo;->Oooo00o()Z

    .line 226
    .line 227
    .line 228
    move-result p1

    .line 229
    if-eqz p1, :cond_9

    .line 230
    .line 231
    invoke-virtual {p0, p2}, Lcom/ninja/engine/o0O0oo00;->OooO0O0(Landroid/view/View;)V

    .line 232
    .line 233
    .line 234
    :cond_9
    return-void
.end method

.method public OooO0Oo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->Oooo000()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooO00o()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooooO0()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public OooO0o0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->Oooo00O()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooO0O0()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooooOO()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public OooOO0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooO0Oo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOO0O()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooO0o0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOO0o()I
    .locals 1
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo00:Lcom/ninja/engine/j5;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/j5;->OooOoO()Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooOOO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooO0oo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final OooOOO0()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->Oooo0()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO0O()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOooO()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    return-object v0
.end method

.method public OooOOOO()Ljava/util/Locale;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOoO()Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOOOo()I
    .locals 1
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0:Lcom/ninja/engine/vy;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/vy;->OooO0oO()Landroid/text/TextPaint;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooOOo()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->Oooo0O0()Ljava/lang/CharSequence;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO0O()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOooo()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0

    .line 31
    :cond_2
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOo00()Ljava/lang/CharSequence;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method

.method public final OooOOo0(Landroid/view/View;F)F
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Landroid/view/View;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/view/View;

    .line 14
    .line 15
    iget v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOoO0:F

    .line 16
    .line 17
    iget v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo:F

    .line 18
    .line 19
    add-float/2addr v1, v2

    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    int-to-float v0, v0

    .line 25
    invoke-virtual {p1}, Landroid/view/View;->getY()F

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    sub-float/2addr v0, p1

    .line 30
    sub-float/2addr v1, v0

    .line 31
    add-float/2addr v1, p2

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v1, 0x0

    .line 34
    :goto_0
    return v1
.end method

.method public OooOOoo()Landroid/widget/FrameLayout;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOooo:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/widget/FrameLayout;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return-object v0
.end method

.method public OooOo()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOo0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOo0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final OooOo00()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOOo()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOo0O()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOo00()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOo0o()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOo0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final OooOoO(Landroid/view/View;F)F
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo:F

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo0:F

    .line 4
    .line 5
    sub-float/2addr v0, v1

    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    add-float/2addr v0, p1

    .line 11
    add-float/2addr v0, p2

    .line 12
    return v0
.end method

.method public OooOoO0()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOo0O()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOoOO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOo0o()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOoo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->Oooo000()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOoO0()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    return v0
.end method

.method public OooOoo0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final OooOooO()Ljava/lang/String;
    .locals 5
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOoO:I

    .line 2
    .line 3
    const/4 v1, -0x2

    .line 4
    if-eq v0, v1, :cond_2

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOoo()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iget v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOoO:I

    .line 11
    .line 12
    if-gt v0, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOOoo:Ljava/lang/ref/WeakReference;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroid/content/Context;

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    const-string v0, ""

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/ninja/engine/oo0oOOo;->OooOoO()Ljava/util/Locale;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    sget v2, Lcom/ninja/engine/ak$OooOOO0;->o0000Oo0:I

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOoO:I

    .line 41
    .line 42
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    const/4 v3, 0x2

    .line 47
    new-array v3, v3, [Ljava/lang/Object;

    .line 48
    .line 49
    const/4 v4, 0x0

    .line 50
    aput-object v2, v3, v4

    .line 51
    .line 52
    const-string v2, "+"

    .line 53
    .line 54
    const/4 v4, 0x1

    .line 55
    aput-object v2, v3, v4

    .line 56
    .line 57
    invoke-static {v1, v0, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    return-object v0

    .line 62
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOoO()Ljava/util/Locale;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {v0}, Ljava/text/NumberFormat;->getInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOoo()I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    int-to-long v1, v1

    .line 77
    invoke-virtual {v0, v1, v2}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    return-object v0
.end method

.method public final OooOooo()Ljava/lang/String;
    .locals 6
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 4
    .line 5
    invoke-virtual {v2}, Lcom/ninja/engine/oo0oOOo;->OooOOoo()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_3

    .line 11
    .line 12
    iget-object v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOOoo:Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Landroid/content/Context;

    .line 19
    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    return-object v3

    .line 23
    :cond_0
    iget v3, p0, Lcom/ninja/engine/o0O0oo00;->OooOoO:I

    .line 24
    .line 25
    const/4 v4, -0x2

    .line 26
    if-eq v3, v4, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOoo()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    iget v4, p0, Lcom/ninja/engine/o0O0oo00;->OooOoO:I

    .line 33
    .line 34
    if-gt v3, v4, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget-object v3, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 38
    .line 39
    invoke-virtual {v3}, Lcom/ninja/engine/oo0oOOo;->OooOOOo()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    iget v4, p0, Lcom/ninja/engine/o0O0oo00;->OooOoO:I

    .line 44
    .line 45
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    new-array v1, v1, [Ljava/lang/Object;

    .line 50
    .line 51
    aput-object v4, v1, v0

    .line 52
    .line 53
    invoke-virtual {v2, v3, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    return-object v0

    .line 58
    :cond_2
    :goto_0
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    iget-object v3, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 63
    .line 64
    invoke-virtual {v3}, Lcom/ninja/engine/oo0oOOo;->OooOOoo()I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOoo()I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOoo()I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    new-array v1, v1, [Ljava/lang/Object;

    .line 81
    .line 82
    aput-object v5, v1, v0

    .line 83
    .line 84
    invoke-virtual {v2, v3, v4, v1}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    return-object v0

    .line 89
    :cond_3
    return-object v3
.end method

.method public Oooo()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOooo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final Oooo0()Ljava/lang/String;
    .locals 5
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->Oooo00o()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOoOO()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v4, -0x2

    .line 12
    if-ne v3, v4, :cond_0

    .line 13
    .line 14
    return-object v2

    .line 15
    :cond_0
    if-eqz v2, :cond_2

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-le v4, v3, :cond_2

    .line 22
    .line 23
    iget-object v4, p0, Lcom/ninja/engine/o0O0oo00;->OooOOoo:Ljava/lang/ref/WeakReference;

    .line 24
    .line 25
    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Landroid/content/Context;

    .line 30
    .line 31
    if-nez v4, :cond_1

    .line 32
    .line 33
    const-string v0, ""

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_1
    sub-int/2addr v3, v1

    .line 37
    invoke-virtual {v2, v0, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    sget v3, Lcom/ninja/engine/ak$OooOOO0;->Ooooo00:I

    .line 42
    .line 43
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    const/4 v4, 0x2

    .line 48
    new-array v4, v4, [Ljava/lang/Object;

    .line 49
    .line 50
    aput-object v2, v4, v0

    .line 51
    .line 52
    const-string v0, "\u2026"

    .line 53
    .line 54
    aput-object v0, v4, v1

    .line 55
    .line 56
    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    return-object v0

    .line 61
    :cond_2
    return-object v2
.end method

.method public final Oooo000(Landroid/view/View;F)F
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Landroid/view/View;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/view/View;

    .line 14
    .line 15
    iget v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo:F

    .line 16
    .line 17
    iget v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo0:F

    .line 18
    .line 19
    add-float/2addr v1, v2

    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    int-to-float v0, v0

    .line 25
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    sub-float/2addr v0, p1

    .line 30
    sub-float/2addr v1, v0

    .line 31
    add-float/2addr v1, p2

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v1, 0x0

    .line 34
    :goto_0
    return v1
.end method

.method public Oooo00O()Lcom/ninja/engine/oo0oOOo$OooO00o;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOoOO()Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public Oooo00o()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOoo0()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final Oooo0O0()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOOo0()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->Oooo00o()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public final Oooo0OO(Landroid/view/View;F)F
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOoO0:F

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo:F

    .line 4
    .line 5
    sub-float/2addr v0, v1

    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getY()F

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    add-float/2addr v0, p1

    .line 11
    add-float/2addr v0, p2

    .line 12
    return v0
.end method

.method public final Oooo0o()I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOooo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO0()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOooO()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOOoo:Ljava/lang/ref/WeakReference;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Landroid/content/Context;

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-static {v1}, Lcom/ninja/engine/i5;->OooO0o(Landroid/content/Context;)F

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/high16 v2, 0x3f800000    # 1.0f

    .line 34
    .line 35
    sub-float/2addr v1, v2

    .line 36
    const/4 v3, 0x0

    .line 37
    const v4, 0x3e99999a    # 0.3f

    .line 38
    .line 39
    .line 40
    invoke-static {v3, v2, v4, v2, v1}, Lcom/ninja/engine/o00O0oOo;->OooO0O0(FFFFF)F

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    iget-object v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/ninja/engine/oo0oOOo;->OooOo0O()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    sub-int v2, v0, v2

    .line 51
    .line 52
    invoke-static {v0, v2, v1}, Lcom/ninja/engine/o00O0oOo;->OooO0OO(IIF)I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 57
    .line 58
    iget v1, v1, Lcom/ninja/engine/oo0oOOo;->OooOO0O:I

    .line 59
    .line 60
    if-nez v1, :cond_1

    .line 61
    .line 62
    iget v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo:F

    .line 63
    .line 64
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    sub-int/2addr v0, v1

    .line 69
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 70
    .line 71
    invoke-virtual {v1}, Lcom/ninja/engine/oo0oOOo;->OooO0o0()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    add-int/2addr v0, v1

    .line 76
    return v0
.end method

.method public final Oooo0o0()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOo00()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOo0()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 21
    .line 22
    iget v1, v1, Lcom/ninja/engine/oo0oOOo;->OooOO0O:I

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    if-ne v1, v2, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO0()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 34
    .line 35
    iget v1, v1, Lcom/ninja/engine/oo0oOOo;->OooOO0:I

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 39
    .line 40
    iget v1, v1, Lcom/ninja/engine/oo0oOOo;->OooO:I

    .line 41
    .line 42
    :goto_1
    add-int/2addr v0, v1

    .line 43
    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 44
    .line 45
    invoke-virtual {v1}, Lcom/ninja/engine/oo0oOOo;->OooO0Oo()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    add-int/2addr v0, v1

    .line 50
    return v0
.end method

.method public Oooo0oO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOooo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Oooo0oo()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOooO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OoooO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->Oooo00O()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final OoooO0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO0O()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    :goto_1
    return v0
.end method

.method public OoooO00()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOOO0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OoooO0O()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->Oooo00O()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->Oooo000()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public final OoooOO0()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOOoo()Landroid/widget/FrameLayout;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    sget v1, Lcom/ninja/engine/ak$OooO0oo;->o00O0oo0:I

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    return v0
.end method

.method public final OoooOOO()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooO0oO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo00:Lcom/ninja/engine/j5;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/ninja/engine/j5;->OooOoO()Landroid/content/res/ColorStateList;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eq v1, v0, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo00:Lcom/ninja/engine/j5;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lcom/ninja/engine/j5;->o00o0O(Landroid/content/res/ColorStateList;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final OoooOOo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0:Lcom/ninja/engine/vy;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/ninja/engine/vy;->OooOOO0(Z)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooOoO()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o0000O00()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final OoooOo0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOooO:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOooO:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroid/view/View;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOooo:Ljava/lang/ref/WeakReference;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Landroid/widget/FrameLayout;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v1, 0x0

    .line 31
    :goto_0
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o0O0oo00;->o0000(Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public final OoooOoO()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOOoo:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo00:Lcom/ninja/engine/j5;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO0()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    iget-object v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/ninja/engine/oo0oOOo;->OooOOOO()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/ninja/engine/oo0oOOo;->OooOO0O()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO0()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    iget-object v3, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 40
    .line 41
    invoke-virtual {v3}, Lcom/ninja/engine/oo0oOOo;->OooOOO()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    iget-object v3, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 47
    .line 48
    invoke-virtual {v3}, Lcom/ninja/engine/oo0oOOo;->OooOO0()I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    :goto_1
    invoke-static {v0, v2, v3}, Lcom/ninja/engine/Iq;->OooO0O0(Landroid/content/Context;II)Lcom/ninja/engine/Iq$OooO0O0;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Lcom/ninja/engine/Iq$OooO0O0;->OooOOO0()Lcom/ninja/engine/Iq;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v1, v0}, Lcom/ninja/engine/j5;->setShapeAppearanceModel(Lcom/ninja/engine/Iq;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final OoooOoo()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOOoo:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v1, Lcom/ninja/engine/py;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 15
    .line 16
    invoke-virtual {v2}, Lcom/ninja/engine/oo0oOOo;->OooOoo()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-direct {v1, v0, v2}, Lcom/ninja/engine/py;-><init>(Landroid/content/Context;I)V

    .line 21
    .line 22
    .line 23
    iget-object v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0:Lcom/ninja/engine/vy;

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/ninja/engine/vy;->OooO0o0()Lcom/ninja/engine/py;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-ne v2, v1, :cond_1

    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    iget-object v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0:Lcom/ninja/engine/vy;

    .line 33
    .line 34
    invoke-virtual {v2, v1, v0}, Lcom/ninja/engine/vy;->OooOO0o(Lcom/ninja/engine/py;Landroid/content/Context;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->Ooooo00()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o0000O00()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final Ooooo00()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0:Lcom/ninja/engine/vy;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/vy;->OooO0oO()Landroid/text/TextPaint;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/ninja/engine/oo0oOOo;->OooOO0o()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final Ooooo0o()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o0000oo()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0:Lcom/ninja/engine/vy;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Lcom/ninja/engine/vy;->OooOOO0(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o0000O00()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final OooooO0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooOOo()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final OooooOO()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooOOo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final OooooOo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->Oooo0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v0, v1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 9
    .line 10
    .line 11
    sget-boolean v1, Lcom/ninja/engine/o0O0oOoO;->OooO00o:Z

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOOoo()Landroid/widget/FrameLayout;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOOoo()Landroid/widget/FrameLayout;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroid/view/ViewGroup;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public Oooooo(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->Oooo0OO(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o0000O00()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final Oooooo0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooOoO()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooOoo()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->Ooooo0o()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooOOo()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o000oOoO()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooOOO()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->Ooooo00()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooOo0()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o0000O00()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooooOo()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public OoooooO(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->Oooo0o0(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o0000O00()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public Ooooooo(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->Oooo00o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-ne v0, p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->Oooo0oO(Z)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/ninja/engine/o0O0oo00;->OooOooO:Ljava/lang/ref/WeakReference;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    iget-object p1, p0, Lcom/ninja/engine/o0O0oo00;->OooOooO:Ljava/lang/ref/WeakReference;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Landroid/view/View;

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O0oo00;->OooO0O0(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 1
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/graphics/Rect;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->getAlpha()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo00:Lcom/ninja/engine/j5;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/ninja/engine/j5;->draw(Landroid/graphics/Canvas;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooO0()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O0oo00;->OooO(Landroid/graphics/Canvas;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    return-void
.end method

.method public getAlpha()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooO0o()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getIntrinsicHeight()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0O:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getIntrinsicWidth()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0O:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getOpacity()I
    .locals 1

    .line 1
    const/4 v0, -0x3

    .line 2
    return v0
.end method

.method public isStateful()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public o0000(Landroid/view/View;Landroid/widget/FrameLayout;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/widget/FrameLayout;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOooO:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    sget-boolean v0, Lcom/ninja/engine/o0O0oOoO;->OooO00o:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O0oo00;->o00000o0(Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 19
    .line 20
    invoke-direct {v1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOooo:Ljava/lang/ref/WeakReference;

    .line 24
    .line 25
    :goto_0
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-static {p1}, Lcom/ninja/engine/o0O0oo00;->o0000Ooo(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o0000O00()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public o00000(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O0oo00;->o00000O(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O0oo00;->o00000O0(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public o000000(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOoO0()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eq v0, p1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->Oooooo0(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooooO0()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public o000000O(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOoo0()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->OoooooO(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooooOO()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public o000000o(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->Ooooooo(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooOoo()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public o00000O(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->ooOO(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o0000O00()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public o00000O0(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->o0OoOo0(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o0000O00()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public o00000OO(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOOO0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->OoooOO0(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o0000O00()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public o00000Oo(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->o00O0O(Z)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooooOo()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final o00000o0(Landroid/view/View;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/view/ViewGroup;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    sget v2, Lcom/ninja/engine/ak$OooO0oo;->o00O0oo0:I

    .line 14
    .line 15
    if-eq v1, v2, :cond_1

    .line 16
    .line 17
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOooo:Ljava/lang/ref/WeakReference;

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-ne v1, v0, :cond_2

    .line 26
    .line 27
    :cond_1
    return-void

    .line 28
    :cond_2
    invoke-static {p1}, Lcom/ninja/engine/o0O0oo00;->o0000Ooo(Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    new-instance v1, Landroid/widget/FrameLayout;

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-direct {v1, v2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 38
    .line 39
    .line 40
    sget v2, Lcom/ninja/engine/ak$OooO0oo;->o00O0oo0:I

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Landroid/view/View;->setId(I)V

    .line 43
    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v1, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    invoke-virtual {v1, v2}, Landroid/view/View;->setMinimumWidth(I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    invoke-virtual {v1, v2}, Landroid/view/View;->setMinimumHeight(I)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->removeViewAt(I)V

    .line 78
    .line 79
    .line 80
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 81
    .line 82
    const/4 v4, -0x1

    .line 83
    invoke-direct {v3, v4, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 93
    .line 94
    .line 95
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 96
    .line 97
    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    iput-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOooo:Ljava/lang/ref/WeakReference;

    .line 101
    .line 102
    new-instance v0, Lcom/ninja/engine/o0O0oo00$OooO00o;

    .line 103
    .line 104
    invoke-direct {v0, p0, p1, v1}, Lcom/ninja/engine/o0O0oo00$OooO00o;-><init>(Lcom/ninja/engine/o0O0oo00;Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public o00000oO(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/o0O0oo00;->o0000(Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public o00000oo(Landroid/view/View;Landroid/view/ViewGroup;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    instance-of v0, p2, Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p2, Landroid/widget/FrameLayout;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0O0oo00;->o0000(Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 12
    .line 13
    const-string p2, "customBadgeParent must be a FrameLayout"

    .line 14
    .line 15
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method public final o0000O00()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOOoo:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOooO:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Landroid/view/View;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v1, v2

    .line 22
    :goto_0
    if-eqz v0, :cond_7

    .line 23
    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    new-instance v0, Landroid/graphics/Rect;

    .line 28
    .line 29
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 30
    .line 31
    .line 32
    iget-object v3, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0O:Landroid/graphics/Rect;

    .line 33
    .line 34
    invoke-virtual {v0, v3}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 35
    .line 36
    .line 37
    new-instance v3, Landroid/graphics/Rect;

    .line 38
    .line 39
    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v3}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    .line 43
    .line 44
    .line 45
    iget-object v4, p0, Lcom/ninja/engine/o0O0oo00;->OooOooo:Ljava/lang/ref/WeakReference;

    .line 46
    .line 47
    if-eqz v4, :cond_2

    .line 48
    .line 49
    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Landroid/view/ViewGroup;

    .line 54
    .line 55
    :cond_2
    if-nez v2, :cond_3

    .line 56
    .line 57
    sget-boolean v4, Lcom/ninja/engine/o0O0oOoO;->OooO00o:Z

    .line 58
    .line 59
    if-eqz v4, :cond_5

    .line 60
    .line 61
    :cond_3
    if-nez v2, :cond_4

    .line 62
    .line 63
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    check-cast v2, Landroid/view/ViewGroup;

    .line 68
    .line 69
    :cond_4
    invoke-virtual {v2, v1, v3}, Landroid/view/ViewGroup;->offsetDescendantRectToMyCoords(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 70
    .line 71
    .line 72
    :cond_5
    invoke-virtual {p0, v3, v1}, Lcom/ninja/engine/o0O0oo00;->OooO0OO(Landroid/graphics/Rect;Landroid/view/View;)V

    .line 73
    .line 74
    .line 75
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0O:Landroid/graphics/Rect;

    .line 76
    .line 77
    iget v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOo:F

    .line 78
    .line 79
    iget v3, p0, Lcom/ninja/engine/o0O0oo00;->OooOoO0:F

    .line 80
    .line 81
    iget v4, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo0:F

    .line 82
    .line 83
    iget v5, p0, Lcom/ninja/engine/o0O0oo00;->OooOoo:F

    .line 84
    .line 85
    invoke-static {v1, v2, v3, v4, v5}, Lcom/ninja/engine/o0O0oOoO;->OooOOOO(Landroid/graphics/Rect;FFFF)V

    .line 86
    .line 87
    .line 88
    iget v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOoOO:F

    .line 89
    .line 90
    const/high16 v2, -0x40800000    # -1.0f

    .line 91
    .line 92
    cmpl-float v2, v1, v2

    .line 93
    .line 94
    if-eqz v2, :cond_6

    .line 95
    .line 96
    iget-object v2, p0, Lcom/ninja/engine/o0O0oo00;->OooOo00:Lcom/ninja/engine/j5;

    .line 97
    .line 98
    invoke-virtual {v2, v1}, Lcom/ninja/engine/j5;->ooOO(F)V

    .line 99
    .line 100
    .line 101
    :cond_6
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0O:Landroid/graphics/Rect;

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-nez v0, :cond_7

    .line 108
    .line 109
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo00:Lcom/ninja/engine/j5;

    .line 110
    .line 111
    iget-object v1, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0O:Landroid/graphics/Rect;

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 114
    .line 115
    .line 116
    :cond_7
    :goto_1
    return-void
.end method

.method public final o0000oo()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOoOO()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x2

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOoOO()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    int-to-double v0, v0

    .line 13
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 14
    .line 15
    sub-double/2addr v0, v2

    .line 16
    const-wide/high16 v2, 0x4024000000000000L    # 10.0

    .line 17
    .line 18
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->pow(DD)D

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    double-to-int v0, v0

    .line 23
    add-int/lit8 v0, v0, -0x1

    .line 24
    .line 25
    :goto_0
    iput v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOoO:I

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOoo0()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    goto :goto_0

    .line 33
    :goto_1
    return-void
.end method

.method public o000OOo(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eq v0, p1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->OooooOo(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->Ooooo0o()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final o000oOoO()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0:Lcom/ninja/engine/vy;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/vy;->OooO0oO()Landroid/text/TextPaint;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->getAlpha()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public o00O0O(Ljava/util/Locale;)V
    .locals 1
    .param p1    # Ljava/util/Locale;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOoO()Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->Oooooo(Ljava/util/Locale;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public o00Oo0(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0:Lcom/ninja/engine/vy;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/vy;->OooO0oO()Landroid/text/TextPaint;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eq v0, p1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->OoooO(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->Ooooo00()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public o00Ooo(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->OoooOOO(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooOoO()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public o00o0O(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->o000oOoO(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooOoO()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public o00oO0O(Ljava/lang/CharSequence;)V
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->OoooOo0(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o00oO0o(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->OoooOOo(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o00ooo(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->OoooO0O(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooOoO()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public o0O0O00(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooOo0o()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eq v0, p1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->OooooOO(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->Ooooo0o()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public o0OO00O(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->OoooO00(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o0000O00()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public o0OOO0o(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->Ooooo00(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o0000O00()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public o0Oo0oo(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->Ooooo0o(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o0000O00()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public o0OoOo0(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->Oooo0oo(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooOOO()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public o0ooOO0(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->OoooOoO(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0ooOOo(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/lg;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->OoooOoo(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0ooOoO(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O0oo00;->o0Oo0oo(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O0oo00;->o0OOO0o(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onStateChange([I)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onStateChange([I)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public oo000o(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->OoooO0(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooOoO()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public oo0o0Oo(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->OooooO0(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o0000O00()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public ooOO(I)V
    .locals 1

    .line 1
    const v0, 0x800053

    .line 2
    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    const v0, 0x800055

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOo;->OooO0oo()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eq v0, p1, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->Oooo(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OoooOo0()V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public setAlpha(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oo00;->OooOo0o:Lcom/ninja/engine/oo0oOOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOo;->Oooo0o(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->o000oOoO()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    .line 1
    return-void
.end method
