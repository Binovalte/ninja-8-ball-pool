.class public Landroidx/recyclerview/widget/OooO$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o0"
.end annotation


# static fields
.field public static final OooO:I = 0x1

.field public static final OooO0oo:I = -0x1

.field public static final OooOO0:I = 0x2

.field public static final OooOO0O:I = 0x4

.field public static final OooOO0o:I = 0x8

.field public static final OooOOO:I = 0x4

.field public static final OooOOO0:I = 0xc

.field public static final OooOOOO:I = 0xf


# instance fields
.field public final OooO00o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/OooO$OooO0Oo;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0O0:[I

.field public final OooO0OO:[I

.field public final OooO0Oo:Landroidx/recyclerview/widget/OooO$OooO0O0;

.field public final OooO0o:I

.field public final OooO0o0:I

.field public final OooO0oO:Z


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooO$OooO0O0;Ljava/util/List;[I[IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/OooO$OooO0O0;",
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/OooO$OooO0Oo;",
            ">;[I[IZ)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO00o:Ljava/util/List;

    iput-object p3, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0O0:[I

    iput-object p4, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0OO:[I

    const/4 p2, 0x0

    invoke-static {p3, p2}, Ljava/util/Arrays;->fill([II)V

    invoke-static {p4, p2}, Ljava/util/Arrays;->fill([II)V

    iput-object p1, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/OooO$OooO0O0;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooO$OooO0O0;->OooO0o0()I

    move-result p2

    iput p2, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0o0:I

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooO$OooO0O0;->OooO0Oo()I

    move-result p1

    iput p1, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0o:I

    iput-boolean p5, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0oO:Z

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO00o()V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0oO()V

    return-void
.end method

.method public static OooO(Ljava/util/Collection;IZ)Landroidx/recyclerview/widget/OooO$OooO0oO;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/recyclerview/widget/OooO$OooO0oO;",
            ">;IZ)",
            "Landroidx/recyclerview/widget/OooO$OooO0oO;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/OooO$OooO0oO;

    iget v1, v0, Landroidx/recyclerview/widget/OooO$OooO0oO;->OooO00o:I

    if-ne v1, p1, :cond_0

    iget-boolean v1, v0, Landroidx/recyclerview/widget/OooO$OooO0oO;->OooO0OO:Z

    if-ne v1, p2, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/OooO$OooO0oO;

    iget v1, p1, Landroidx/recyclerview/widget/OooO$OooO0oO;->OooO0O0:I

    if-eqz p2, :cond_2

    add-int/lit8 v1, v1, -0x1

    :goto_1
    iput v1, p1, Landroidx/recyclerview/widget/OooO$OooO0oO;->OooO0O0:I

    goto :goto_0

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_3
    return-object v0
.end method


# virtual methods
.method public final OooO00o()V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO00o:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO00o:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/OooO$OooO0Oo;

    :goto_0
    if-eqz v0, :cond_1

    iget v2, v0, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO00o:I

    if-nez v2, :cond_1

    iget v0, v0, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO0O0:I

    if-eqz v0, :cond_2

    :cond_1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO00o:Ljava/util/List;

    new-instance v2, Landroidx/recyclerview/widget/OooO$OooO0Oo;

    invoke-direct {v2, v1, v1, v1}, Landroidx/recyclerview/widget/OooO$OooO0Oo;-><init>(III)V

    invoke-interface {v0, v1, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    :cond_2
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO00o:Ljava/util/List;

    new-instance v2, Landroidx/recyclerview/widget/OooO$OooO0Oo;

    iget v3, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0o0:I

    iget v4, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0o:I

    invoke-direct {v2, v3, v4, v1}, Landroidx/recyclerview/widget/OooO$OooO0Oo;-><init>(III)V

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public OooO0O0(I)I
    .locals 3
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    .line 1
    if-ltz p1, :cond_1

    iget v0, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0o:I

    if-ge p1, v0, :cond_1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0OO:[I

    aget p1, v0, p1

    and-int/lit8 v0, p1, 0xf

    if-nez v0, :cond_0

    const/4 p1, -0x1

    return p1

    :cond_0
    shr-int/lit8 p1, p1, 0x4

    return p1

    :cond_1
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Index out of bounds - passed position = "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ", new list size = "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p1, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0o:I

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public OooO0OO(I)I
    .locals 3
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    .line 1
    if-ltz p1, :cond_1

    iget v0, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0o0:I

    if-ge p1, v0, :cond_1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0O0:[I

    aget p1, v0, p1

    and-int/lit8 v0, p1, 0xf

    if-nez v0, :cond_0

    const/4 p1, -0x1

    return p1

    :cond_0
    shr-int/lit8 p1, p1, 0x4

    return p1

    :cond_1
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Index out of bounds - passed position = "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ", old list size = "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p1, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0o0:I

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public OooO0Oo(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/OooO0O0;

    invoke-direct {v0, p1}, Landroidx/recyclerview/widget/OooO0O0;-><init>(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0o0(Lcom/ninja/engine/O0OOO;)V

    return-void
.end method

.method public final OooO0o(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO00o:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v1, v0, :cond_3

    iget-object v3, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO00o:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/recyclerview/widget/OooO$OooO0Oo;

    :goto_1
    iget v4, v3, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO0O0:I

    if-ge v2, v4, :cond_2

    iget-object v4, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0OO:[I

    aget v4, v4, v2

    if-nez v4, :cond_1

    iget-object v4, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/OooO$OooO0O0;

    invoke-virtual {v4, p1, v2}, Landroidx/recyclerview/widget/OooO$OooO0O0;->OooO0O0(II)Z

    move-result v4

    if-eqz v4, :cond_1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/OooO$OooO0O0;

    invoke-virtual {v0, p1, v2}, Landroidx/recyclerview/widget/OooO$OooO0O0;->OooO00o(II)Z

    move-result v0

    const/4 v1, 0x4

    if-eqz v0, :cond_0

    const/16 v0, 0x8

    goto :goto_2

    :cond_0
    const/4 v0, 0x4

    :goto_2
    iget-object v3, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0O0:[I

    shl-int/lit8 v4, v2, 0x4

    or-int/2addr v4, v0

    aput v4, v3, p1

    iget-object v3, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0OO:[I

    shl-int/2addr p1, v1

    or-int/2addr p1, v0

    aput p1, v3, v2

    return-void

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    invoke-virtual {v3}, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO0O0()I

    move-result v2

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    return-void
.end method

.method public OooO0o0(Lcom/ninja/engine/O0OOO;)V
    .locals 12
    .param p1    # Lcom/ninja/engine/O0OOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o0OO0oOo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/o0OO0oOo;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0OO0oOo;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0OO0oOo;-><init>(Lcom/ninja/engine/O0OOO;)V

    .line 11
    .line 12
    .line 13
    move-object p1, v0

    .line 14
    :goto_0
    iget v0, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0o0:I

    .line 15
    .line 16
    new-instance v1, Ljava/util/ArrayDeque;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/util/ArrayDeque;-><init>()V

    .line 19
    .line 20
    .line 21
    iget v2, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0o0:I

    .line 22
    .line 23
    iget v3, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0o:I

    .line 24
    .line 25
    iget-object v4, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO00o:Ljava/util/List;

    .line 26
    .line 27
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    const/4 v5, 0x1

    .line 32
    sub-int/2addr v4, v5

    .line 33
    :goto_1
    if-ltz v4, :cond_a

    .line 34
    .line 35
    iget-object v6, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO00o:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    check-cast v6, Landroidx/recyclerview/widget/OooO$OooO0Oo;

    .line 42
    .line 43
    invoke-virtual {v6}, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO00o()I

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    invoke-virtual {v6}, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO0O0()I

    .line 48
    .line 49
    .line 50
    move-result v8

    .line 51
    :cond_1
    :goto_2
    const/4 v9, 0x0

    .line 52
    if-le v2, v7, :cond_4

    .line 53
    .line 54
    add-int/lit8 v2, v2, -0x1

    .line 55
    .line 56
    iget-object v10, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0O0:[I

    .line 57
    .line 58
    aget v10, v10, v2

    .line 59
    .line 60
    and-int/lit8 v11, v10, 0xc

    .line 61
    .line 62
    if-eqz v11, :cond_3

    .line 63
    .line 64
    shr-int/lit8 v11, v10, 0x4

    .line 65
    .line 66
    invoke-static {v1, v11, v9}, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO(Ljava/util/Collection;IZ)Landroidx/recyclerview/widget/OooO$OooO0oO;

    .line 67
    .line 68
    .line 69
    move-result-object v9

    .line 70
    if-eqz v9, :cond_2

    .line 71
    .line 72
    iget v9, v9, Landroidx/recyclerview/widget/OooO$OooO0oO;->OooO0O0:I

    .line 73
    .line 74
    sub-int v9, v0, v9

    .line 75
    .line 76
    sub-int/2addr v9, v5

    .line 77
    invoke-virtual {p1, v2, v9}, Lcom/ninja/engine/o0OO0oOo;->OooO00o(II)V

    .line 78
    .line 79
    .line 80
    and-int/lit8 v10, v10, 0x4

    .line 81
    .line 82
    if-eqz v10, :cond_1

    .line 83
    .line 84
    iget-object v10, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/OooO$OooO0O0;

    .line 85
    .line 86
    invoke-virtual {v10, v2, v11}, Landroidx/recyclerview/widget/OooO$OooO0O0;->OooO0OO(II)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v10

    .line 90
    invoke-virtual {p1, v9, v5, v10}, Lcom/ninja/engine/o0OO0oOo;->OooO0Oo(IILjava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_2
    new-instance v9, Landroidx/recyclerview/widget/OooO$OooO0oO;

    .line 95
    .line 96
    sub-int v10, v0, v2

    .line 97
    .line 98
    sub-int/2addr v10, v5

    .line 99
    invoke-direct {v9, v2, v10, v5}, Landroidx/recyclerview/widget/OooO$OooO0oO;-><init>(IIZ)V

    .line 100
    .line 101
    .line 102
    invoke-interface {v1, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_3
    invoke-virtual {p1, v2, v5}, Lcom/ninja/engine/o0OO0oOo;->OooO0OO(II)V

    .line 107
    .line 108
    .line 109
    add-int/lit8 v0, v0, -0x1

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_4
    :goto_3
    if-le v3, v8, :cond_7

    .line 113
    .line 114
    add-int/lit8 v3, v3, -0x1

    .line 115
    .line 116
    iget-object v7, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0OO:[I

    .line 117
    .line 118
    aget v7, v7, v3

    .line 119
    .line 120
    and-int/lit8 v10, v7, 0xc

    .line 121
    .line 122
    if-eqz v10, :cond_6

    .line 123
    .line 124
    shr-int/lit8 v10, v7, 0x4

    .line 125
    .line 126
    invoke-static {v1, v10, v5}, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO(Ljava/util/Collection;IZ)Landroidx/recyclerview/widget/OooO$OooO0oO;

    .line 127
    .line 128
    .line 129
    move-result-object v11

    .line 130
    if-nez v11, :cond_5

    .line 131
    .line 132
    new-instance v7, Landroidx/recyclerview/widget/OooO$OooO0oO;

    .line 133
    .line 134
    sub-int v10, v0, v2

    .line 135
    .line 136
    invoke-direct {v7, v3, v10, v9}, Landroidx/recyclerview/widget/OooO$OooO0oO;-><init>(IIZ)V

    .line 137
    .line 138
    .line 139
    invoke-interface {v1, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_5
    iget v11, v11, Landroidx/recyclerview/widget/OooO$OooO0oO;->OooO0O0:I

    .line 144
    .line 145
    sub-int v11, v0, v11

    .line 146
    .line 147
    sub-int/2addr v11, v5

    .line 148
    invoke-virtual {p1, v11, v2}, Lcom/ninja/engine/o0OO0oOo;->OooO00o(II)V

    .line 149
    .line 150
    .line 151
    and-int/lit8 v7, v7, 0x4

    .line 152
    .line 153
    if-eqz v7, :cond_4

    .line 154
    .line 155
    iget-object v7, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/OooO$OooO0O0;

    .line 156
    .line 157
    invoke-virtual {v7, v10, v3}, Landroidx/recyclerview/widget/OooO$OooO0O0;->OooO0OO(II)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    invoke-virtual {p1, v2, v5, v7}, Lcom/ninja/engine/o0OO0oOo;->OooO0Oo(IILjava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    goto :goto_3

    .line 165
    :cond_6
    invoke-virtual {p1, v2, v5}, Lcom/ninja/engine/o0OO0oOo;->OooO0O0(II)V

    .line 166
    .line 167
    .line 168
    add-int/lit8 v0, v0, 0x1

    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_7
    iget v2, v6, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO00o:I

    .line 172
    .line 173
    iget v3, v6, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO0O0:I

    .line 174
    .line 175
    :goto_4
    iget v7, v6, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO0OO:I

    .line 176
    .line 177
    if-ge v9, v7, :cond_9

    .line 178
    .line 179
    iget-object v7, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0O0:[I

    .line 180
    .line 181
    aget v7, v7, v2

    .line 182
    .line 183
    and-int/lit8 v7, v7, 0xf

    .line 184
    .line 185
    const/4 v8, 0x2

    .line 186
    if-ne v7, v8, :cond_8

    .line 187
    .line 188
    iget-object v7, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/OooO$OooO0O0;

    .line 189
    .line 190
    invoke-virtual {v7, v2, v3}, Landroidx/recyclerview/widget/OooO$OooO0O0;->OooO0OO(II)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v7

    .line 194
    invoke-virtual {p1, v2, v5, v7}, Lcom/ninja/engine/o0OO0oOo;->OooO0Oo(IILjava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    :cond_8
    add-int/lit8 v2, v2, 0x1

    .line 198
    .line 199
    add-int/lit8 v3, v3, 0x1

    .line 200
    .line 201
    add-int/lit8 v9, v9, 0x1

    .line 202
    .line 203
    goto :goto_4

    .line 204
    :cond_9
    iget v2, v6, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO00o:I

    .line 205
    .line 206
    iget v3, v6, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO0O0:I

    .line 207
    .line 208
    add-int/lit8 v4, v4, -0x1

    .line 209
    .line 210
    goto/16 :goto_1

    .line 211
    .line 212
    :cond_a
    invoke-virtual {p1}, Lcom/ninja/engine/o0OO0oOo;->OooO0o0()V

    .line 213
    .line 214
    .line 215
    return-void
.end method

.method public final OooO0oO()V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO00o:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/OooO$OooO0Oo;

    const/4 v2, 0x0

    :goto_0
    iget v3, v1, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO0OO:I

    if-ge v2, v3, :cond_0

    iget v3, v1, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO00o:I

    add-int/2addr v3, v2

    iget v4, v1, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO0O0:I

    add-int/2addr v4, v2

    iget-object v5, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/OooO$OooO0O0;

    invoke-virtual {v5, v3, v4}, Landroidx/recyclerview/widget/OooO$OooO0O0;->OooO00o(II)Z

    move-result v5

    if-eqz v5, :cond_1

    const/4 v5, 0x1

    goto :goto_1

    :cond_1
    const/4 v5, 0x2

    :goto_1
    iget-object v6, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0O0:[I

    shl-int/lit8 v7, v4, 0x4

    or-int/2addr v7, v5

    aput v7, v6, v3

    iget-object v6, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0OO:[I

    shl-int/lit8 v3, v3, 0x4

    or-int/2addr v3, v5

    aput v3, v6, v4

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    iget-boolean v0, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0oO:Z

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0oo()V

    :cond_3
    return-void
.end method

.method public final OooO0oo()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO00o:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/OooO$OooO0Oo;

    :goto_1
    iget v3, v2, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO00o:I

    if-ge v1, v3, :cond_1

    iget-object v3, p0, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0O0:[I

    aget v3, v3, v1

    if-nez v3, :cond_0

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/OooO$OooO0o0;->OooO0o(I)V

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO00o()I

    move-result v1

    goto :goto_0

    :cond_2
    return-void
.end method
