.class public Landroidx/appcompat/view/menu/OooO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/OooO0oO;


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# static fields
.field public static final OooOOO0:I = 0x30


# instance fields
.field public OooO:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

.field public final OooO00o:Landroid/content/Context;

.field public final OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

.field public final OooO0OO:Z

.field public final OooO0Oo:I

.field public OooO0o:Landroid/view/View;

.field public final OooO0o0:I

.field public OooO0oO:I

.field public OooO0oo:Z

.field public OooOO0:Lcom/ninja/engine/g6;

.field public OooOO0O:Landroid/widget/PopupWindow$OnDismissListener;

.field public final OooOO0o:Landroid/widget/PopupWindow$OnDismissListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;)V
    .locals 7
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget v5, Lcom/ninja/engine/yj$OooO0O0;->o00O00:I

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Landroidx/appcompat/view/menu/OooO;-><init>(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/View;ZII)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/View;)V
    .locals 7
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    sget v5, Lcom/ninja/engine/yj$OooO0O0;->o00O00:I

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    invoke-direct/range {v0 .. v6}, Landroidx/appcompat/view/menu/OooO;-><init>(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/View;ZII)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/View;ZI)V
    .locals 7
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param

    .line 3
    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v4, p4

    move v5, p5

    invoke-direct/range {v0 .. v6}, Landroidx/appcompat/view/menu/OooO;-><init>(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/View;ZII)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/View;ZII)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .param p6    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x800003

    iput v0, p0, Landroidx/appcompat/view/menu/OooO;->OooO0oO:I

    new-instance v0, Landroidx/appcompat/view/menu/OooO$OooO00o;

    invoke-direct {v0, p0}, Landroidx/appcompat/view/menu/OooO$OooO00o;-><init>(Landroidx/appcompat/view/menu/OooO;)V

    iput-object v0, p0, Landroidx/appcompat/view/menu/OooO;->OooOO0o:Landroid/widget/PopupWindow$OnDismissListener;

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO;->OooO00o:Landroid/content/Context;

    iput-object p2, p0, Landroidx/appcompat/view/menu/OooO;->OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

    iput-object p3, p0, Landroidx/appcompat/view/menu/OooO;->OooO0o:Landroid/view/View;

    iput-boolean p4, p0, Landroidx/appcompat/view/menu/OooO;->OooO0OO:Z

    iput p5, p0, Landroidx/appcompat/view/menu/OooO;->OooO0Oo:I

    iput p6, p0, Landroidx/appcompat/view/menu/OooO;->OooO0o0:I

    return-void
.end method


# virtual methods
.method public OooO(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Landroidx/appcompat/view/menu/OooO;->OooO0oo:Z

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO;->OooOO0:Lcom/ninja/engine/g6;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/ninja/engine/g6;->OooOo0(Z)V

    :cond_0
    return-void
.end method

.method public OooO00o(Landroidx/appcompat/view/menu/OooOO0$OooO00o;)V
    .locals 1
    .param p1    # Landroidx/appcompat/view/menu/OooOO0$OooO00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO;->OooO:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO;->OooOO0:Lcom/ninja/engine/g6;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Landroidx/appcompat/view/menu/OooOO0;->OooO0oo(Landroidx/appcompat/view/menu/OooOO0$OooO00o;)V

    :cond_0
    return-void
.end method

.method public final OooO0O0()Lcom/ninja/engine/g6;
    .locals 15
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO;->OooO00o:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "window"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/view/WindowManager;

    .line 10
    .line 11
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Landroid/graphics/Point;

    .line 16
    .line 17
    invoke-direct {v1}, Landroid/graphics/Point;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/view/Display;->getRealSize(Landroid/graphics/Point;)V

    .line 21
    .line 22
    .line 23
    iget v0, v1, Landroid/graphics/Point;->x:I

    .line 24
    .line 25
    iget v1, v1, Landroid/graphics/Point;->y:I

    .line 26
    .line 27
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO;->OooO00o:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    sget v2, Lcom/ninja/engine/yj$OooO0o0;->OooOo0o:I

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-lt v0, v1, :cond_0

    .line 44
    .line 45
    new-instance v0, Landroidx/appcompat/view/menu/OooO0O0;

    .line 46
    .line 47
    iget-object v3, p0, Landroidx/appcompat/view/menu/OooO;->OooO00o:Landroid/content/Context;

    .line 48
    .line 49
    iget-object v4, p0, Landroidx/appcompat/view/menu/OooO;->OooO0o:Landroid/view/View;

    .line 50
    .line 51
    iget v5, p0, Landroidx/appcompat/view/menu/OooO;->OooO0Oo:I

    .line 52
    .line 53
    iget v6, p0, Landroidx/appcompat/view/menu/OooO;->OooO0o0:I

    .line 54
    .line 55
    iget-boolean v7, p0, Landroidx/appcompat/view/menu/OooO;->OooO0OO:Z

    .line 56
    .line 57
    move-object v2, v0

    .line 58
    invoke-direct/range {v2 .. v7}, Landroidx/appcompat/view/menu/OooO0O0;-><init>(Landroid/content/Context;Landroid/view/View;IIZ)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    new-instance v0, Landroidx/appcompat/view/menu/OooOO0o;

    .line 63
    .line 64
    iget-object v9, p0, Landroidx/appcompat/view/menu/OooO;->OooO00o:Landroid/content/Context;

    .line 65
    .line 66
    iget-object v10, p0, Landroidx/appcompat/view/menu/OooO;->OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

    .line 67
    .line 68
    iget-object v11, p0, Landroidx/appcompat/view/menu/OooO;->OooO0o:Landroid/view/View;

    .line 69
    .line 70
    iget v12, p0, Landroidx/appcompat/view/menu/OooO;->OooO0Oo:I

    .line 71
    .line 72
    iget v13, p0, Landroidx/appcompat/view/menu/OooO;->OooO0o0:I

    .line 73
    .line 74
    iget-boolean v14, p0, Landroidx/appcompat/view/menu/OooO;->OooO0OO:Z

    .line 75
    .line 76
    move-object v8, v0

    .line 77
    invoke-direct/range {v8 .. v14}, Landroidx/appcompat/view/menu/OooOO0o;-><init>(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/View;IIZ)V

    .line 78
    .line 79
    .line 80
    :goto_0
    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO;->OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Lcom/ninja/engine/g6;->OooOOOO(Landroidx/appcompat/view/menu/OooO0o0;)V

    .line 83
    .line 84
    .line 85
    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO;->OooOO0o:Landroid/widget/PopupWindow$OnDismissListener;

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Lcom/ninja/engine/g6;->OooOo(Landroid/widget/PopupWindow$OnDismissListener;)V

    .line 88
    .line 89
    .line 90
    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO;->OooO0o:Landroid/view/View;

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Lcom/ninja/engine/g6;->OooOOoo(Landroid/view/View;)V

    .line 93
    .line 94
    .line 95
    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO;->OooO:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    .line 96
    .line 97
    invoke-interface {v0, v1}, Landroidx/appcompat/view/menu/OooOO0;->OooO0oo(Landroidx/appcompat/view/menu/OooOO0$OooO00o;)V

    .line 98
    .line 99
    .line 100
    iget-boolean v1, p0, Landroidx/appcompat/view/menu/OooO;->OooO0oo:Z

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Lcom/ninja/engine/g6;->OooOo0(Z)V

    .line 103
    .line 104
    .line 105
    iget v1, p0, Landroidx/appcompat/view/menu/OooO;->OooO0oO:I

    .line 106
    .line 107
    invoke-virtual {v0, v1}, Lcom/ninja/engine/g6;->OooOo0O(I)V

    .line 108
    .line 109
    .line 110
    return-object v0
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/appcompat/view/menu/OooO;->OooO0oO:I

    return v0
.end method

.method public OooO0Oo()Landroid/widget/ListView;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO;->OooO0o0()Lcom/ninja/engine/g6;

    move-result-object v0

    invoke-interface {v0}, Lcom/ninja/engine/Us;->OooOO0O()Landroid/widget/ListView;

    move-result-object v0

    return-object v0
.end method

.method public OooO0o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO;->OooOO0:Lcom/ninja/engine/g6;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/ninja/engine/Us;->OooO0OO()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooO0o0()Lcom/ninja/engine/g6;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO;->OooOO0:Lcom/ninja/engine/g6;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO;->OooO0O0()Lcom/ninja/engine/g6;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Landroidx/appcompat/view/menu/OooO;->OooOO0:Lcom/ninja/engine/g6;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO;->OooOO0:Lcom/ninja/engine/g6;

    .line 12
    .line 13
    return-object v0
.end method

.method public OooO0oO()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/appcompat/view/menu/OooO;->OooOO0:Lcom/ninja/engine/g6;

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO;->OooOO0O:Landroid/widget/PopupWindow$OnDismissListener;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Landroid/widget/PopupWindow$OnDismissListener;->onDismiss()V

    :cond_0
    return-void
.end method

.method public OooO0oo(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO;->OooO0o:Landroid/view/View;

    return-void
.end method

.method public OooOO0(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/appcompat/view/menu/OooO;->OooO0oO:I

    return-void
.end method

.method public OooOO0O(Landroid/widget/PopupWindow$OnDismissListener;)V
    .locals 0
    .param p1    # Landroid/widget/PopupWindow$OnDismissListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO;->OooOO0O:Landroid/widget/PopupWindow$OnDismissListener;

    return-void
.end method

.method public OooOO0o()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO;->OooOOOO()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "MenuPopupHelper cannot be used without an anchor"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final OooOOO(IIZZ)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO;->OooO0o0()Lcom/ninja/engine/g6;

    move-result-object v0

    invoke-virtual {v0, p4}, Lcom/ninja/engine/g6;->OooOoO0(Z)V

    if-eqz p3, :cond_1

    iget p3, p0, Landroidx/appcompat/view/menu/OooO;->OooO0oO:I

    iget-object p4, p0, Landroidx/appcompat/view/menu/OooO;->OooO0o:Landroid/view/View;

    invoke-virtual {p4}, Landroid/view/View;->getLayoutDirection()I

    move-result p4

    invoke-static {p3, p4}, Lcom/ninja/engine/oo0oo0oo;->OooO0Oo(II)I

    move-result p3

    and-int/lit8 p3, p3, 0x7

    const/4 p4, 0x5

    if-ne p3, p4, :cond_0

    iget-object p3, p0, Landroidx/appcompat/view/menu/OooO;->OooO0o:Landroid/view/View;

    invoke-virtual {p3}, Landroid/view/View;->getWidth()I

    move-result p3

    sub-int/2addr p1, p3

    :cond_0
    invoke-virtual {v0, p1}, Lcom/ninja/engine/g6;->OooOo0o(I)V

    invoke-virtual {v0, p2}, Lcom/ninja/engine/g6;->OooOoO(I)V

    iget-object p3, p0, Landroidx/appcompat/view/menu/OooO;->OooO00o:Landroid/content/Context;

    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p3

    iget p3, p3, Landroid/util/DisplayMetrics;->density:F

    const/high16 p4, 0x42400000    # 48.0f

    mul-float p3, p3, p4

    const/high16 p4, 0x40000000    # 2.0f

    div-float/2addr p3, p4

    float-to-int p3, p3

    new-instance p4, Landroid/graphics/Rect;

    sub-int v1, p1, p3

    sub-int v2, p2, p3

    add-int/2addr p1, p3

    add-int/2addr p2, p3

    invoke-direct {p4, v1, v2, p1, p2}, Landroid/graphics/Rect;-><init>(IIII)V

    invoke-virtual {v0, p4}, Lcom/ninja/engine/g6;->OooOo00(Landroid/graphics/Rect;)V

    :cond_1
    invoke-interface {v0}, Lcom/ninja/engine/Us;->OooO00o()V

    return-void
.end method

.method public OooOOO0(II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/appcompat/view/menu/OooO;->OooOOOo(II)Z

    move-result p1

    if-eqz p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "MenuPopupHelper cannot be used without an anchor"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public OooOOOO()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO;->OooO0o()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO;->OooO0o:Landroid/view/View;

    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    invoke-virtual {p0, v2, v2, v2, v2}, Landroidx/appcompat/view/menu/OooO;->OooOOO(IIZZ)V

    return v1
.end method

.method public OooOOOo(II)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO;->OooO0o()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO;->OooO0o:Landroid/view/View;

    if-nez v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    invoke-virtual {p0, p1, p2, v1, v1}, Landroidx/appcompat/view/menu/OooO;->OooOOO(IIZZ)V

    return v1
.end method

.method public dismiss()V
    .locals 1

    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO;->OooO0o()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO;->OooOO0:Lcom/ninja/engine/g6;

    invoke-interface {v0}, Lcom/ninja/engine/Us;->dismiss()V

    :cond_0
    return-void
.end method
