.class public Lcom/ninja/engine/Bg;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Bg$OooO0o0;,
        Lcom/ninja/engine/Bg$OooO0Oo;
    }
.end annotation


# instance fields
.field public final OooO00o:Landroid/content/Context;

.field public final OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

.field public final OooO0OO:Landroid/view/View;

.field public final OooO0Oo:Landroidx/appcompat/view/menu/OooO;

.field public OooO0o:Lcom/ninja/engine/Bg$OooO0Oo;

.field public OooO0o0:Lcom/ninja/engine/Bg$OooO0o0;

.field public OooO0oO:Landroid/view/View$OnTouchListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/Bg;-><init>(Landroid/content/Context;Landroid/view/View;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/view/View;I)V
    .locals 6
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    sget v4, Lcom/ninja/engine/yj$OooO0O0;->o00O00:I

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/Bg;-><init>(Landroid/content/Context;Landroid/view/View;III)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/view/View;III)V
    .locals 8
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/Bg;->OooO00o:Landroid/content/Context;

    iput-object p2, p0, Lcom/ninja/engine/Bg;->OooO0OO:Landroid/view/View;

    new-instance v2, Landroidx/appcompat/view/menu/OooO0o0;

    invoke-direct {v2, p1}, Landroidx/appcompat/view/menu/OooO0o0;-><init>(Landroid/content/Context;)V

    iput-object v2, p0, Lcom/ninja/engine/Bg;->OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

    new-instance v0, Lcom/ninja/engine/Bg$OooO00o;

    invoke-direct {v0, p0}, Lcom/ninja/engine/Bg$OooO00o;-><init>(Lcom/ninja/engine/Bg;)V

    invoke-virtual {v2, v0}, Landroidx/appcompat/view/menu/OooO0o0;->OoooOo0(Landroidx/appcompat/view/menu/OooO0o0$OooO00o;)V

    new-instance v7, Landroidx/appcompat/view/menu/OooO;

    const/4 v4, 0x0

    move-object v0, v7

    move-object v1, p1

    move-object v3, p2

    move v5, p4

    move v6, p5

    invoke-direct/range {v0 .. v6}, Landroidx/appcompat/view/menu/OooO;-><init>(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/View;ZII)V

    iput-object v7, p0, Lcom/ninja/engine/Bg;->OooO0Oo:Landroidx/appcompat/view/menu/OooO;

    invoke-virtual {v7, p3}, Landroidx/appcompat/view/menu/OooO;->OooOO0(I)V

    new-instance p1, Lcom/ninja/engine/Bg$OooO0O0;

    invoke-direct {p1, p0}, Lcom/ninja/engine/Bg$OooO0O0;-><init>(Lcom/ninja/engine/Bg;)V

    invoke-virtual {v7, p1}, Landroidx/appcompat/view/menu/OooO;->OooOO0O(Landroid/widget/PopupWindow$OnDismissListener;)V

    return-void
.end method


# virtual methods
.method public OooO(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Bg;->OooO0Oo:Landroidx/appcompat/view/menu/OooO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/OooO;->OooOO0(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Bg;->OooO0Oo:Landroidx/appcompat/view/menu/OooO;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0O0()Landroid/view/View$OnTouchListener;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Bg;->OooO0oO:Landroid/view/View$OnTouchListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/Bg$OooO0OO;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/Bg;->OooO0OO:Landroid/view/View;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/Bg$OooO0OO;-><init>(Lcom/ninja/engine/Bg;Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/ninja/engine/Bg;->OooO0oO:Landroid/view/View$OnTouchListener;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Bg;->OooO0oO:Landroid/view/View$OnTouchListener;

    .line 15
    .line 16
    return-object v0
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Bg;->OooO0Oo:Landroidx/appcompat/view/menu/OooO;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO;->OooO0OO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0Oo()Landroid/view/Menu;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Bg;->OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o()Landroid/widget/ListView;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Bg;->OooO0Oo:Landroidx/appcompat/view/menu/OooO;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO;->OooO0o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Bg;->OooO0Oo:Landroidx/appcompat/view/menu/OooO;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO;->OooO0Oo()Landroid/widget/ListView;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public OooO0o0()Landroid/view/MenuInflater;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Pw;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/Bg;->OooO00o:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/Pw;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public OooO0oO(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/k6;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Bg;->OooO0o0()Landroid/view/MenuInflater;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/ninja/engine/Bg;->OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

    .line 6
    .line 7
    invoke-virtual {v0, p1, v1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooO0oo(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Bg;->OooO0Oo:Landroidx/appcompat/view/menu/OooO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/OooO;->OooO(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOO0(Lcom/ninja/engine/Bg$OooO0Oo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Bg$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Bg;->OooO0o:Lcom/ninja/engine/Bg$OooO0Oo;

    .line 2
    .line 3
    return-void
.end method

.method public OooOO0O(Lcom/ninja/engine/Bg$OooO0o0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Bg$OooO0o0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Bg;->OooO0o0:Lcom/ninja/engine/Bg$OooO0o0;

    .line 2
    .line 3
    return-void
.end method

.method public OooOO0o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Bg;->OooO0Oo:Landroidx/appcompat/view/menu/OooO;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO;->OooOO0o()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
