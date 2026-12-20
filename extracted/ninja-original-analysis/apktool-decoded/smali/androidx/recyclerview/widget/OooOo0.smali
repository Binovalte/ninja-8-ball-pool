.class public Landroidx/recyclerview/widget/OooOo0;
.super Landroidx/recyclerview/widget/OooOoO0;
.source "SourceFile"


# static fields
.field public static final OooO0oO:I = 0x64


# instance fields
.field public OooO0o:Landroidx/recyclerview/widget/OooOo00;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0o0:Landroidx/recyclerview/widget/OooOo00;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroidx/recyclerview/widget/OooOoO0;-><init>()V

    return-void
.end method

.method private OooOOO(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;Landroidx/recyclerview/widget/OooOo00;)Landroid/view/View;
    .locals 8
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    invoke-virtual {p2}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result v2

    invoke-virtual {p2}, Landroidx/recyclerview/widget/OooOo00;->OooOOOO()I

    move-result v3

    div-int/lit8 v3, v3, 0x2

    add-int/2addr v2, v3

    const v3, 0x7fffffff

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v0, :cond_2

    invoke-virtual {p1, v4}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v5

    invoke-virtual {p2, v5}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v6

    invoke-virtual {p2, v5}, Landroidx/recyclerview/widget/OooOo00;->OooO0o0(Landroid/view/View;)I

    move-result v7

    div-int/lit8 v7, v7, 0x2

    add-int/2addr v6, v7

    sub-int/2addr v6, v2

    invoke-static {v6}, Ljava/lang/Math;->abs(I)I

    move-result v6

    if-ge v6, v3, :cond_1

    move-object v1, v5

    move v3, v6

    :cond_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    return-object v1
.end method

.method private OooOOO0(Landroid/view/View;Landroidx/recyclerview/widget/OooOo00;)I
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0oO(Landroid/view/View;)I

    move-result v0

    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0o0(Landroid/view/View;)I

    move-result p1

    div-int/lit8 p1, p1, 0x2

    add-int/2addr v0, p1

    invoke-virtual {p2}, Landroidx/recyclerview/widget/OooOo00;->OooOOO()I

    move-result p1

    invoke-virtual {p2}, Landroidx/recyclerview/widget/OooOo00;->OooOOOO()I

    move-result p2

    div-int/lit8 p2, p2, 0x2

    add-int/2addr p1, p2

    sub-int/2addr v0, p1

    return v0
.end method

.method private OooOOOO(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOOOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOo0;->OooO0o:Landroidx/recyclerview/widget/OooOo00;

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    if-eq v0, p1, :cond_1

    :cond_0
    invoke-static {p1}, Landroidx/recyclerview/widget/OooOo00;->OooO00o(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;

    move-result-object p1

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOo0;->OooO0o:Landroidx/recyclerview/widget/OooOo00;

    :cond_1
    iget-object p1, p0, Landroidx/recyclerview/widget/OooOo0;->OooO0o:Landroidx/recyclerview/widget/OooOo00;

    return-object p1
.end method

.method private OooOOo0(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOOOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOo0;->OooO0o0:Landroidx/recyclerview/widget/OooOo00;

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    if-eq v0, p1, :cond_1

    :cond_0
    invoke-static {p1}, Landroidx/recyclerview/widget/OooOo00;->OooO0OO(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;

    move-result-object p1

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOo0;->OooO0o0:Landroidx/recyclerview/widget/OooOo00;

    :cond_1
    iget-object p1, p0, Landroidx/recyclerview/widget/OooOo0;->OooO0o0:Landroidx/recyclerview/widget/OooOo00;

    return-object p1
.end method


# virtual methods
.method public OooO(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;II)I
    .locals 11
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO0o()I

    move-result v0

    const/4 v1, -0x1

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOo0;->OooOOOo(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;

    move-result-object v2

    if-nez v2, :cond_1

    return v1

    :cond_1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v3

    const/4 v4, 0x0

    const/high16 v5, -0x80000000

    const v6, 0x7fffffff

    const/4 v7, 0x0

    move-object v5, v4

    const/high16 v6, -0x80000000

    const v7, 0x7fffffff

    const/4 v8, 0x0

    :goto_0
    if-ge v8, v3, :cond_5

    invoke-virtual {p1, v8}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v9

    if-nez v9, :cond_2

    goto :goto_1

    :cond_2
    invoke-direct {p0, v9, v2}, Landroidx/recyclerview/widget/OooOo0;->OooOOO0(Landroid/view/View;Landroidx/recyclerview/widget/OooOo00;)I

    move-result v10

    if-gtz v10, :cond_3

    if-le v10, v6, :cond_3

    move-object v5, v9

    move v6, v10

    :cond_3
    if-ltz v10, :cond_4

    if-ge v10, v7, :cond_4

    move-object v4, v9

    move v7, v10

    :cond_4
    :goto_1
    add-int/lit8 v8, v8, 0x1

    goto :goto_0

    :cond_5
    invoke-virtual {p0, p1, p2, p3}, Landroidx/recyclerview/widget/OooOo0;->OooOOo(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;II)Z

    move-result p2

    if-eqz p2, :cond_6

    if-eqz v4, :cond_6

    invoke-virtual {p1, v4}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p1

    return p1

    :cond_6
    if-nez p2, :cond_7

    if-eqz v5, :cond_7

    invoke-virtual {p1, v5}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p1

    return p1

    :cond_7
    if-eqz p2, :cond_8

    move-object v4, v5

    :cond_8
    if-nez v4, :cond_9

    return v1

    :cond_9
    invoke-virtual {p1, v4}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result p3

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOo0;->OooOOoo(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Z

    move-result p1

    if-ne p1, p2, :cond_a

    const/4 p1, -0x1

    goto :goto_2

    :cond_a
    const/4 p1, 0x1

    :goto_2
    add-int/2addr p3, p1

    if-ltz p3, :cond_c

    if-lt p3, v0, :cond_b

    goto :goto_3

    :cond_b
    return p3

    :cond_c
    :goto_3
    return v1
.end method

.method public OooO0OO(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;Landroid/view/View;)[I
    .locals 4
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOOOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x2

    new-array v0, v0, [I

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOOoo()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/OooOo0;->OooOOOO(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;

    move-result-object v1

    invoke-direct {p0, p2, v1}, Landroidx/recyclerview/widget/OooOo0;->OooOOO0(Landroid/view/View;Landroidx/recyclerview/widget/OooOo00;)I

    move-result v1

    aput v1, v0, v2

    goto :goto_0

    :cond_0
    aput v2, v0, v2

    :goto_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOo00()Z

    move-result v1

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/OooOo0;->OooOOo0(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;

    move-result-object p1

    invoke-direct {p0, p2, p1}, Landroidx/recyclerview/widget/OooOo0;->OooOOO0(Landroid/view/View;Landroidx/recyclerview/widget/OooOo00;)I

    move-result p1

    aput p1, v0, v3

    goto :goto_1

    :cond_1
    aput v2, v0, v3

    :goto_1
    return-object v0
.end method

.method public OooO0o0(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/RecyclerView$OooOoo;
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOOOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    instance-of p1, p1, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO0O0;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    new-instance p1, Landroidx/recyclerview/widget/OooOo0$OooO00o;

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p1, p0, v0}, Landroidx/recyclerview/widget/OooOo0$OooO00o;-><init>(Landroidx/recyclerview/widget/OooOo0;Landroid/content/Context;)V

    return-object p1
.end method

.method public OooO0oo(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroid/view/View;
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOo00()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/OooOo0;->OooOOo0(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;

    move-result-object v0

    :goto_0
    invoke-direct {p0, p1, v0}, Landroidx/recyclerview/widget/OooOo0;->OooOOO(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;Landroidx/recyclerview/widget/OooOo00;)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOOoo()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/OooOo0;->OooOOOO(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public final OooOOOo(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOo00()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/OooOo0;->OooOOo0(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOOoo()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/OooOo0;->OooOOOO(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;

    move-result-object p1

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public final OooOOo(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;II)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOOoo()Z

    move-result p1

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p1, :cond_1

    if-lez p2, :cond_0

    const/4 v0, 0x1

    :cond_0
    return v0

    :cond_1
    if-lez p3, :cond_2

    const/4 v0, 0x1

    :cond_2
    return v0
.end method

.method public final OooOOoo(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooO0o()I

    move-result v0

    instance-of v1, p1, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO0O0;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO0O0;

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    invoke-interface {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO0O0;->OooO0OO(I)Landroid/graphics/PointF;

    move-result-object p1

    if-eqz p1, :cond_1

    iget v0, p1, Landroid/graphics/PointF;->x:F

    const/4 v3, 0x0

    cmpg-float v0, v0, v3

    if-ltz v0, :cond_0

    iget p1, p1, Landroid/graphics/PointF;->y:F

    cmpg-float p1, p1, v3

    if-gez p1, :cond_1

    :cond_0
    const/4 v2, 0x1

    :cond_1
    return v2
.end method
