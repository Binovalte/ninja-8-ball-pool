.class public final Lcom/ninja/engine/o0OO0000;
.super Ljava/util/AbstractMap;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0OO0000$OooO0O0;,
        Lcom/ninja/engine/o0OO0000$OooO00o;,
        Lcom/ninja/engine/o0OO0000$OooO0o;,
        Lcom/ninja/engine/o0OO0000$OooO0Oo;,
        Lcom/ninja/engine/o0OO0000$OooO0o0;,
        Lcom/ninja/engine/o0OO0000$OooO0oO;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/AbstractMap<",
        "TK;TV;>;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field public static final OooOoOO:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Ljava/lang/Comparable;",
            ">;"
        }
    .end annotation
.end field

.field public static final synthetic OooOoo0:Z


# instance fields
.field public OooOOoo:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "-TK;>;"
        }
    .end annotation
.end field

.field public OooOo:I

.field public final OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OO0000$OooO0oO<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public OooOo00:[Lcom/ninja/engine/o0OO0000$OooO0oO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lcom/ninja/engine/o0OO0000$OooO0oO<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public OooOo0O:I

.field public OooOo0o:I

.field public OooOoO:Lcom/ninja/engine/o0OO0000$OooO0O0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OO0000<",
            "TK;TV;>.OooO0O0;"
        }
    .end annotation
.end field

.field public OooOoO0:Lcom/ninja/engine/o0OO0000$OooO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OO0000<",
            "TK;TV;>.OooO00o;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o0OO0000$OooO0OO;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/o0OO0000$OooO0OO;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/o0OO0000;->OooOoOO:Ljava/util/Comparator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/o0OO0000;->OooOoOO:Ljava/util/Comparator;

    invoke-direct {p0, v0}, Lcom/ninja/engine/o0OO0000;-><init>(Ljava/util/Comparator;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/Comparator;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TK;>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/util/AbstractMap;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/o0OO0000;->OooOo0O:I

    iput v0, p0, Lcom/ninja/engine/o0OO0000;->OooOo0o:I

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, Lcom/ninja/engine/o0OO0000;->OooOoOO:Ljava/util/Comparator;

    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/o0OO0000;->OooOOoo:Ljava/util/Comparator;

    new-instance p1, Lcom/ninja/engine/o0OO0000$OooO0oO;

    invoke-direct {p1}, Lcom/ninja/engine/o0OO0000$OooO0oO;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o0OO0000;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    const/16 p1, 0x10

    new-array p1, p1, [Lcom/ninja/engine/o0OO0000$OooO0oO;

    iput-object p1, p0, Lcom/ninja/engine/o0OO0000;->OooOo00:[Lcom/ninja/engine/o0OO0000$OooO0oO;

    array-length v0, p1

    div-int/lit8 v0, v0, 0x2

    array-length p1, p1

    div-int/lit8 p1, p1, 0x4

    add-int/2addr v0, p1

    iput v0, p0, Lcom/ninja/engine/o0OO0000;->OooOo:I

    return-void
.end method

.method public static OooO0O0([Lcom/ninja/engine/o0OO0000$OooO0oO;)[Lcom/ninja/engine/o0OO0000$OooO0oO;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">([",
            "Lcom/ninja/engine/o0OO0000$OooO0oO<",
            "TK;TV;>;)[",
            "Lcom/ninja/engine/o0OO0000$OooO0oO<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    array-length v0, p0

    .line 2
    mul-int/lit8 v1, v0, 0x2

    .line 3
    .line 4
    new-array v1, v1, [Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 5
    .line 6
    new-instance v2, Lcom/ninja/engine/o0OO0000$OooO0o0;

    .line 7
    .line 8
    invoke-direct {v2}, Lcom/ninja/engine/o0OO0000$OooO0o0;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v3, Lcom/ninja/engine/o0OO0000$OooO0Oo;

    .line 12
    .line 13
    invoke-direct {v3}, Lcom/ninja/engine/o0OO0000$OooO0Oo;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v4, Lcom/ninja/engine/o0OO0000$OooO0Oo;

    .line 17
    .line 18
    invoke-direct {v4}, Lcom/ninja/engine/o0OO0000$OooO0Oo;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    const/4 v6, 0x0

    .line 23
    :goto_0
    if-ge v6, v0, :cond_7

    .line 24
    .line 25
    aget-object v7, p0, v6

    .line 26
    .line 27
    if-nez v7, :cond_0

    .line 28
    .line 29
    goto :goto_4

    .line 30
    :cond_0
    invoke-virtual {v2, v7}, Lcom/ninja/engine/o0OO0000$OooO0o0;->OooO0O0(Lcom/ninja/engine/o0OO0000$OooO0oO;)V

    .line 31
    .line 32
    .line 33
    const/4 v8, 0x0

    .line 34
    const/4 v9, 0x0

    .line 35
    :goto_1
    invoke-virtual {v2}, Lcom/ninja/engine/o0OO0000$OooO0o0;->OooO00o()Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 36
    .line 37
    .line 38
    move-result-object v10

    .line 39
    if-eqz v10, :cond_2

    .line 40
    .line 41
    iget v10, v10, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoO0:I

    .line 42
    .line 43
    and-int/2addr v10, v0

    .line 44
    if-nez v10, :cond_1

    .line 45
    .line 46
    add-int/lit8 v8, v8, 0x1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    add-int/lit8 v9, v9, 0x1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-virtual {v3, v8}, Lcom/ninja/engine/o0OO0000$OooO0Oo;->OooO0O0(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, v9}, Lcom/ninja/engine/o0OO0000$OooO0Oo;->OooO0O0(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2, v7}, Lcom/ninja/engine/o0OO0000$OooO0o0;->OooO0O0(Lcom/ninja/engine/o0OO0000$OooO0oO;)V

    .line 59
    .line 60
    .line 61
    :goto_2
    invoke-virtual {v2}, Lcom/ninja/engine/o0OO0000$OooO0o0;->OooO00o()Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    if-eqz v7, :cond_4

    .line 66
    .line 67
    iget v10, v7, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoO0:I

    .line 68
    .line 69
    and-int/2addr v10, v0

    .line 70
    if-nez v10, :cond_3

    .line 71
    .line 72
    invoke-virtual {v3, v7}, Lcom/ninja/engine/o0OO0000$OooO0Oo;->OooO00o(Lcom/ninja/engine/o0OO0000$OooO0oO;)V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    invoke-virtual {v4, v7}, Lcom/ninja/engine/o0OO0000$OooO0Oo;->OooO00o(Lcom/ninja/engine/o0OO0000$OooO0oO;)V

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_4
    const/4 v7, 0x0

    .line 81
    if-lez v8, :cond_5

    .line 82
    .line 83
    invoke-virtual {v3}, Lcom/ninja/engine/o0OO0000$OooO0Oo;->OooO0OO()Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    goto :goto_3

    .line 88
    :cond_5
    move-object v8, v7

    .line 89
    :goto_3
    aput-object v8, v1, v6

    .line 90
    .line 91
    add-int v8, v6, v0

    .line 92
    .line 93
    if-lez v9, :cond_6

    .line 94
    .line 95
    invoke-virtual {v4}, Lcom/ninja/engine/o0OO0000$OooO0Oo;->OooO0OO()Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    :cond_6
    aput-object v7, v1, v8

    .line 100
    .line 101
    :goto_4
    add-int/lit8 v6, v6, 0x1

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_7
    return-object v1
.end method

.method public static OooOOOO(I)I
    .locals 2

    .line 1
    ushr-int/lit8 v0, p0, 0x14

    .line 2
    .line 3
    ushr-int/lit8 v1, p0, 0xc

    .line 4
    .line 5
    xor-int/2addr v0, v1

    .line 6
    xor-int/2addr p0, v0

    .line 7
    ushr-int/lit8 v0, p0, 0x7

    .line 8
    .line 9
    xor-int/2addr v0, p0

    .line 10
    ushr-int/lit8 p0, p0, 0x4

    .line 11
    .line 12
    xor-int/2addr p0, v0

    .line 13
    return p0
.end method


# virtual methods
.method public final OooO(Lcom/ninja/engine/o0OO0000$OooO0oO;Z)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0OO0000$OooO0oO<",
            "TK;TV;>;Z)V"
        }
    .end annotation

    .line 1
    :goto_0
    if-eqz p1, :cond_e

    .line 2
    .line 3
    iget-object v0, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 4
    .line 5
    iget-object v1, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget v3, v0, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    const/4 v3, 0x0

    .line 14
    :goto_1
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget v4, v1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_1
    const/4 v4, 0x0

    .line 20
    :goto_2
    sub-int v5, v3, v4

    .line 21
    .line 22
    const/4 v6, -0x2

    .line 23
    if-ne v5, v6, :cond_6

    .line 24
    .line 25
    iget-object v0, v1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 26
    .line 27
    iget-object v3, v1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 28
    .line 29
    if-eqz v3, :cond_2

    .line 30
    .line 31
    iget v3, v3, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 32
    .line 33
    goto :goto_3

    .line 34
    :cond_2
    const/4 v3, 0x0

    .line 35
    :goto_3
    if-eqz v0, :cond_3

    .line 36
    .line 37
    iget v2, v0, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 38
    .line 39
    :cond_3
    sub-int/2addr v2, v3

    .line 40
    const/4 v0, -0x1

    .line 41
    if-eq v2, v0, :cond_5

    .line 42
    .line 43
    if-nez v2, :cond_4

    .line 44
    .line 45
    if-nez p2, :cond_4

    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_4
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o0OO0000;->OooOOO(Lcom/ninja/engine/o0OO0000$OooO0oO;)V

    .line 49
    .line 50
    .line 51
    :cond_5
    :goto_4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO0000;->OooOOO0(Lcom/ninja/engine/o0OO0000$OooO0oO;)V

    .line 52
    .line 53
    .line 54
    if-eqz p2, :cond_d

    .line 55
    .line 56
    goto :goto_7

    .line 57
    :cond_6
    const/4 v1, 0x2

    .line 58
    const/4 v6, 0x1

    .line 59
    if-ne v5, v1, :cond_b

    .line 60
    .line 61
    iget-object v1, v0, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 62
    .line 63
    iget-object v3, v0, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 64
    .line 65
    if-eqz v3, :cond_7

    .line 66
    .line 67
    iget v3, v3, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 68
    .line 69
    goto :goto_5

    .line 70
    :cond_7
    const/4 v3, 0x0

    .line 71
    :goto_5
    if-eqz v1, :cond_8

    .line 72
    .line 73
    iget v2, v1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 74
    .line 75
    :cond_8
    sub-int/2addr v2, v3

    .line 76
    if-eq v2, v6, :cond_a

    .line 77
    .line 78
    if-nez v2, :cond_9

    .line 79
    .line 80
    if-nez p2, :cond_9

    .line 81
    .line 82
    goto :goto_6

    .line 83
    :cond_9
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0OO0000;->OooOOO0(Lcom/ninja/engine/o0OO0000$OooO0oO;)V

    .line 84
    .line 85
    .line 86
    :cond_a
    :goto_6
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO0000;->OooOOO(Lcom/ninja/engine/o0OO0000$OooO0oO;)V

    .line 87
    .line 88
    .line 89
    if-eqz p2, :cond_d

    .line 90
    .line 91
    goto :goto_7

    .line 92
    :cond_b
    if-nez v5, :cond_c

    .line 93
    .line 94
    add-int/lit8 v3, v3, 0x1

    .line 95
    .line 96
    iput v3, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 97
    .line 98
    if-eqz p2, :cond_d

    .line 99
    .line 100
    goto :goto_7

    .line 101
    :cond_c
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    add-int/2addr v0, v6

    .line 106
    iput v0, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 107
    .line 108
    if-nez p2, :cond_d

    .line 109
    .line 110
    goto :goto_7

    .line 111
    :cond_d
    iget-object p1, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOOoo:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_e
    :goto_7
    return-void
.end method

.method public final OooO00o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO0000;->OooOo00:[Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/o0OO0000;->OooO0O0([Lcom/ninja/engine/o0OO0000$OooO0oO;)[Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/ninja/engine/o0OO0000;->OooOo00:[Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 8
    .line 9
    array-length v1, v0

    .line 10
    div-int/lit8 v1, v1, 0x2

    .line 11
    .line 12
    array-length v0, v0

    .line 13
    div-int/lit8 v0, v0, 0x4

    .line 14
    .line 15
    add-int/2addr v1, v0

    .line 16
    iput v1, p0, Lcom/ninja/engine/o0OO0000;->OooOo:I

    .line 17
    .line 18
    return-void
.end method

.method public final OooO0OO(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    if-eq p1, p2, :cond_1

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 15
    :goto_1
    return p1
.end method

.method public OooO0o0(Ljava/lang/Object;Z)Lcom/ninja/engine/o0OO0000$OooO0oO;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;Z)",
            "Lcom/ninja/engine/o0OO0000$OooO0oO<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO0000;->OooOOoo:Ljava/util/Comparator;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/o0OO0000;->OooOo00:[Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-static {v2}, Lcom/ninja/engine/o0OO0000;->OooOOOO(I)I

    .line 10
    .line 11
    .line 12
    move-result v6

    .line 13
    array-length v2, v1

    .line 14
    const/4 v9, 0x1

    .line 15
    sub-int/2addr v2, v9

    .line 16
    and-int/2addr v2, v6

    .line 17
    aget-object v3, v1, v2

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    if-eqz v3, :cond_5

    .line 21
    .line 22
    sget-object v5, Lcom/ninja/engine/o0OO0000;->OooOoOO:Ljava/util/Comparator;

    .line 23
    .line 24
    if-ne v0, v5, :cond_0

    .line 25
    .line 26
    move-object v5, p1

    .line 27
    check-cast v5, Ljava/lang/Comparable;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move-object v5, v4

    .line 31
    :goto_0
    iget-object v7, v3, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo:Ljava/lang/Object;

    .line 32
    .line 33
    if-eqz v5, :cond_1

    .line 34
    .line 35
    invoke-interface {v5, v7}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-interface {v0, p1, v7}, Ljava/util/Comparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    :goto_1
    if-nez v7, :cond_2

    .line 45
    .line 46
    return-object v3

    .line 47
    :cond_2
    if-gez v7, :cond_3

    .line 48
    .line 49
    iget-object v8, v3, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_3
    iget-object v8, v3, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 53
    .line 54
    :goto_2
    if-nez v8, :cond_4

    .line 55
    .line 56
    move-object v10, v3

    .line 57
    move v11, v7

    .line 58
    goto :goto_3

    .line 59
    :cond_4
    move-object v3, v8

    .line 60
    goto :goto_0

    .line 61
    :cond_5
    const/4 v7, 0x0

    .line 62
    move-object v10, v3

    .line 63
    const/4 v11, 0x0

    .line 64
    :goto_3
    if-nez p2, :cond_6

    .line 65
    .line 66
    return-object v4

    .line 67
    :cond_6
    iget-object v7, p0, Lcom/ninja/engine/o0OO0000;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 68
    .line 69
    if-nez v10, :cond_9

    .line 70
    .line 71
    sget-object p2, Lcom/ninja/engine/o0OO0000;->OooOoOO:Ljava/util/Comparator;

    .line 72
    .line 73
    if-ne v0, p2, :cond_8

    .line 74
    .line 75
    instance-of p2, p1, Ljava/lang/Comparable;

    .line 76
    .line 77
    if-eqz p2, :cond_7

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_7
    new-instance p2, Ljava/lang/ClassCastException;

    .line 81
    .line 82
    new-instance v0, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string p1, " is not Comparable"

    .line 99
    .line 100
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-direct {p2, p1}, Ljava/lang/ClassCastException;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw p2

    .line 111
    :cond_8
    :goto_4
    new-instance p2, Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 112
    .line 113
    iget-object v8, v7, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0o:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 114
    .line 115
    move-object v3, p2

    .line 116
    move-object v4, v10

    .line 117
    move-object v5, p1

    .line 118
    invoke-direct/range {v3 .. v8}, Lcom/ninja/engine/o0OO0000$OooO0oO;-><init>(Lcom/ninja/engine/o0OO0000$OooO0oO;Ljava/lang/Object;ILcom/ninja/engine/o0OO0000$OooO0oO;Lcom/ninja/engine/o0OO0000$OooO0oO;)V

    .line 119
    .line 120
    .line 121
    aput-object p2, v1, v2

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_9
    new-instance p2, Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 125
    .line 126
    iget-object v8, v7, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0o:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 127
    .line 128
    move-object v3, p2

    .line 129
    move-object v4, v10

    .line 130
    move-object v5, p1

    .line 131
    invoke-direct/range {v3 .. v8}, Lcom/ninja/engine/o0OO0000$OooO0oO;-><init>(Lcom/ninja/engine/o0OO0000$OooO0oO;Ljava/lang/Object;ILcom/ninja/engine/o0OO0000$OooO0oO;Lcom/ninja/engine/o0OO0000$OooO0oO;)V

    .line 132
    .line 133
    .line 134
    if-gez v11, :cond_a

    .line 135
    .line 136
    iput-object p2, v10, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 137
    .line 138
    goto :goto_5

    .line 139
    :cond_a
    iput-object p2, v10, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 140
    .line 141
    :goto_5
    invoke-virtual {p0, v10, v9}, Lcom/ninja/engine/o0OO0000;->OooO(Lcom/ninja/engine/o0OO0000$OooO0oO;Z)V

    .line 142
    .line 143
    .line 144
    :goto_6
    iget p1, p0, Lcom/ninja/engine/o0OO0000;->OooOo0O:I

    .line 145
    .line 146
    add-int/lit8 v0, p1, 0x1

    .line 147
    .line 148
    iput v0, p0, Lcom/ninja/engine/o0OO0000;->OooOo0O:I

    .line 149
    .line 150
    iget v0, p0, Lcom/ninja/engine/o0OO0000;->OooOo:I

    .line 151
    .line 152
    if-le p1, v0, :cond_b

    .line 153
    .line 154
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO0000;->OooO00o()V

    .line 155
    .line 156
    .line 157
    :cond_b
    iget p1, p0, Lcom/ninja/engine/o0OO0000;->OooOo0o:I

    .line 158
    .line 159
    add-int/2addr p1, v9

    .line 160
    iput p1, p0, Lcom/ninja/engine/o0OO0000;->OooOo0o:I

    .line 161
    .line 162
    return-object p2
.end method

.method public OooO0oO(Ljava/util/Map$Entry;)Lcom/ninja/engine/o0OO0000$OooO0oO;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "**>;)",
            "Lcom/ninja/engine/o0OO0000$OooO0oO<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0OO0000;->OooO0oo(Ljava/lang/Object;)Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v1, v0, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoO:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, v1, p1}, Lcom/ninja/engine/o0OO0000;->OooO0OO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    return-object v0
.end method

.method public OooO0oo(Ljava/lang/Object;)Lcom/ninja/engine/o0OO0000$OooO0oO;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/ninja/engine/o0OO0000$OooO0oO<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    invoke-virtual {p0, p1, v1}, Lcom/ninja/engine/o0OO0000;->OooO0o0(Ljava/lang/Object;Z)Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    nop

    .line 10
    :catch_0
    :cond_0
    return-object v0
.end method

.method public OooOO0(Lcom/ninja/engine/o0OO0000$OooO0oO;Z)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0OO0000$OooO0oO<",
            "TK;TV;>;Z)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0o:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 5
    .line 6
    iget-object v1, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0O:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 7
    .line 8
    iput-object v1, p2, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0O:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 9
    .line 10
    iget-object v1, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0O:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 11
    .line 12
    iput-object p2, v1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0o:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 13
    .line 14
    iput-object v0, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0o:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 15
    .line 16
    iput-object v0, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0O:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 17
    .line 18
    :cond_0
    iget-object p2, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 19
    .line 20
    iget-object v1, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 21
    .line 22
    iget-object v2, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOOoo:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    if-eqz p2, :cond_4

    .line 26
    .line 27
    if-eqz v1, :cond_4

    .line 28
    .line 29
    iget v2, p2, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 30
    .line 31
    iget v4, v1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 32
    .line 33
    if-le v2, v4, :cond_1

    .line 34
    .line 35
    invoke-virtual {p2}, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooO0O0()Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {v1}, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooO00o()Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    :goto_0
    invoke-virtual {p0, p2, v3}, Lcom/ninja/engine/o0OO0000;->OooOO0(Lcom/ninja/engine/o0OO0000$OooO0oO;Z)V

    .line 45
    .line 46
    .line 47
    iget-object v1, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 48
    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    iget v2, v1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 52
    .line 53
    iput-object v1, p2, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 54
    .line 55
    iput-object p2, v1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOOoo:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 56
    .line 57
    iput-object v0, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    const/4 v2, 0x0

    .line 61
    :goto_1
    iget-object v1, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 62
    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    iget v3, v1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 66
    .line 67
    iput-object v1, p2, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 68
    .line 69
    iput-object p2, v1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOOoo:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 70
    .line 71
    iput-object v0, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 72
    .line 73
    :cond_3
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    add-int/lit8 v0, v0, 0x1

    .line 78
    .line 79
    iput v0, p2, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 80
    .line 81
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0OO0000;->OooOO0o(Lcom/ninja/engine/o0OO0000$OooO0oO;Lcom/ninja/engine/o0OO0000$OooO0oO;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_4
    if-eqz p2, :cond_5

    .line 86
    .line 87
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0OO0000;->OooOO0o(Lcom/ninja/engine/o0OO0000$OooO0oO;Lcom/ninja/engine/o0OO0000$OooO0oO;)V

    .line 88
    .line 89
    .line 90
    iput-object v0, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_5
    if-eqz v1, :cond_6

    .line 94
    .line 95
    invoke-virtual {p0, p1, v1}, Lcom/ninja/engine/o0OO0000;->OooOO0o(Lcom/ninja/engine/o0OO0000$OooO0oO;Lcom/ninja/engine/o0OO0000$OooO0oO;)V

    .line 96
    .line 97
    .line 98
    iput-object v0, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_6
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/o0OO0000;->OooOO0o(Lcom/ninja/engine/o0OO0000$OooO0oO;Lcom/ninja/engine/o0OO0000$OooO0oO;)V

    .line 102
    .line 103
    .line 104
    :goto_2
    invoke-virtual {p0, v2, v3}, Lcom/ninja/engine/o0OO0000;->OooO(Lcom/ninja/engine/o0OO0000$OooO0oO;Z)V

    .line 105
    .line 106
    .line 107
    iget p1, p0, Lcom/ninja/engine/o0OO0000;->OooOo0O:I

    .line 108
    .line 109
    add-int/lit8 p1, p1, -0x1

    .line 110
    .line 111
    iput p1, p0, Lcom/ninja/engine/o0OO0000;->OooOo0O:I

    .line 112
    .line 113
    iget p1, p0, Lcom/ninja/engine/o0OO0000;->OooOo0o:I

    .line 114
    .line 115
    add-int/lit8 p1, p1, 0x1

    .line 116
    .line 117
    iput p1, p0, Lcom/ninja/engine/o0OO0000;->OooOo0o:I

    .line 118
    .line 119
    return-void
.end method

.method public OooOO0O(Ljava/lang/Object;)Lcom/ninja/engine/o0OO0000$OooO0oO;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/ninja/engine/o0OO0000$OooO0oO<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO0000;->OooO0oo(Ljava/lang/Object;)Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/o0OO0000;->OooOO0(Lcom/ninja/engine/o0OO0000$OooO0oO;Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-object p1
.end method

.method public final OooOO0o(Lcom/ninja/engine/o0OO0000$OooO0oO;Lcom/ninja/engine/o0OO0000$OooO0oO;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0OO0000$OooO0oO<",
            "TK;TV;>;",
            "Lcom/ninja/engine/o0OO0000$OooO0oO<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOOoo:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOOoo:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    iput-object v0, p2, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOOoo:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 9
    .line 10
    :cond_0
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget-object v1, v0, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 13
    .line 14
    if-ne v1, p1, :cond_1

    .line 15
    .line 16
    iput-object p2, v0, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    iput-object p2, v0, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    iget p1, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoO0:I

    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/o0OO0000;->OooOo00:[Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 25
    .line 26
    array-length v1, v0

    .line 27
    add-int/lit8 v1, v1, -0x1

    .line 28
    .line 29
    and-int/2addr p1, v1

    .line 30
    aput-object p2, v0, p1

    .line 31
    .line 32
    :goto_0
    return-void
.end method

.method public final OooOOO(Lcom/ninja/engine/o0OO0000$OooO0oO;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0OO0000$OooO0oO<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 2
    .line 3
    iget-object v1, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 6
    .line 7
    iget-object v3, v0, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 8
    .line 9
    iput-object v3, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    iput-object p1, v3, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOOoo:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/o0OO0000;->OooOO0o(Lcom/ninja/engine/o0OO0000$OooO0oO;Lcom/ninja/engine/o0OO0000$OooO0oO;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, v0, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 19
    .line 20
    iput-object v0, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOOoo:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    iget v1, v1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v1, 0x0

    .line 29
    :goto_0
    if-eqz v3, :cond_2

    .line 30
    .line 31
    iget v3, v3, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    const/4 v3, 0x0

    .line 35
    :goto_1
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    add-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    iput v1, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 42
    .line 43
    if-eqz v2, :cond_3

    .line 44
    .line 45
    iget v4, v2, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 46
    .line 47
    :cond_3
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    add-int/lit8 p1, p1, 0x1

    .line 52
    .line 53
    iput p1, v0, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 54
    .line 55
    return-void
.end method

.method public final OooOOO0(Lcom/ninja/engine/o0OO0000$OooO0oO;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0OO0000$OooO0oO<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 2
    .line 3
    iget-object v1, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 4
    .line 5
    iget-object v2, v1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 6
    .line 7
    iget-object v3, v1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 8
    .line 9
    iput-object v2, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    iput-object p1, v2, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOOoo:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0, p1, v1}, Lcom/ninja/engine/o0OO0000;->OooOO0o(Lcom/ninja/engine/o0OO0000$OooO0oO;Lcom/ninja/engine/o0OO0000$OooO0oO;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, v1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo00:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 19
    .line 20
    iput-object v1, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOOoo:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget v0, v0, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v0, 0x0

    .line 29
    :goto_0
    if-eqz v2, :cond_2

    .line 30
    .line 31
    iget v2, v2, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    const/4 v2, 0x0

    .line 35
    :goto_1
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    add-int/lit8 v0, v0, 0x1

    .line 40
    .line 41
    iput v0, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 42
    .line 43
    if-eqz v3, :cond_3

    .line 44
    .line 45
    iget v4, v3, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 46
    .line 47
    :cond_3
    invoke-static {v0, v4}, Ljava/lang/Math;->max(II)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    add-int/lit8 p1, p1, 0x1

    .line 52
    .line 53
    iput p1, v1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoOO:I

    .line 54
    .line 55
    return-void
.end method

.method public final OooOOOo()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/ObjectStreamException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public clear()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO0000;->OooOo00:[Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/ninja/engine/o0OO0000;->OooOo0O:I

    .line 9
    .line 10
    iget v0, p0, Lcom/ninja/engine/o0OO0000;->OooOo0o:I

    .line 11
    .line 12
    add-int/lit8 v0, v0, 0x1

    .line 13
    .line 14
    iput v0, p0, Lcom/ninja/engine/o0OO0000;->OooOo0o:I

    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/o0OO0000;->OooOo0:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 17
    .line 18
    iget-object v2, v0, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0O:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 19
    .line 20
    :goto_0
    if-eq v2, v0, :cond_0

    .line 21
    .line 22
    iget-object v3, v2, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0O:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 23
    .line 24
    iput-object v1, v2, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0o:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 25
    .line 26
    iput-object v1, v2, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0O:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 27
    .line 28
    move-object v2, v3

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iput-object v0, v0, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0o:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 31
    .line 32
    iput-object v0, v0, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOo0O:Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 33
    .line 34
    return-void
.end method

.method public containsKey(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO0000;->OooO0oo(Ljava/lang/Object;)Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    return p1
.end method

.method public entrySet()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO0000;->OooOoO0:Lcom/ninja/engine/o0OO0000$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0OO0000$OooO00o;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0OO0000$OooO00o;-><init>(Lcom/ninja/engine/o0OO0000;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/ninja/engine/o0OO0000;->OooOoO0:Lcom/ninja/engine/o0OO0000$OooO00o;

    .line 12
    .line 13
    :goto_0
    return-object v0
.end method

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO0000;->OooO0oo(Ljava/lang/Object;)Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoO:Ljava/lang/Object;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return-object p1
.end method

.method public keySet()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "TK;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO0000;->OooOoO:Lcom/ninja/engine/o0OO0000$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0OO0000$OooO0O0;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0OO0000$OooO0O0;-><init>(Lcom/ninja/engine/o0OO0000;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/ninja/engine/o0OO0000;->OooOoO:Lcom/ninja/engine/o0OO0000$OooO0O0;

    .line 12
    .line 13
    :goto_0
    return-object v0
.end method

.method public put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/o0OO0000;->OooO0o0(Ljava/lang/Object;Z)Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoO:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p2, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoO:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 14
    .line 15
    const-string p2, "key == null"

    .line 16
    .line 17
    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO0000;->OooOO0O(Ljava/lang/Object;)Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, Lcom/ninja/engine/o0OO0000$OooO0oO;->OooOoO:Ljava/lang/Object;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return-object p1
.end method

.method public size()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0OO0000;->OooOo0O:I

    .line 2
    .line 3
    return v0
.end method
