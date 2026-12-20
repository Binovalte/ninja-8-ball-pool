.class public Lcom/ninja/engine/QJ$OooO0Oo;
.super Lcom/ninja/engine/QJ$OooO0oO;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x1e
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/QJ;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation


# instance fields
.field public final OooO0O0:Lcom/ninja/engine/QJ;

.field public final OooO0OO:Landroid/view/WindowInsetsController;

.field public final OooO0Oo:Lcom/ninja/engine/St;

.field public OooO0o:Landroid/view/Window;

.field public final OooO0o0:Lcom/ninja/engine/gt;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/gt<",
            "Lcom/ninja/engine/QJ$OooO0oo;",
            "Landroid/view/WindowInsetsController$OnControllableInsetsChangedListener;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/view/Window;Lcom/ninja/engine/QJ;Lcom/ninja/engine/St;)V
    .locals 1
    .param p1    # Landroid/view/Window;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/QJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/St;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/TJ;->OooO00o(Landroid/view/Window;)Landroid/view/WindowInsetsController;

    move-result-object v0

    invoke-direct {p0, v0, p2, p3}, Lcom/ninja/engine/QJ$OooO0Oo;-><init>(Landroid/view/WindowInsetsController;Lcom/ninja/engine/QJ;Lcom/ninja/engine/St;)V

    iput-object p1, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0o:Landroid/view/Window;

    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsetsController;Lcom/ninja/engine/QJ;Lcom/ninja/engine/St;)V
    .locals 1
    .param p1    # Landroid/view/WindowInsetsController;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/QJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/St;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/QJ$OooO0oO;-><init>()V

    new-instance v0, Lcom/ninja/engine/gt;

    invoke-direct {v0}, Lcom/ninja/engine/gt;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0o0:Lcom/ninja/engine/gt;

    iput-object p1, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    iput-object p2, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0O0:Lcom/ninja/engine/QJ;

    iput-object p3, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/St;

    return-void
.end method

.method public static synthetic OooOO0o(Lcom/ninja/engine/QJ$OooO0Oo;Lcom/ninja/engine/QJ$OooO0oo;Landroid/view/WindowInsetsController;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/QJ$OooO0Oo;->OooOOO0(Lcom/ninja/engine/QJ$OooO0oo;Landroid/view/WindowInsetsController;I)V

    return-void
.end method


# virtual methods
.method public OooO(Z)V
    .locals 2

    .line 1
    const/16 v0, 0x2000

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    iget-object p1, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0o:Landroid/view/Window;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/ninja/engine/QJ$OooO0Oo;->OooOOO(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 15
    .line 16
    invoke-static {p1, v1, v1}, Lcom/ninja/engine/RJ;->OooO00o(Landroid/view/WindowInsetsController;II)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0o:Landroid/view/Window;

    .line 21
    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Lcom/ninja/engine/QJ$OooO0Oo;->OooOOOO(I)V

    .line 25
    .line 26
    .line 27
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/RJ;->OooO00o(Landroid/view/WindowInsetsController;II)V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public OooO00o(Lcom/ninja/engine/QJ$OooO0oo;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/QJ$OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0o0:Lcom/ninja/engine/gt;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/gt;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Lcom/ninja/engine/YJ;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/YJ;-><init>(Lcom/ninja/engine/QJ$OooO0Oo;Lcom/ninja/engine/QJ$OooO0oo;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0o0:Lcom/ninja/engine/gt;

    .line 16
    .line 17
    invoke-virtual {v1, p1, v0}, Lcom/ninja/engine/gt;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 21
    .line 22
    invoke-static {p1, v0}, Lcom/ninja/engine/Wt;->OooO00o(Landroid/view/WindowInsetsController;Landroid/view/WindowInsetsController$OnControllableInsetsChangedListener;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public OooO0O0(IJLandroid/view/animation/Interpolator;Landroid/os/CancellationSignal;Lcom/ninja/engine/ZI;)V
    .locals 7
    .param p4    # Landroid/view/animation/Interpolator;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p5    # Landroid/os/CancellationSignal;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p6    # Lcom/ninja/engine/ZI;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v6, Lcom/ninja/engine/QJ$OooO0Oo$OooO00o;

    .line 2
    .line 3
    invoke-direct {v6, p0, p6}, Lcom/ninja/engine/QJ$OooO0Oo$OooO00o;-><init>(Lcom/ninja/engine/QJ$OooO0Oo;Lcom/ninja/engine/ZI;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 7
    .line 8
    move v1, p1

    .line 9
    move-wide v2, p2

    .line 10
    move-object v4, p4

    .line 11
    move-object v5, p5

    .line 12
    invoke-static/range {v0 .. v6}, Lcom/ninja/engine/UJ;->OooO00o(Landroid/view/WindowInsetsController;IJLandroid/view/animation/Interpolator;Landroid/os/CancellationSignal;Landroid/view/WindowInsetsAnimationControlListener;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public OooO0OO()I
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0o:Landroid/view/Window;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x1538b9a6

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    check-cast v0, Ljava/lang/Integer;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x1

    .line 26
    :goto_0
    return v0

    .line 27
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/ninja/engine/XJ;->OooO00o(Landroid/view/WindowInsetsController;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    return v0
.end method

.method public OooO0Oo(I)V
    .locals 1

    .line 1
    and-int/lit8 v0, p1, 0x8

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/St;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/St;->OooO00o()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 11
    .line 12
    and-int/lit8 p1, p1, -0x9

    .line 13
    .line 14
    invoke-static {v0, p1}, Lcom/ninja/engine/Yt;->OooO00o(Landroid/view/WindowInsetsController;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public OooO0o()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1, v1}, Lcom/ninja/engine/RJ;->OooO00o(Landroid/view/WindowInsetsController;II)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/ninja/engine/SJ;->OooO00o(Landroid/view/WindowInsetsController;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    and-int/lit8 v0, v0, 0x8

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    :cond_0
    return v1
.end method

.method public OooO0o0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1, v1}, Lcom/ninja/engine/RJ;->OooO00o(Landroid/view/WindowInsetsController;II)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/ninja/engine/SJ;->OooO00o(Landroid/view/WindowInsetsController;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    and-int/lit8 v0, v0, 0x10

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    :cond_0
    return v1
.end method

.method public OooO0oO(Lcom/ninja/engine/QJ$OooO0oo;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/QJ$OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0o0:Lcom/ninja/engine/gt;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/gt;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Lcom/ninja/engine/WJ;->OooO00o(Ljava/lang/Object;)Landroid/view/WindowInsetsController$OnControllableInsetsChangedListener;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 14
    .line 15
    invoke-static {v0, p1}, Lcom/ninja/engine/Xt;->OooO00o(Landroid/view/WindowInsetsController;Landroid/view/WindowInsetsController$OnControllableInsetsChangedListener;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public OooO0oo(Z)V
    .locals 2

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0o:Landroid/view/Window;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/ninja/engine/QJ$OooO0Oo;->OooOOO(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 13
    .line 14
    invoke-static {p1, v0, v0}, Lcom/ninja/engine/RJ;->OooO00o(Landroid/view/WindowInsetsController;II)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0o:Landroid/view/Window;

    .line 19
    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Lcom/ninja/engine/QJ$OooO0Oo;->OooOOOO(I)V

    .line 23
    .line 24
    .line 25
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-static {p1, v1, v0}, Lcom/ninja/engine/RJ;->OooO00o(Landroid/view/WindowInsetsController;II)V

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void
.end method

.method public OooOO0(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0o:Landroid/view/Window;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const v2, 0x1538b9a6

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v2, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    const/16 v1, 0x1000

    .line 23
    .line 24
    const/16 v2, 0x800

    .line 25
    .line 26
    if-eq p1, v0, :cond_1

    .line 27
    .line 28
    const/4 v0, 0x2

    .line 29
    if-eq p1, v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {p0, v2}, Lcom/ninja/engine/QJ$OooO0Oo;->OooOOOO(I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v1}, Lcom/ninja/engine/QJ$OooO0Oo;->OooOOO(I)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {p0, v1}, Lcom/ninja/engine/QJ$OooO0Oo;->OooOOOO(I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v2}, Lcom/ninja/engine/QJ$OooO0Oo;->OooOOO(I)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const/16 p1, 0x1800

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lcom/ninja/engine/QJ$OooO0Oo;->OooOOOO(I)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 53
    .line 54
    invoke-static {v0, p1}, Lcom/ninja/engine/VJ;->OooO00o(Landroid/view/WindowInsetsController;I)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void
.end method

.method public OooOO0O(I)V
    .locals 1

    .line 1
    and-int/lit8 v0, p1, 0x8

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/St;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/St;->OooO0O0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 11
    .line 12
    and-int/lit8 p1, p1, -0x9

    .line 13
    .line 14
    invoke-static {v0, p1}, Lcom/ninja/engine/Vt;->OooO00o(Landroid/view/WindowInsetsController;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public OooOOO(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0o:Landroid/view/Window;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getSystemUiVisibility()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    or-int/2addr p1, v1

    .line 12
    invoke-virtual {v0, p1}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final synthetic OooOOO0(Lcom/ninja/engine/QJ$OooO0oo;Landroid/view/WindowInsetsController;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 2
    .line 3
    if-ne v0, p2, :cond_0

    .line 4
    .line 5
    iget-object p2, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0O0:Lcom/ninja/engine/QJ;

    .line 6
    .line 7
    invoke-interface {p1, p2, p3}, Lcom/ninja/engine/QJ$OooO0oo;->OooO00o(Lcom/ninja/engine/QJ;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public OooOOOO(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0o:Landroid/view/Window;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getSystemUiVisibility()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    not-int p1, p1

    .line 12
    and-int/2addr p1, v1

    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
