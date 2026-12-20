.class public Landroidx/recyclerview/widget/OooO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/OooO$OooO0OO;,
        Landroidx/recyclerview/widget/OooO$OooO0oO;,
        Landroidx/recyclerview/widget/OooO$OooO0o0;,
        Landroidx/recyclerview/widget/OooO$OooO0oo;,
        Landroidx/recyclerview/widget/OooO$OooO;,
        Landroidx/recyclerview/widget/OooO$OooO0Oo;,
        Landroidx/recyclerview/widget/OooO$OooO0o;,
        Landroidx/recyclerview/widget/OooO$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooO00o:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Landroidx/recyclerview/widget/OooO$OooO0Oo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/recyclerview/widget/OooO$OooO00o;

    invoke-direct {v0}, Landroidx/recyclerview/widget/OooO$OooO00o;-><init>()V

    sput-object v0, Landroidx/recyclerview/widget/OooO;->OooO00o:Ljava/util/Comparator;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static OooO00o(Landroidx/recyclerview/widget/OooO$OooO0oo;Landroidx/recyclerview/widget/OooO$OooO0O0;Landroidx/recyclerview/widget/OooO$OooO0OO;Landroidx/recyclerview/widget/OooO$OooO0OO;I)Landroidx/recyclerview/widget/OooO$OooO;
    .locals 11
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0O0()I

    move-result v0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO00o()I

    move-result v1

    sub-int/2addr v0, v1

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0O0()I

    move-result v2

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO00o()I

    move-result v3

    sub-int/2addr v2, v3

    neg-int v3, p4

    move v4, v3

    :goto_1
    if-gt v4, p4, :cond_7

    if-eq v4, v3, :cond_2

    if-eq v4, p4, :cond_1

    add-int/lit8 v5, v4, 0x1

    invoke-virtual {p3, v5}, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0OO(I)I

    move-result v5

    add-int/lit8 v6, v4, -0x1

    invoke-virtual {p3, v6}, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0OO(I)I

    move-result v6

    if-ge v5, v6, :cond_1

    goto :goto_2

    :cond_1
    add-int/lit8 v5, v4, -0x1

    invoke-virtual {p3, v5}, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0OO(I)I

    move-result v5

    add-int/lit8 v6, v5, -0x1

    goto :goto_3

    :cond_2
    :goto_2
    add-int/lit8 v5, v4, 0x1

    invoke-virtual {p3, v5}, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0OO(I)I

    move-result v5

    move v6, v5

    :goto_3
    iget v7, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0Oo:I

    iget v8, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0O0:I

    sub-int/2addr v8, v6

    sub-int/2addr v8, v4

    sub-int/2addr v7, v8

    if-eqz p4, :cond_4

    if-eq v6, v5, :cond_3

    goto :goto_4

    :cond_3
    add-int/lit8 v8, v7, 0x1

    goto :goto_5

    :cond_4
    :goto_4
    move v8, v7

    :goto_5
    iget v9, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO00o:I

    if-le v6, v9, :cond_5

    iget v9, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0OO:I

    if-le v7, v9, :cond_5

    add-int/lit8 v9, v6, -0x1

    add-int/lit8 v10, v7, -0x1

    invoke-virtual {p1, v9, v10}, Landroidx/recyclerview/widget/OooO$OooO0O0;->OooO0O0(II)Z

    move-result v9

    if-eqz v9, :cond_5

    add-int/lit8 v6, v6, -0x1

    add-int/lit8 v7, v7, -0x1

    goto :goto_5

    :cond_5
    invoke-virtual {p3, v4, v6}, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0Oo(II)V

    if-eqz v0, :cond_6

    sub-int v9, v2, v4

    if-lt v9, v3, :cond_6

    if-gt v9, p4, :cond_6

    invoke-virtual {p2, v9}, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0OO(I)I

    move-result v9

    if-lt v9, v6, :cond_6

    new-instance p0, Landroidx/recyclerview/widget/OooO$OooO;

    invoke-direct {p0}, Landroidx/recyclerview/widget/OooO$OooO;-><init>()V

    iput v6, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO00o:I

    iput v7, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0O0:I

    iput v5, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0OO:I

    iput v8, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0Oo:I

    iput-boolean v1, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0o0:Z

    return-object p0

    :cond_6
    add-int/lit8 v4, v4, 0x2

    goto :goto_1

    :cond_7
    const/4 p0, 0x0

    return-object p0
.end method

.method public static OooO0O0(Landroidx/recyclerview/widget/OooO$OooO0O0;)Landroidx/recyclerview/widget/OooO$OooO0o0;
    .locals 1
    .param p0    # Landroidx/recyclerview/widget/OooO$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x1

    invoke-static {p0, v0}, Landroidx/recyclerview/widget/OooO;->OooO0OO(Landroidx/recyclerview/widget/OooO$OooO0O0;Z)Landroidx/recyclerview/widget/OooO$OooO0o0;

    move-result-object p0

    return-object p0
.end method

.method public static OooO0OO(Landroidx/recyclerview/widget/OooO$OooO0O0;Z)Landroidx/recyclerview/widget/OooO$OooO0o0;
    .locals 9
    .param p0    # Landroidx/recyclerview/widget/OooO$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0O0;->OooO0o0()I

    move-result v0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0O0;->OooO0Oo()I

    move-result v1

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    new-instance v3, Landroidx/recyclerview/widget/OooO$OooO0oo;

    const/4 v5, 0x0

    invoke-direct {v3, v5, v0, v5, v1}, Landroidx/recyclerview/widget/OooO$OooO0oo;-><init>(IIII)V

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/2addr v0, v1

    add-int/lit8 v0, v0, 0x1

    div-int/lit8 v0, v0, 0x2

    new-instance v1, Landroidx/recyclerview/widget/OooO$OooO0OO;

    mul-int/lit8 v0, v0, 0x2

    add-int/lit8 v0, v0, 0x1

    invoke-direct {v1, v0}, Landroidx/recyclerview/widget/OooO$OooO0OO;-><init>(I)V

    new-instance v3, Landroidx/recyclerview/widget/OooO$OooO0OO;

    invoke-direct {v3, v0}, Landroidx/recyclerview/widget/OooO$OooO0OO;-><init>(I)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :goto_0
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_3

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v5

    add-int/lit8 v5, v5, -0x1

    invoke-interface {v2, v5}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/recyclerview/widget/OooO$OooO0oo;

    invoke-static {v5, p0, v1, v3}, Landroidx/recyclerview/widget/OooO;->OooO0o0(Landroidx/recyclerview/widget/OooO$OooO0oo;Landroidx/recyclerview/widget/OooO$OooO0O0;Landroidx/recyclerview/widget/OooO$OooO0OO;Landroidx/recyclerview/widget/OooO$OooO0OO;)Landroidx/recyclerview/widget/OooO$OooO;

    move-result-object v6

    if-eqz v6, :cond_2

    invoke-virtual {v6}, Landroidx/recyclerview/widget/OooO$OooO;->OooO00o()I

    move-result v7

    if-lez v7, :cond_0

    invoke-virtual {v6}, Landroidx/recyclerview/widget/OooO$OooO;->OooO0Oo()Landroidx/recyclerview/widget/OooO$OooO0Oo;

    move-result-object v7

    invoke-interface {v4, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_0
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_1

    new-instance v7, Landroidx/recyclerview/widget/OooO$OooO0oo;

    invoke-direct {v7}, Landroidx/recyclerview/widget/OooO$OooO0oo;-><init>()V

    goto :goto_1

    :cond_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v7

    add-int/lit8 v7, v7, -0x1

    invoke-interface {v0, v7}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/recyclerview/widget/OooO$OooO0oo;

    :goto_1
    iget v8, v5, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO00o:I

    iput v8, v7, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO00o:I

    iget v8, v5, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0OO:I

    iput v8, v7, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0OO:I

    iget v8, v6, Landroidx/recyclerview/widget/OooO$OooO;->OooO00o:I

    iput v8, v7, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0O0:I

    iget v8, v6, Landroidx/recyclerview/widget/OooO$OooO;->OooO0O0:I

    iput v8, v7, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0Oo:I

    invoke-interface {v2, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget v7, v5, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0O0:I

    iput v7, v5, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0O0:I

    iget v7, v5, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0Oo:I

    iput v7, v5, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0Oo:I

    iget v7, v6, Landroidx/recyclerview/widget/OooO$OooO;->OooO0OO:I

    iput v7, v5, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO00o:I

    iget v6, v6, Landroidx/recyclerview/widget/OooO$OooO;->OooO0Oo:I

    iput v6, v5, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0OO:I

    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    sget-object v0, Landroidx/recyclerview/widget/OooO;->OooO00o:Ljava/util/Comparator;

    invoke-static {v4, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    new-instance v0, Landroidx/recyclerview/widget/OooO$OooO0o0;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO00o()[I

    move-result-object v5

    invoke-virtual {v3}, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO00o()[I

    move-result-object v6

    move-object v2, v0

    move-object v3, p0

    move v7, p1

    invoke-direct/range {v2 .. v7}, Landroidx/recyclerview/widget/OooO$OooO0o0;-><init>(Landroidx/recyclerview/widget/OooO$OooO0O0;Ljava/util/List;[I[IZ)V

    return-object v0
.end method

.method public static OooO0Oo(Landroidx/recyclerview/widget/OooO$OooO0oo;Landroidx/recyclerview/widget/OooO$OooO0O0;Landroidx/recyclerview/widget/OooO$OooO0OO;Landroidx/recyclerview/widget/OooO$OooO0OO;I)Landroidx/recyclerview/widget/OooO$OooO;
    .locals 11
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0O0()I

    move-result v0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO00o()I

    move-result v1

    sub-int/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0O0()I

    move-result v0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO00o()I

    move-result v3

    sub-int/2addr v0, v3

    neg-int v3, p4

    move v4, v3

    :goto_1
    if-gt v4, p4, :cond_7

    if-eq v4, v3, :cond_2

    if-eq v4, p4, :cond_1

    add-int/lit8 v5, v4, 0x1

    invoke-virtual {p2, v5}, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0OO(I)I

    move-result v5

    add-int/lit8 v6, v4, -0x1

    invoke-virtual {p2, v6}, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0OO(I)I

    move-result v6

    if-le v5, v6, :cond_1

    goto :goto_2

    :cond_1
    add-int/lit8 v5, v4, -0x1

    invoke-virtual {p2, v5}, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0OO(I)I

    move-result v5

    add-int/lit8 v6, v5, 0x1

    goto :goto_3

    :cond_2
    :goto_2
    add-int/lit8 v5, v4, 0x1

    invoke-virtual {p2, v5}, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0OO(I)I

    move-result v5

    move v6, v5

    :goto_3
    iget v7, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0OO:I

    iget v8, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO00o:I

    sub-int v8, v6, v8

    add-int/2addr v7, v8

    sub-int/2addr v7, v4

    if-eqz p4, :cond_4

    if-eq v6, v5, :cond_3

    goto :goto_4

    :cond_3
    add-int/lit8 v8, v7, -0x1

    goto :goto_5

    :cond_4
    :goto_4
    move v8, v7

    :goto_5
    iget v9, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0O0:I

    if-ge v6, v9, :cond_5

    iget v9, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0Oo:I

    if-ge v7, v9, :cond_5

    invoke-virtual {p1, v6, v7}, Landroidx/recyclerview/widget/OooO$OooO0O0;->OooO0O0(II)Z

    move-result v9

    if-eqz v9, :cond_5

    add-int/lit8 v6, v6, 0x1

    add-int/lit8 v7, v7, 0x1

    goto :goto_5

    :cond_5
    invoke-virtual {p2, v4, v6}, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0Oo(II)V

    if-eqz v2, :cond_6

    sub-int v9, v0, v4

    add-int/lit8 v10, v3, 0x1

    if-lt v9, v10, :cond_6

    add-int/lit8 v10, p4, -0x1

    if-gt v9, v10, :cond_6

    invoke-virtual {p3, v9}, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0OO(I)I

    move-result v9

    if-gt v9, v6, :cond_6

    new-instance p0, Landroidx/recyclerview/widget/OooO$OooO;

    invoke-direct {p0}, Landroidx/recyclerview/widget/OooO$OooO;-><init>()V

    iput v5, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO00o:I

    iput v8, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0O0:I

    iput v6, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0OO:I

    iput v7, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0Oo:I

    iput-boolean v1, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0o0:Z

    return-object p0

    :cond_6
    add-int/lit8 v4, v4, 0x2

    goto :goto_1

    :cond_7
    const/4 p0, 0x0

    return-object p0
.end method

.method public static OooO0o0(Landroidx/recyclerview/widget/OooO$OooO0oo;Landroidx/recyclerview/widget/OooO$OooO0O0;Landroidx/recyclerview/widget/OooO$OooO0OO;Landroidx/recyclerview/widget/OooO$OooO0OO;)Landroidx/recyclerview/widget/OooO$OooO;
    .locals 4
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0O0()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-lt v0, v2, :cond_3

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO00o()I

    move-result v0

    if-ge v0, v2, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0O0()I

    move-result v0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO00o()I

    move-result v3

    add-int/2addr v0, v3

    add-int/2addr v0, v2

    div-int/lit8 v0, v0, 0x2

    iget v3, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO00o:I

    invoke-virtual {p2, v2, v3}, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0Oo(II)V

    iget v3, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0O0:I

    invoke-virtual {p3, v2, v3}, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0Oo(II)V

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_3

    invoke-static {p0, p1, p2, p3, v2}, Landroidx/recyclerview/widget/OooO;->OooO0Oo(Landroidx/recyclerview/widget/OooO$OooO0oo;Landroidx/recyclerview/widget/OooO$OooO0O0;Landroidx/recyclerview/widget/OooO$OooO0OO;Landroidx/recyclerview/widget/OooO$OooO0OO;I)Landroidx/recyclerview/widget/OooO$OooO;

    move-result-object v3

    if-eqz v3, :cond_1

    return-object v3

    :cond_1
    invoke-static {p0, p1, p2, p3, v2}, Landroidx/recyclerview/widget/OooO;->OooO00o(Landroidx/recyclerview/widget/OooO$OooO0oo;Landroidx/recyclerview/widget/OooO$OooO0O0;Landroidx/recyclerview/widget/OooO$OooO0OO;Landroidx/recyclerview/widget/OooO$OooO0OO;I)Landroidx/recyclerview/widget/OooO$OooO;

    move-result-object v3

    if-eqz v3, :cond_2

    return-object v3

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    :goto_1
    return-object v1
.end method
