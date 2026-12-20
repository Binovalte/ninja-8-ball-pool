.class public Lcom/ninja/engine/zo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public OooO00o:Landroid/content/Context;

.field public OooO0O0:I

.field public OooO0OO:Landroid/view/ViewGroup;

.field public OooO0Oo:Landroid/view/View;

.field public OooO0o:Ljava/lang/Runnable;

.field public OooO0o0:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;)V
    .locals 1
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lcom/ninja/engine/zo;->OooO0O0:I

    iput-object p1, p0, Lcom/ninja/engine/zo;->OooO0OO:Landroid/view/ViewGroup;

    return-void
.end method

.method public constructor <init>(Landroid/view/ViewGroup;ILandroid/content/Context;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lcom/ninja/engine/zo;->OooO00o:Landroid/content/Context;

    iput-object p1, p0, Lcom/ninja/engine/zo;->OooO0OO:Landroid/view/ViewGroup;

    iput p2, p0, Lcom/ninja/engine/zo;->OooO0O0:I

    return-void
.end method

.method public constructor <init>(Landroid/view/ViewGroup;Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lcom/ninja/engine/zo;->OooO0O0:I

    iput-object p1, p0, Lcom/ninja/engine/zo;->OooO0OO:Landroid/view/ViewGroup;

    iput-object p2, p0, Lcom/ninja/engine/zo;->OooO0Oo:Landroid/view/View;

    return-void
.end method

.method public static OooO0OO(Landroid/view/ViewGroup;)Lcom/ninja/engine/zo;
    .locals 1
    .param p0    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    sget v0, Lcom/ninja/engine/Lj$OooO00o;->OooO0oO:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/ninja/engine/zo;

    .line 8
    .line 9
    return-object p0
.end method

.method public static OooO0Oo(Landroid/view/ViewGroup;ILandroid/content/Context;)Lcom/ninja/engine/zo;
    .locals 2
    .param p0    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/O00O00OO;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget v0, Lcom/ninja/engine/Lj$OooO00o;->OooOO0o:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/util/SparseArray;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Landroid/util/SparseArray;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 14
    .line 15
    .line 16
    sget v1, Lcom/ninja/engine/Lj$OooO00o;->OooOO0o:I

    .line 17
    .line 18
    invoke-virtual {p0, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/ninja/engine/zo;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_1
    new-instance v1, Lcom/ninja/engine/zo;

    .line 31
    .line 32
    invoke-direct {v1, p0, p1, p2}, Lcom/ninja/engine/zo;-><init>(Landroid/view/ViewGroup;ILandroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p1, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-object v1
.end method

.method public static OooO0oO(Landroid/view/ViewGroup;Lcom/ninja/engine/zo;)V
    .locals 1
    .param p0    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/zo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    sget v0, Lcom/ninja/engine/Lj$OooO00o;->OooO0oO:I

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO(Ljava/lang/Runnable;)V
    .locals 0
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/zo;->OooO0o:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-void
.end method

.method public OooO00o()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/zo;->OooO0O0:I

    .line 2
    .line 3
    if-gtz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/zo;->OooO0Oo:Landroid/view/View;

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/zo;->OooO0o0()Landroid/view/ViewGroup;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 14
    .line 15
    .line 16
    iget v0, p0, Lcom/ninja/engine/zo;->OooO0O0:I

    .line 17
    .line 18
    if-lez v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/zo;->OooO00o:Landroid/content/Context;

    .line 21
    .line 22
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget v1, p0, Lcom/ninja/engine/zo;->OooO0O0:I

    .line 27
    .line 28
    iget-object v2, p0, Lcom/ninja/engine/zo;->OooO0OO:Landroid/view/ViewGroup;

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/zo;->OooO0OO:Landroid/view/ViewGroup;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/ninja/engine/zo;->OooO0Oo:Landroid/view/View;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/zo;->OooO0o0:Ljava/lang/Runnable;

    .line 42
    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 46
    .line 47
    .line 48
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/zo;->OooO0OO:Landroid/view/ViewGroup;

    .line 49
    .line 50
    invoke-static {v0, p0}, Lcom/ninja/engine/zo;->OooO0oO(Landroid/view/ViewGroup;Lcom/ninja/engine/zo;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public OooO0O0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/zo;->OooO0OO:Landroid/view/ViewGroup;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/zo;->OooO0OO(Landroid/view/ViewGroup;)Lcom/ninja/engine/zo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-ne v0, p0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/zo;->OooO0o:Ljava/lang/Runnable;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public OooO0o()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/zo;->OooO0O0:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public OooO0o0()Landroid/view/ViewGroup;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/zo;->OooO0OO:Landroid/view/ViewGroup;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oo(Ljava/lang/Runnable;)V
    .locals 0
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/zo;->OooO0o0:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-void
.end method
