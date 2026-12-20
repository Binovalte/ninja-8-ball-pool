.class public Lcom/ninja/engine/o0OoO00O;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0OoO00O$OooO0Oo;,
        Lcom/ninja/engine/o0OoO00O$OooO0OO;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final OooOOoo:Ljava/lang/String; = "AsyncListUtil"

.field public static final OooOo00:Z = false


# instance fields
.field public final OooO:[I

.field public final OooO00o:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooO0O0:I

.field public final OooO0OO:Lcom/ninja/engine/o0OoO00O$OooO0OO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OoO00O$OooO0OO<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooO0Oo:Lcom/ninja/engine/o0OoO00O$OooO0Oo;

.field public final OooO0o:Lcom/ninja/engine/iz$OooO0O0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/iz$OooO0O0<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooO0o0:Lcom/ninja/engine/uz;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/uz<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooO0oO:Lcom/ninja/engine/iz$OooO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/iz$OooO00o<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooO0oo:[I

.field public final OooOO0:[I

.field public OooOO0O:Z

.field public OooOO0o:I

.field public OooOOO:I

.field public OooOOO0:I

.field public OooOOOO:I

.field public final OooOOOo:Landroid/util/SparseIntArray;

.field public final OooOOo:Lcom/ninja/engine/iz$OooO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/iz$OooO00o<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooOOo0:Lcom/ninja/engine/iz$OooO0O0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/iz$OooO0O0<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Class;ILcom/ninja/engine/o0OoO00O$OooO0OO;Lcom/ninja/engine/o0OoO00O$OooO0Oo;)V
    .locals 2
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o0OoO00O$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/o0OoO00O$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;I",
            "Lcom/ninja/engine/o0OoO00O$OooO0OO<",
            "TT;>;",
            "Lcom/ninja/engine/o0OoO00O$OooO0Oo;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    new-array v1, v0, [I

    .line 6
    .line 7
    iput-object v1, p0, Lcom/ninja/engine/o0OoO00O;->OooO0oo:[I

    .line 8
    .line 9
    new-array v1, v0, [I

    .line 10
    .line 11
    iput-object v1, p0, Lcom/ninja/engine/o0OoO00O;->OooO:[I

    .line 12
    .line 13
    new-array v0, v0, [I

    .line 14
    .line 15
    iput-object v0, p0, Lcom/ninja/engine/o0OoO00O;->OooOO0:[I

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput v0, p0, Lcom/ninja/engine/o0OoO00O;->OooOO0o:I

    .line 19
    .line 20
    iput v0, p0, Lcom/ninja/engine/o0OoO00O;->OooOOO0:I

    .line 21
    .line 22
    iput v0, p0, Lcom/ninja/engine/o0OoO00O;->OooOOO:I

    .line 23
    .line 24
    iput v0, p0, Lcom/ninja/engine/o0OoO00O;->OooOOOO:I

    .line 25
    .line 26
    new-instance v0, Landroid/util/SparseIntArray;

    .line 27
    .line 28
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/ninja/engine/o0OoO00O;->OooOOOo:Landroid/util/SparseIntArray;

    .line 32
    .line 33
    new-instance v0, Lcom/ninja/engine/o0OoO00O$OooO00o;

    .line 34
    .line 35
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0OoO00O$OooO00o;-><init>(Lcom/ninja/engine/o0OoO00O;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/ninja/engine/o0OoO00O;->OooOOo0:Lcom/ninja/engine/iz$OooO0O0;

    .line 39
    .line 40
    new-instance v1, Lcom/ninja/engine/o0OoO00O$OooO0O0;

    .line 41
    .line 42
    invoke-direct {v1, p0}, Lcom/ninja/engine/o0OoO00O$OooO0O0;-><init>(Lcom/ninja/engine/o0OoO00O;)V

    .line 43
    .line 44
    .line 45
    iput-object v1, p0, Lcom/ninja/engine/o0OoO00O;->OooOOo:Lcom/ninja/engine/iz$OooO00o;

    .line 46
    .line 47
    iput-object p1, p0, Lcom/ninja/engine/o0OoO00O;->OooO00o:Ljava/lang/Class;

    .line 48
    .line 49
    iput p2, p0, Lcom/ninja/engine/o0OoO00O;->OooO0O0:I

    .line 50
    .line 51
    iput-object p3, p0, Lcom/ninja/engine/o0OoO00O;->OooO0OO:Lcom/ninja/engine/o0OoO00O$OooO0OO;

    .line 52
    .line 53
    iput-object p4, p0, Lcom/ninja/engine/o0OoO00O;->OooO0Oo:Lcom/ninja/engine/o0OoO00O$OooO0Oo;

    .line 54
    .line 55
    new-instance p1, Lcom/ninja/engine/uz;

    .line 56
    .line 57
    invoke-direct {p1, p2}, Lcom/ninja/engine/uz;-><init>(I)V

    .line 58
    .line 59
    .line 60
    iput-object p1, p0, Lcom/ninja/engine/o0OoO00O;->OooO0o0:Lcom/ninja/engine/uz;

    .line 61
    .line 62
    new-instance p1, Lcom/ninja/engine/r6;

    .line 63
    .line 64
    invoke-direct {p1}, Lcom/ninja/engine/r6;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1, v0}, Lcom/ninja/engine/iz;->OooO00o(Lcom/ninja/engine/iz$OooO0O0;)Lcom/ninja/engine/iz$OooO0O0;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    iput-object p2, p0, Lcom/ninja/engine/o0OoO00O;->OooO0o:Lcom/ninja/engine/iz$OooO0O0;

    .line 72
    .line 73
    invoke-interface {p1, v1}, Lcom/ninja/engine/iz;->OooO0O0(Lcom/ninja/engine/iz$OooO00o;)Lcom/ninja/engine/iz$OooO00o;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    iput-object p1, p0, Lcom/ninja/engine/o0OoO00O;->OooO0oO:Lcom/ninja/engine/iz$OooO00o;

    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/ninja/engine/o0OoO00O;->OooO0o()V

    .line 80
    .line 81
    .line 82
    return-void
.end method


# virtual methods
.method public OooO00o(I)Ljava/lang/Object;
    .locals 3
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget v0, p0, Lcom/ninja/engine/o0OoO00O;->OooOOO0:I

    .line 4
    .line 5
    if-ge p1, v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O;->OooO0o0:Lcom/ninja/engine/uz;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/ninja/engine/uz;->OooO0Oo(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/ninja/engine/o0OoO00O;->OooO0OO()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    iget-object v1, p0, Lcom/ninja/engine/o0OoO00O;->OooOOOo:Landroid/util/SparseIntArray;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-virtual {v1, p1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-object v0

    .line 28
    :cond_1
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 29
    .line 30
    new-instance v1, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string p1, " is not within 0 and "

    .line 39
    .line 40
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget p1, p0, Lcom/ninja/engine/o0OoO00O;->OooOOO0:I

    .line 44
    .line 45
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v0
.end method

.method public OooO0O0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0OoO00O;->OooOOO0:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0OO()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0OoO00O;->OooOOOO:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o0OoO00O;->OooOOO:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public varargs OooO0Oo(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "[MAIN] "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {p1, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public OooO0o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O;->OooOOOo:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseIntArray;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O;->OooO0oO:Lcom/ninja/engine/iz$OooO00o;

    .line 7
    .line 8
    iget v1, p0, Lcom/ninja/engine/o0OoO00O;->OooOOOO:I

    .line 9
    .line 10
    add-int/lit8 v1, v1, 0x1

    .line 11
    .line 12
    iput v1, p0, Lcom/ninja/engine/o0OoO00O;->OooOOOO:I

    .line 13
    .line 14
    invoke-interface {v0, v1}, Lcom/ninja/engine/iz$OooO00o;->OooO0Oo(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public OooO0o0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0OoO00O;->OooO0OO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o0OoO00O;->OooO0oO()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/ninja/engine/o0OoO00O;->OooOO0O:Z

    .line 13
    .line 14
    return-void
.end method

.method public OooO0oO()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O;->OooO0Oo:Lcom/ninja/engine/o0OoO00O$OooO0Oo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/o0OoO00O;->OooO0oo:[I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0OoO00O$OooO0Oo;->OooO0O0([I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O;->OooO0oo:[I

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    aget v2, v0, v1

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    aget v4, v0, v3

    .line 15
    .line 16
    if-gt v2, v4, :cond_7

    .line 17
    .line 18
    if-gez v2, :cond_0

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_0
    iget v5, p0, Lcom/ninja/engine/o0OoO00O;->OooOOO0:I

    .line 22
    .line 23
    if-lt v4, v5, :cond_1

    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    iget-boolean v5, p0, Lcom/ninja/engine/o0OoO00O;->OooOO0O:Z

    .line 27
    .line 28
    if-nez v5, :cond_3

    .line 29
    .line 30
    :cond_2
    :goto_0
    iput v1, p0, Lcom/ninja/engine/o0OoO00O;->OooOO0o:I

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_3
    iget-object v5, p0, Lcom/ninja/engine/o0OoO00O;->OooO:[I

    .line 34
    .line 35
    aget v6, v5, v3

    .line 36
    .line 37
    if-gt v2, v6, :cond_2

    .line 38
    .line 39
    aget v5, v5, v1

    .line 40
    .line 41
    if-le v5, v4, :cond_4

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_4
    if-ge v2, v5, :cond_5

    .line 45
    .line 46
    iput v3, p0, Lcom/ninja/engine/o0OoO00O;->OooOO0o:I

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_5
    if-le v2, v5, :cond_6

    .line 50
    .line 51
    const/4 v5, 0x2

    .line 52
    iput v5, p0, Lcom/ninja/engine/o0OoO00O;->OooOO0o:I

    .line 53
    .line 54
    :cond_6
    :goto_1
    iget-object v5, p0, Lcom/ninja/engine/o0OoO00O;->OooO:[I

    .line 55
    .line 56
    aput v2, v5, v1

    .line 57
    .line 58
    aput v4, v5, v3

    .line 59
    .line 60
    iget-object v2, p0, Lcom/ninja/engine/o0OoO00O;->OooO0Oo:Lcom/ninja/engine/o0OoO00O$OooO0Oo;

    .line 61
    .line 62
    iget-object v4, p0, Lcom/ninja/engine/o0OoO00O;->OooOO0:[I

    .line 63
    .line 64
    iget v5, p0, Lcom/ninja/engine/o0OoO00O;->OooOO0o:I

    .line 65
    .line 66
    invoke-virtual {v2, v0, v4, v5}, Lcom/ninja/engine/o0OoO00O$OooO0Oo;->OooO00o([I[II)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O;->OooOO0:[I

    .line 70
    .line 71
    iget-object v2, p0, Lcom/ninja/engine/o0OoO00O;->OooO0oo:[I

    .line 72
    .line 73
    aget v2, v2, v1

    .line 74
    .line 75
    aget v4, v0, v1

    .line 76
    .line 77
    invoke-static {v4, v1}, Ljava/lang/Math;->max(II)I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    aput v2, v0, v1

    .line 86
    .line 87
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O;->OooOO0:[I

    .line 88
    .line 89
    iget-object v2, p0, Lcom/ninja/engine/o0OoO00O;->OooO0oo:[I

    .line 90
    .line 91
    aget v2, v2, v3

    .line 92
    .line 93
    aget v4, v0, v3

    .line 94
    .line 95
    iget v5, p0, Lcom/ninja/engine/o0OoO00O;->OooOOO0:I

    .line 96
    .line 97
    sub-int/2addr v5, v3

    .line 98
    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    aput v2, v0, v3

    .line 107
    .line 108
    iget-object v4, p0, Lcom/ninja/engine/o0OoO00O;->OooO0oO:Lcom/ninja/engine/iz$OooO00o;

    .line 109
    .line 110
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O;->OooO0oo:[I

    .line 111
    .line 112
    aget v5, v0, v1

    .line 113
    .line 114
    aget v6, v0, v3

    .line 115
    .line 116
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O;->OooOO0:[I

    .line 117
    .line 118
    aget v7, v0, v1

    .line 119
    .line 120
    aget v8, v0, v3

    .line 121
    .line 122
    iget v9, p0, Lcom/ninja/engine/o0OoO00O;->OooOO0o:I

    .line 123
    .line 124
    invoke-interface/range {v4 .. v9}, Lcom/ninja/engine/iz$OooO00o;->OooO00o(IIIII)V

    .line 125
    .line 126
    .line 127
    :cond_7
    :goto_2
    return-void
.end method
