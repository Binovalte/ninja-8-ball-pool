.class public Lcom/ninja/engine/o00o0OO;
.super Landroid/widget/PopupWindow;
.source "SourceFile"


# static fields
.field public static final OooO0O0:Z


# instance fields
.field public OooO00o:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-boolean v0, Lcom/ninja/engine/o00o0OO;->OooO0O0:Z

    .line 3
    .line 4
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/PopupWindow;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/ninja/engine/o00o0OO;->OooO00o(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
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

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/PopupWindow;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/o00o0OO;->OooO00o(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final OooO00o(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/yj$OooOOO0;->o00o0Ooo:[I

    .line 2
    .line 3
    invoke-static {p1, p2, v0, p3, p4}, Lcom/ninja/engine/Sz;->Oooo00O(Landroid/content/Context;Landroid/util/AttributeSet;[III)Lcom/ninja/engine/Sz;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget p2, Lcom/ninja/engine/yj$OooOOO0;->o00o0o0o:I

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    sget p2, Lcom/ninja/engine/yj$OooOOO0;->o00o0o0o:I

    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    invoke-virtual {p1, p2, p3}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    invoke-virtual {p0, p2}, Lcom/ninja/engine/o00o0OO;->OooO0O0(Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    sget p2, Lcom/ninja/engine/yj$OooOOO0;->o00o0o00:I

    .line 26
    .line 27
    invoke-virtual {p1, p2}, Lcom/ninja/engine/Sz;->OooO0oo(I)Landroid/graphics/drawable/Drawable;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p0, p2}, Landroid/widget/PopupWindow;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/ninja/engine/Sz;->Oooo0()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final OooO0O0(Z)V
    .locals 1

    .line 1
    sget-boolean v0, Lcom/ninja/engine/o00o0OO;->OooO0O0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/ninja/engine/o00o0OO;->OooO00o:Z

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/Dg;->OooO0OO(Landroid/widget/PopupWindow;Z)V

    .line 9
    .line 10
    .line 11
    :goto_0
    return-void
.end method

.method public showAsDropDown(Landroid/view/View;II)V
    .locals 1

    .line 1
    sget-boolean v0, Lcom/ninja/engine/o00o0OO;->OooO0O0:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/ninja/engine/o00o0OO;->OooO00o:Z

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v0

    sub-int/2addr p3, v0

    :cond_0
    invoke-super {p0, p1, p2, p3}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;II)V

    return-void
.end method

.method public showAsDropDown(Landroid/view/View;III)V
    .locals 1

    .line 2
    sget-boolean v0, Lcom/ninja/engine/o00o0OO;->OooO0O0:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/ninja/engine/o00o0OO;->OooO00o:Z

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v0

    sub-int/2addr p3, v0

    :cond_0
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;III)V

    return-void
.end method

.method public update(Landroid/view/View;IIII)V
    .locals 6

    .line 1
    sget-boolean v0, Lcom/ninja/engine/o00o0OO;->OooO0O0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/ninja/engine/o00o0OO;->OooO00o:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    sub-int/2addr p3, v0

    .line 14
    :cond_0
    move v3, p3

    .line 15
    move-object v0, p0

    .line 16
    move-object v1, p1

    .line 17
    move v2, p2

    .line 18
    move v4, p4

    .line 19
    move v5, p5

    .line 20
    invoke-super/range {v0 .. v5}, Landroid/widget/PopupWindow;->update(Landroid/view/View;IIII)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
