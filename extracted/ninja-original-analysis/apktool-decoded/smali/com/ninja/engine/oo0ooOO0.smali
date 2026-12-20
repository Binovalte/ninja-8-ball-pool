.class public Lcom/ninja/engine/oo0ooOO0;
.super Lcom/ninja/engine/JH;
.source "SourceFile"


# static fields
.field public static final o000oo:I = 0x0

.field public static final o000ooO:I = 0x1

.field public static final o000ooO0:I = 0x1

.field public static final o000ooOO:I = 0x2

.field public static final o000ooo:I = 0x32

.field public static final o000ooo0:I = 0x3

.field public static final o000oooO:I = 0x32


# instance fields
.field public o000Ooo0:Lcom/ninja/engine/oO00oOO;

.field public o000OooO:[Lcom/ninja/engine/oO00oOO0;

.field public o000Oooo:Z

.field public o000o00:I

.field public o000o000:I

.field public o000o00O:I

.field public o000o00o:I

.field public o000o0O:Ljava/lang/String;

.field public o000o0O0:F

.field public o000o0OO:Ljava/lang/String;

.field public o000o0Oo:Ljava/lang/String;

.field public o000o0o:I

.field public o000o0o0:Ljava/lang/String;

.field public o000o0oO:I

.field public o000o0oo:[[Z

.field public o000oOoo:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public o000oo0:I

.field public o000oo00:[[I

.field public o000oo0O:[[I

.field public o000oo0o:I

.field public oooo00o:F


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/JH;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000Oooo:Z

    iput v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oO:I

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    iput-object v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000oOoo:Ljava/util/Set;

    iput v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo0o:I

    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o0o0Oo()V

    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o00O0oO()V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 2

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/JH;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000Oooo:Z

    iput v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oO:I

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    iput-object v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000oOoo:Ljava/util/Set;

    iput v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo0o:I

    iput p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00:I

    iput p2, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00o:I

    const/4 v0, 0x3

    const/16 v1, 0x32

    if-le p1, v1, :cond_0

    iput v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00:I

    :cond_0
    if-le p2, v1, :cond_1

    iput v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00o:I

    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o0o0Oo()V

    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o00O0oO()V

    return-void
.end method

.method public static synthetic o00O0O00(Ljava/lang/String;Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/oo0ooOO0;->o00O0ooo(Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    return p0
.end method

.method public static synthetic o00O0ooo(Ljava/lang/String;Ljava/lang/String;)I
    .locals 2

    .line 1
    const-string v0, ":"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 v1, 0x0

    .line 8
    aget-object p0, p0, v1

    .line 9
    .line 10
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    aget-object p1, p1, v1

    .line 19
    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    sub-int/2addr p0, p1

    .line 25
    return p0
.end method


# virtual methods
.method public OooO0oO(Lcom/ninja/engine/o0O0OOo0;Z)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0O0OOo0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/oO00oOO0;->OooO0oO(Lcom/ninja/engine/o0O0OOo0;Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o00O0O0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final o00O()Lcom/ninja/engine/oO00oOO0;
    .locals 4

    .line 1
    new-instance v0, Lcom/ninja/engine/oO00oOO0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oO00oOO0;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, Lcom/ninja/engine/oO00oOO0;->Ooooo00:[Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 7
    .line 8
    sget-object v2, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    aput-object v2, v1, v3

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    aput-object v2, v1, v3

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iput-object v1, v0, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    .line 25
    .line 26
    return-object v0
.end method

.method public final o00O0O0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o00OO0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o00OO00o()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o00O0O0O()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final o00O0O0O()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget v2, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oo:I

    .line 4
    .line 5
    if-ge v1, v2, :cond_4

    .line 6
    .line 7
    iget-object v2, p0, Lcom/ninja/engine/oo0ooOO0;->o000oOoo:Ljava/util/Set;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oO:[Lcom/ninja/engine/oO00oOO0;

    .line 10
    .line 11
    aget-object v3, v3, v1

    .line 12
    .line 13
    iget-object v3, v3, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    .line 14
    .line 15
    invoke-interface {v2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o00O0Ooo()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-virtual {p0, v2}, Lcom/ninja/engine/oo0ooOO0;->o00oOOo(I)I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    invoke-virtual {p0, v2}, Lcom/ninja/engine/oo0ooOO0;->o00O0OOo(I)I

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    const/4 v3, -0x1

    .line 35
    if-ne v2, v3, :cond_1

    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o00O0oo0()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_3

    .line 43
    .line 44
    iget-object v3, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo0O:[[I

    .line 45
    .line 46
    if-eqz v3, :cond_3

    .line 47
    .line 48
    iget v4, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo0o:I

    .line 49
    .line 50
    array-length v7, v3

    .line 51
    if-ge v4, v7, :cond_3

    .line 52
    .line 53
    aget-object v3, v3, v4

    .line 54
    .line 55
    aget v4, v3, v0

    .line 56
    .line 57
    if-ne v4, v2, :cond_3

    .line 58
    .line 59
    iget-object v2, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oo:[[Z

    .line 60
    .line 61
    aget-object v2, v2, v5

    .line 62
    .line 63
    const/4 v9, 0x1

    .line 64
    aput-boolean v9, v2, v6

    .line 65
    .line 66
    aget v2, v3, v9

    .line 67
    .line 68
    const/4 v4, 0x2

    .line 69
    aget v3, v3, v4

    .line 70
    .line 71
    invoke-virtual {p0, v5, v6, v2, v3}, Lcom/ninja/engine/oo0ooOO0;->o00O0oOo(IIII)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-nez v2, :cond_2

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_2
    iget-object v2, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oO:[Lcom/ninja/engine/oO00oOO0;

    .line 79
    .line 80
    aget-object v2, v2, v1

    .line 81
    .line 82
    iget-object v3, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo0O:[[I

    .line 83
    .line 84
    iget v7, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo0o:I

    .line 85
    .line 86
    aget-object v3, v3, v7

    .line 87
    .line 88
    aget v7, v3, v9

    .line 89
    .line 90
    aget v8, v3, v4

    .line 91
    .line 92
    move-object v3, p0

    .line 93
    move-object v4, v2

    .line 94
    invoke-virtual/range {v3 .. v8}, Lcom/ninja/engine/oo0ooOO0;->oo0o0O0(Lcom/ninja/engine/oO00oOO0;IIII)V

    .line 95
    .line 96
    .line 97
    iget v2, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo0o:I

    .line 98
    .line 99
    add-int/2addr v2, v9

    .line 100
    iput v2, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo0o:I

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_3
    iget-object v2, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oO:[Lcom/ninja/engine/oO00oOO0;

    .line 104
    .line 105
    aget-object v4, v2, v1

    .line 106
    .line 107
    const/4 v7, 0x1

    .line 108
    const/4 v8, 0x1

    .line 109
    move-object v3, p0

    .line 110
    invoke-virtual/range {v3 .. v8}, Lcom/ninja/engine/oo0ooOO0;->oo0o0O0(Lcom/ninja/engine/oO00oOO0;IIII)V

    .line 111
    .line 112
    .line 113
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_4
    return-void
.end method

.method public final o00O0O0o(Lcom/ninja/engine/oO00oOO0;)V
    .locals 1

    .line 1
    const/high16 v0, -0x40800000    # -1.0f

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oO00oOO0;->o000OO0o(F)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00ooO;->OooOo()V

    .line 9
    .line 10
    .line 11
    iget-object p1, p1, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00ooO;->OooOo()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final o00O0OO()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    new-array v0, v0, [Lcom/ninja/engine/oO00oOO0;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 17
    .line 18
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 19
    .line 20
    array-length v1, v0

    .line 21
    if-ge v2, v1, :cond_4

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o00O()Lcom/ninja/engine/oO00oOO0;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    aput-object v1, v0, v2

    .line 28
    .line 29
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    array-length v1, v1

    .line 33
    if-eq v0, v1, :cond_4

    .line 34
    .line 35
    new-array v1, v0, [Lcom/ninja/engine/oO00oOO0;

    .line 36
    .line 37
    :goto_1
    if-ge v2, v0, :cond_2

    .line 38
    .line 39
    iget-object v3, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 40
    .line 41
    array-length v4, v3

    .line 42
    if-ge v2, v4, :cond_1

    .line 43
    .line 44
    aget-object v3, v3, v2

    .line 45
    .line 46
    aput-object v3, v1, v2

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o00O()Lcom/ninja/engine/oO00oOO0;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    aput-object v3, v1, v2

    .line 54
    .line 55
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    :goto_3
    iget-object v2, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 59
    .line 60
    array-length v3, v2

    .line 61
    if-ge v0, v3, :cond_3

    .line 62
    .line 63
    aget-object v2, v2, v0

    .line 64
    .line 65
    iget-object v3, p0, Lcom/ninja/engine/oo0ooOO0;->o000Ooo0:Lcom/ninja/engine/oO00oOO;

    .line 66
    .line 67
    invoke-virtual {v3, v2}, Lcom/ninja/engine/BI;->o000ooo0(Lcom/ninja/engine/oO00oOO0;)V

    .line 68
    .line 69
    .line 70
    add-int/lit8 v0, v0, 0x1

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    iput-object v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 74
    .line 75
    :cond_4
    return-void
.end method

.method public final o00O0OO0(Lcom/ninja/engine/oO00oOO0;)V
    .locals 1

    .line 1
    const/high16 v0, -0x40800000    # -1.0f

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oO00oOO0;->o000o0Oo(F)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00ooO;->OooOo()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p1, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00ooO;->OooOo()V

    .line 14
    .line 15
    .line 16
    iget-object p1, p1, Lcom/ninja/engine/oO00oOO0;->OoooOO0:Lcom/ninja/engine/oOo00ooO;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00ooO;->OooOo()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final o00O0OOO(Z)V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p1, :cond_3

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oo:[[Z

    .line 7
    .line 8
    array-length v2, v2

    .line 9
    if-ge p1, v2, :cond_1

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_1
    iget-object v3, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oo:[[Z

    .line 13
    .line 14
    aget-object v4, v3, v1

    .line 15
    .line 16
    array-length v4, v4

    .line 17
    if-ge v2, v4, :cond_0

    .line 18
    .line 19
    aget-object v3, v3, p1

    .line 20
    .line 21
    aput-boolean v0, v3, v2

    .line 22
    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    :goto_2
    iget-object v2, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo00:[[I

    .line 31
    .line 32
    array-length v2, v2

    .line 33
    if-ge p1, v2, :cond_3

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    :goto_3
    iget-object v3, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo00:[[I

    .line 37
    .line 38
    aget-object v4, v3, v1

    .line 39
    .line 40
    array-length v4, v4

    .line 41
    if-ge v2, v4, :cond_2

    .line 42
    .line 43
    aget-object v3, v3, p1

    .line 44
    .line 45
    const/4 v4, -0x1

    .line 46
    aput v4, v3, v2

    .line 47
    .line 48
    add-int/lit8 v2, v2, 0x1

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_2
    add-int/lit8 p1, p1, 0x1

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_3
    iput v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oO:I

    .line 55
    .line 56
    iget-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0o0:Ljava/lang/String;

    .line 57
    .line 58
    if-eqz p1, :cond_4

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-nez p1, :cond_4

    .line 69
    .line 70
    iget-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0o0:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p0, p1, v1}, Lcom/ninja/engine/oo0ooOO0;->o00OO000(Ljava/lang/String;Z)[[I

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    if-eqz p1, :cond_4

    .line 77
    .line 78
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0ooOO0;->o00O0o0o([[I)V

    .line 79
    .line 80
    .line 81
    :cond_4
    iget-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0Oo:Ljava/lang/String;

    .line 82
    .line 83
    if-eqz p1, :cond_5

    .line 84
    .line 85
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-nez p1, :cond_5

    .line 94
    .line 95
    iget-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0Oo:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oo0ooOO0;->o00OO000(Ljava/lang/String;Z)[[I

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-eqz p1, :cond_5

    .line 102
    .line 103
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0ooOO0;->o00O0o([[I)V

    .line 104
    .line 105
    .line 106
    :cond_5
    return-void
.end method

.method public final o00O0OOo(I)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0o:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 7
    .line 8
    div-int/2addr p1, v0

    .line 9
    return p1

    .line 10
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 11
    .line 12
    rem-int/2addr p1, v0

    .line 13
    return p1
.end method

.method public o00O0Oo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo0:I

    .line 2
    .line 3
    return v0
.end method

.method public o00O0Oo0()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0OO:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public o00O0OoO()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->oooo00o:F

    .line 2
    .line 3
    return v0
.end method

.method public final o00O0Ooo()I
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    if-nez v1, :cond_2

    .line 5
    .line 6
    iget v2, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oO:I

    .line 7
    .line 8
    iget v3, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 9
    .line 10
    iget v4, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 11
    .line 12
    mul-int v3, v3, v4

    .line 13
    .line 14
    if-lt v2, v3, :cond_0

    .line 15
    .line 16
    const/4 v0, -0x1

    .line 17
    return v0

    .line 18
    :cond_0
    invoke-virtual {p0, v2}, Lcom/ninja/engine/oo0ooOO0;->o00oOOo(I)I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    iget v4, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oO:I

    .line 23
    .line 24
    invoke-virtual {p0, v4}, Lcom/ninja/engine/oo0ooOO0;->o00O0OOo(I)I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    iget-object v5, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oo:[[Z

    .line 29
    .line 30
    aget-object v3, v5, v3

    .line 31
    .line 32
    aget-boolean v5, v3, v4

    .line 33
    .line 34
    const/4 v6, 0x1

    .line 35
    if-eqz v5, :cond_1

    .line 36
    .line 37
    aput-boolean v0, v3, v4

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    :cond_1
    iget v3, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oO:I

    .line 41
    .line 42
    add-int/2addr v3, v6

    .line 43
    iput v3, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oO:I

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    return v2
.end method

.method public final o00O0o([[I)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o00O0oo0()Z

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
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    array-length v2, p1

    .line 11
    if-ge v1, v2, :cond_2

    .line 12
    .line 13
    aget-object v2, p1, v1

    .line 14
    .line 15
    aget v2, v2, v0

    .line 16
    .line 17
    invoke-virtual {p0, v2}, Lcom/ninja/engine/oo0ooOO0;->o00oOOo(I)I

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    aget-object v2, p1, v1

    .line 22
    .line 23
    aget v2, v2, v0

    .line 24
    .line 25
    invoke-virtual {p0, v2}, Lcom/ninja/engine/oo0ooOO0;->o00O0OOo(I)I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    aget-object v2, p1, v1

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    aget v4, v2, v3

    .line 33
    .line 34
    const/4 v7, 0x2

    .line 35
    aget v2, v2, v7

    .line 36
    .line 37
    invoke-virtual {p0, v5, v6, v4, v2}, Lcom/ninja/engine/oo0ooOO0;->o00O0oOo(IIII)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-nez v2, :cond_1

    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    iget-object v2, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oO:[Lcom/ninja/engine/oO00oOO0;

    .line 45
    .line 46
    aget-object v4, v2, v1

    .line 47
    .line 48
    aget-object v2, p1, v1

    .line 49
    .line 50
    aget v8, v2, v3

    .line 51
    .line 52
    aget v2, v2, v7

    .line 53
    .line 54
    move-object v3, p0

    .line 55
    move v7, v8

    .line 56
    move v8, v2

    .line 57
    invoke-virtual/range {v3 .. v8}, Lcom/ninja/engine/oo0ooOO0;->oo0o0O0(Lcom/ninja/engine/oO00oOO0;IIII)V

    .line 58
    .line 59
    .line 60
    iget-object v2, p0, Lcom/ninja/engine/oo0ooOO0;->o000oOoo:Ljava/util/Set;

    .line 61
    .line 62
    iget-object v3, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oO:[Lcom/ninja/engine/oO00oOO0;

    .line 63
    .line 64
    aget-object v3, v3, v1

    .line 65
    .line 66
    iget-object v3, v3, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    .line 67
    .line 68
    invoke-interface {v2, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    add-int/lit8 v1, v1, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    return-void
.end method

.method public o00O0o0()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0O:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public o00O0o00()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0o:I

    .line 2
    .line 3
    return v0
.end method

.method public o00O0o0O()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0O0:F

    .line 2
    .line 3
    return v0
.end method

.method public final o00O0o0o([[I)V
    .locals 8

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    if-ge v2, v0, :cond_1

    .line 5
    .line 6
    aget-object v3, p1, v2

    .line 7
    .line 8
    aget v4, v3, v1

    .line 9
    .line 10
    invoke-virtual {p0, v4}, Lcom/ninja/engine/oo0ooOO0;->o00oOOo(I)I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    aget v5, v3, v1

    .line 15
    .line 16
    invoke-virtual {p0, v5}, Lcom/ninja/engine/oo0ooOO0;->o00O0OOo(I)I

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    const/4 v6, 0x1

    .line 21
    aget v6, v3, v6

    .line 22
    .line 23
    const/4 v7, 0x2

    .line 24
    aget v3, v3, v7

    .line 25
    .line 26
    invoke-virtual {p0, v4, v5, v6, v3}, Lcom/ninja/engine/oo0ooOO0;->o00O0oOo(IIII)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-void
.end method

.method public final o00O0oO()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo00:[[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    array-length v0, v0

    .line 7
    iget v2, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oo:I

    .line 8
    .line 9
    if-ne v0, v2, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oo:[[Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    array-length v2, v0

    .line 16
    iget v3, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 17
    .line 18
    if-ne v2, v3, :cond_0

    .line 19
    .line 20
    aget-object v0, v0, v1

    .line 21
    .line 22
    array-length v0, v0

    .line 23
    iget v2, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 24
    .line 25
    if-ne v0, v2, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    :cond_0
    if-nez v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o00O0oOO()V

    .line 31
    .line 32
    .line 33
    :cond_1
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oo0ooOO0;->o00O0OOO(Z)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final o00O0oOO()V
    .locals 7

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v3, v2, [I

    .line 7
    .line 8
    const/4 v4, 0x1

    .line 9
    aput v1, v3, v4

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    aput v0, v3, v1

    .line 13
    .line 14
    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 15
    .line 16
    invoke-static {v0, v3}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, [[Z

    .line 21
    .line 22
    iput-object v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oo:[[Z

    .line 23
    .line 24
    array-length v3, v0

    .line 25
    const/4 v5, 0x0

    .line 26
    :goto_0
    if-ge v5, v3, :cond_0

    .line 27
    .line 28
    aget-object v6, v0, v5

    .line 29
    .line 30
    invoke-static {v6, v4}, Ljava/util/Arrays;->fill([ZZ)V

    .line 31
    .line 32
    .line 33
    add-int/lit8 v5, v5, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget v0, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oo:I

    .line 37
    .line 38
    if-lez v0, :cond_1

    .line 39
    .line 40
    new-array v2, v2, [I

    .line 41
    .line 42
    const/4 v3, 0x4

    .line 43
    aput v3, v2, v4

    .line 44
    .line 45
    aput v0, v2, v1

    .line 46
    .line 47
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 48
    .line 49
    invoke-static {v0, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, [[I

    .line 54
    .line 55
    iput-object v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo00:[[I

    .line 56
    .line 57
    array-length v2, v0

    .line 58
    :goto_1
    if-ge v1, v2, :cond_1

    .line 59
    .line 60
    aget-object v3, v0, v1

    .line 61
    .line 62
    const/4 v4, -0x1

    .line 63
    invoke-static {v3, v4}, Ljava/util/Arrays;->fill([II)V

    .line 64
    .line 65
    .line 66
    add-int/lit8 v1, v1, 0x1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    return-void
.end method

.method public final o00O0oOo(IIII)Z
    .locals 5

    .line 1
    move v0, p1

    .line 2
    :goto_0
    add-int v1, p1, p3

    .line 3
    .line 4
    if-ge v0, v1, :cond_3

    .line 5
    .line 6
    move v1, p2

    .line 7
    :goto_1
    add-int v2, p2, p4

    .line 8
    .line 9
    if-ge v1, v2, :cond_2

    .line 10
    .line 11
    iget-object v2, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oo:[[Z

    .line 12
    .line 13
    array-length v3, v2

    .line 14
    const/4 v4, 0x0

    .line 15
    if-ge v0, v3, :cond_1

    .line 16
    .line 17
    aget-object v3, v2, v4

    .line 18
    .line 19
    array-length v3, v3

    .line 20
    if-ge v1, v3, :cond_1

    .line 21
    .line 22
    aget-object v2, v2, v0

    .line 23
    .line 24
    aget-boolean v3, v2, v1

    .line 25
    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_0
    aput-boolean v4, v2, v1

    .line 30
    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_2
    return v4

    .line 35
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    const/4 p1, 0x1

    .line 39
    return p1
.end method

.method public final o00O0oo()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo0:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    :goto_0
    return v1
.end method

.method public final o00O0oo0()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo0:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    if-lez v0, :cond_0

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

.method public o00OO(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0o0:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000Oooo:Z

    .line 14
    .line 15
    iput-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0o0:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public final o00OO0()V
    .locals 9

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    aget-object v1, v1, v2

    .line 13
    .line 14
    iget v3, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 15
    .line 16
    iget-object v4, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0O:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p0, v3, v4}, Lcom/ninja/engine/oo0ooOO0;->o00OO00O(ILjava/lang/String;)[F

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    iget v4, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 23
    .line 24
    const/4 v5, 0x1

    .line 25
    if-ne v4, v5, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oo0ooOO0;->o00O0OO0(Lcom/ninja/engine/oO00oOO0;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, v1, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 31
    .line 32
    iget-object v3, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 33
    .line 34
    invoke-virtual {v0, v3, v2}, Lcom/ninja/engine/oOo00ooO;->OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z

    .line 35
    .line 36
    .line 37
    iget-object v0, v1, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 40
    .line 41
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOo00ooO;->OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    const/4 v1, 0x0

    .line 46
    :goto_0
    iget v4, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 47
    .line 48
    if-ge v1, v4, :cond_5

    .line 49
    .line 50
    iget-object v4, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 51
    .line 52
    aget-object v4, v4, v1

    .line 53
    .line 54
    invoke-virtual {p0, v4}, Lcom/ninja/engine/oo0ooOO0;->o00O0OO0(Lcom/ninja/engine/oO00oOO0;)V

    .line 55
    .line 56
    .line 57
    if-eqz v3, :cond_1

    .line 58
    .line 59
    aget v6, v3, v1

    .line 60
    .line 61
    invoke-virtual {v4, v6}, Lcom/ninja/engine/oO00oOO0;->o000o0Oo(F)V

    .line 62
    .line 63
    .line 64
    :cond_1
    iget-object v6, v4, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 65
    .line 66
    if-lez v1, :cond_2

    .line 67
    .line 68
    iget-object v7, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 69
    .line 70
    add-int/lit8 v8, v1, -0x1

    .line 71
    .line 72
    aget-object v7, v7, v8

    .line 73
    .line 74
    iget-object v7, v7, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 75
    .line 76
    :goto_1
    invoke-virtual {v6, v7, v2}, Lcom/ninja/engine/oOo00ooO;->OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_2
    iget-object v7, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :goto_2
    iget v6, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 84
    .line 85
    sub-int/2addr v6, v5

    .line 86
    if-ge v1, v6, :cond_3

    .line 87
    .line 88
    iget-object v6, v4, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 89
    .line 90
    iget-object v7, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 91
    .line 92
    add-int/lit8 v8, v1, 0x1

    .line 93
    .line 94
    aget-object v7, v7, v8

    .line 95
    .line 96
    iget-object v7, v7, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 97
    .line 98
    :goto_3
    invoke-virtual {v6, v7, v2}, Lcom/ninja/engine/oOo00ooO;->OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z

    .line 99
    .line 100
    .line 101
    goto :goto_4

    .line 102
    :cond_3
    iget-object v6, v4, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 103
    .line 104
    iget-object v7, p0, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :goto_4
    if-lez v1, :cond_4

    .line 108
    .line 109
    iget-object v4, v4, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 110
    .line 111
    iget v6, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0O0:F

    .line 112
    .line 113
    float-to-int v6, v6

    .line 114
    iput v6, v4, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    .line 115
    .line 116
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_5
    :goto_5
    if-ge v4, v0, :cond_6

    .line 120
    .line 121
    iget-object v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 122
    .line 123
    aget-object v1, v1, v4

    .line 124
    .line 125
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oo0ooOO0;->o00O0OO0(Lcom/ninja/engine/oO00oOO0;)V

    .line 126
    .line 127
    .line 128
    iget-object v3, v1, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 129
    .line 130
    iget-object v5, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 131
    .line 132
    invoke-virtual {v3, v5, v2}, Lcom/ninja/engine/oOo00ooO;->OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z

    .line 133
    .line 134
    .line 135
    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 136
    .line 137
    iget-object v3, p0, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 138
    .line 139
    invoke-virtual {v1, v3, v2}, Lcom/ninja/engine/oOo00ooO;->OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z

    .line 140
    .line 141
    .line 142
    add-int/lit8 v4, v4, 0x1

    .line 143
    .line 144
    goto :goto_5

    .line 145
    :cond_6
    return-void
.end method

.method public final o00OO000(Ljava/lang/String;Z)[[I
    .locals 11

    .line 1
    :try_start_0
    const-string v0, ","

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Lcom/ninja/engine/oo0ooO0o;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/ninja/engine/oo0ooO0o;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {p1, v0}, Ljava/util/Arrays;->sort([Ljava/lang/Object;Ljava/util/Comparator;)V

    .line 13
    .line 14
    .line 15
    array-length v0, p1

    .line 16
    const/4 v1, 0x2

    .line 17
    new-array v2, v1, [I

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    const/4 v4, 0x3

    .line 21
    aput v4, v2, v3

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    aput v0, v2, v4

    .line 25
    .line 26
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 27
    .line 28
    invoke-static {v0, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, [[I

    .line 33
    .line 34
    iget v2, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    const-string v5, ":"

    .line 37
    .line 38
    if-eq v2, v3, :cond_2

    .line 39
    .line 40
    :try_start_1
    iget v2, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 41
    .line 42
    if-ne v2, v3, :cond_0

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_0
    const/4 p2, 0x0

    .line 46
    :goto_0
    array-length v2, p1

    .line 47
    if-ge p2, v2, :cond_8

    .line 48
    .line 49
    aget-object v2, p1, p2

    .line 50
    .line 51
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v2, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    aget-object v6, v2, v3

    .line 60
    .line 61
    const-string v7, "x"

    .line 62
    .line 63
    invoke-virtual {v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    aget-object v7, v0, p2

    .line 68
    .line 69
    aget-object v2, v2, v4

    .line 70
    .line 71
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    aput v2, v7, v4

    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o00O0oo()Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_1

    .line 82
    .line 83
    aget-object v2, v0, p2

    .line 84
    .line 85
    aget-object v7, v6, v3

    .line 86
    .line 87
    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    move-result v7

    .line 91
    aput v7, v2, v3

    .line 92
    .line 93
    aget-object v2, v0, p2

    .line 94
    .line 95
    aget-object v6, v6, v4

    .line 96
    .line 97
    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    aput v6, v2, v1

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_1
    aget-object v2, v0, p2

    .line 105
    .line 106
    aget-object v7, v6, v4

    .line 107
    .line 108
    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    aput v7, v2, v3

    .line 113
    .line 114
    aget-object v2, v0, p2

    .line 115
    .line 116
    aget-object v6, v6, v3

    .line 117
    .line 118
    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    aput v6, v2, v1

    .line 123
    .line 124
    :goto_1
    add-int/lit8 p2, p2, 0x1

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_2
    :goto_2
    const/4 v2, 0x0

    .line 128
    const/4 v6, 0x0

    .line 129
    const/4 v7, 0x0

    .line 130
    :goto_3
    array-length v8, p1

    .line 131
    if-ge v2, v8, :cond_5

    .line 132
    .line 133
    aget-object v8, p1, v2

    .line 134
    .line 135
    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    invoke-virtual {v8, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v8

    .line 143
    aget-object v9, v0, v2

    .line 144
    .line 145
    aget-object v10, v8, v4

    .line 146
    .line 147
    invoke-static {v10}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 148
    .line 149
    .line 150
    move-result v10

    .line 151
    aput v10, v9, v4

    .line 152
    .line 153
    aget-object v9, v0, v2

    .line 154
    .line 155
    aput v3, v9, v3

    .line 156
    .line 157
    aput v3, v9, v1

    .line 158
    .line 159
    iget v10, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 160
    .line 161
    if-ne v10, v3, :cond_3

    .line 162
    .line 163
    aget-object v10, v8, v3

    .line 164
    .line 165
    invoke-static {v10}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 166
    .line 167
    .line 168
    move-result v10

    .line 169
    aput v10, v9, v3

    .line 170
    .line 171
    aget-object v9, v0, v2

    .line 172
    .line 173
    aget v9, v9, v3

    .line 174
    .line 175
    add-int/2addr v6, v9

    .line 176
    if-eqz p2, :cond_3

    .line 177
    .line 178
    add-int/lit8 v6, v6, -0x1

    .line 179
    .line 180
    :cond_3
    iget v9, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 181
    .line 182
    if-ne v9, v3, :cond_4

    .line 183
    .line 184
    aget-object v9, v0, v2

    .line 185
    .line 186
    aget-object v8, v8, v3

    .line 187
    .line 188
    invoke-static {v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 189
    .line 190
    .line 191
    move-result v8

    .line 192
    aput v8, v9, v1

    .line 193
    .line 194
    aget-object v8, v0, v2

    .line 195
    .line 196
    aget v8, v8, v1

    .line 197
    .line 198
    add-int/2addr v7, v8

    .line 199
    if-eqz p2, :cond_4

    .line 200
    .line 201
    add-int/lit8 v7, v7, -0x1

    .line 202
    .line 203
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 204
    .line 205
    goto :goto_3

    .line 206
    :cond_5
    if-eqz v6, :cond_6

    .line 207
    .line 208
    iget-boolean p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000Oooo:Z

    .line 209
    .line 210
    if-nez p1, :cond_6

    .line 211
    .line 212
    iget p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 213
    .line 214
    add-int/2addr p1, v6

    .line 215
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0ooOO0;->oo0O(I)V

    .line 216
    .line 217
    .line 218
    :cond_6
    if-eqz v7, :cond_7

    .line 219
    .line 220
    iget-boolean p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000Oooo:Z

    .line 221
    .line 222
    if-nez p1, :cond_7

    .line 223
    .line 224
    iget p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 225
    .line 226
    add-int/2addr p1, v7

    .line 227
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0ooOO0;->o00OO0O(I)V

    .line 228
    .line 229
    .line 230
    :cond_7
    iput-boolean v3, p0, Lcom/ninja/engine/oo0ooOO0;->o000Oooo:Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 231
    .line 232
    :cond_8
    return-object v0

    .line 233
    :catch_0
    const/4 p1, 0x0

    .line 234
    return-object p1
.end method

.method public final o00OO00O(ILjava/lang/String;)[F
    .locals 7

    .line 1
    if-eqz p2, :cond_3

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_0
    const-string v0, ","

    .line 15
    .line 16
    invoke-virtual {p2, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    new-array v0, p1, [F

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    :goto_0
    if-ge v1, p1, :cond_2

    .line 24
    .line 25
    array-length v2, p2

    .line 26
    const/high16 v3, 0x3f800000    # 1.0f

    .line 27
    .line 28
    if-ge v1, v2, :cond_1

    .line 29
    .line 30
    :try_start_0
    aget-object v2, p2, v1

    .line 31
    .line 32
    invoke-static {v2}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catch_0
    move-exception v2

    .line 40
    sget-object v4, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 41
    .line 42
    new-instance v5, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string v6, "Error parsing `"

    .line 48
    .line 49
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    aget-object v6, p2, v1

    .line 53
    .line 54
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v6, "`: "

    .line 58
    .line 59
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v4, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    aput v3, v0, v1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    aput v3, v0, v1

    .line 80
    .line 81
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    return-object v0

    .line 85
    :cond_3
    :goto_2
    const/4 p1, 0x0

    .line 86
    return-object p1
.end method

.method public final o00OO00o()V
    .locals 9

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    aget-object v1, v1, v2

    .line 13
    .line 14
    iget v3, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 15
    .line 16
    iget-object v4, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0OO:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p0, v3, v4}, Lcom/ninja/engine/oo0ooOO0;->o00OO00O(ILjava/lang/String;)[F

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    iget v4, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 23
    .line 24
    const/4 v5, 0x1

    .line 25
    if-ne v4, v5, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oo0ooOO0;->o00O0O0o(Lcom/ninja/engine/oO00oOO0;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, v1, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 31
    .line 32
    iget-object v3, p0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 33
    .line 34
    invoke-virtual {v0, v3, v2}, Lcom/ninja/engine/oOo00ooO;->OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z

    .line 35
    .line 36
    .line 37
    iget-object v0, v1, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 40
    .line 41
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOo00ooO;->OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    const/4 v1, 0x0

    .line 46
    :goto_0
    iget v4, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 47
    .line 48
    if-ge v1, v4, :cond_5

    .line 49
    .line 50
    iget-object v4, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 51
    .line 52
    aget-object v4, v4, v1

    .line 53
    .line 54
    invoke-virtual {p0, v4}, Lcom/ninja/engine/oo0ooOO0;->o00O0O0o(Lcom/ninja/engine/oO00oOO0;)V

    .line 55
    .line 56
    .line 57
    if-eqz v3, :cond_1

    .line 58
    .line 59
    aget v6, v3, v1

    .line 60
    .line 61
    invoke-virtual {v4, v6}, Lcom/ninja/engine/oO00oOO0;->o000OO0o(F)V

    .line 62
    .line 63
    .line 64
    :cond_1
    iget-object v6, v4, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 65
    .line 66
    if-lez v1, :cond_2

    .line 67
    .line 68
    iget-object v7, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 69
    .line 70
    add-int/lit8 v8, v1, -0x1

    .line 71
    .line 72
    aget-object v7, v7, v8

    .line 73
    .line 74
    iget-object v7, v7, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 75
    .line 76
    :goto_1
    invoke-virtual {v6, v7, v2}, Lcom/ninja/engine/oOo00ooO;->OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_2
    iget-object v7, p0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :goto_2
    iget v6, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 84
    .line 85
    sub-int/2addr v6, v5

    .line 86
    if-ge v1, v6, :cond_3

    .line 87
    .line 88
    iget-object v6, v4, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 89
    .line 90
    iget-object v7, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 91
    .line 92
    add-int/lit8 v8, v1, 0x1

    .line 93
    .line 94
    aget-object v7, v7, v8

    .line 95
    .line 96
    iget-object v7, v7, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 97
    .line 98
    :goto_3
    invoke-virtual {v6, v7, v2}, Lcom/ninja/engine/oOo00ooO;->OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z

    .line 99
    .line 100
    .line 101
    goto :goto_4

    .line 102
    :cond_3
    iget-object v6, v4, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 103
    .line 104
    iget-object v7, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :goto_4
    if-lez v1, :cond_4

    .line 108
    .line 109
    iget-object v4, v4, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 110
    .line 111
    iget v6, p0, Lcom/ninja/engine/oo0ooOO0;->oooo00o:F

    .line 112
    .line 113
    float-to-int v6, v6

    .line 114
    iput v6, v4, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    .line 115
    .line 116
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_5
    :goto_5
    if-ge v4, v0, :cond_6

    .line 120
    .line 121
    iget-object v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 122
    .line 123
    aget-object v1, v1, v4

    .line 124
    .line 125
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oo0ooOO0;->o00O0O0o(Lcom/ninja/engine/oO00oOO0;)V

    .line 126
    .line 127
    .line 128
    iget-object v3, v1, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 129
    .line 130
    iget-object v5, p0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 131
    .line 132
    invoke-virtual {v3, v5, v2}, Lcom/ninja/engine/oOo00ooO;->OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z

    .line 133
    .line 134
    .line 135
    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 136
    .line 137
    iget-object v3, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 138
    .line 139
    invoke-virtual {v1, v3, v2}, Lcom/ninja/engine/oOo00ooO;->OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z

    .line 140
    .line 141
    .line 142
    add-int/lit8 v4, v4, 0x1

    .line 143
    .line 144
    goto :goto_5

    .line 145
    :cond_6
    return-void
.end method

.method public o00OO0O(I)V
    .locals 1

    .line 1
    const/16 v0, 0x32

    .line 2
    .line 3
    if-le p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00o:I

    .line 7
    .line 8
    if-ne v0, p1, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    iput p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00o:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o0o0Oo()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o00O0oOO()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public o00OO0O0(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0OO:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iput-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0OO:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method

.method public o00OO0OO(Lcom/ninja/engine/oO00oOO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oO00oOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000Ooo0:Lcom/ninja/engine/oO00oOO;

    .line 2
    .line 3
    return-void
.end method

.method public o00OO0o(F)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p1, v0

    .line 3
    .line 4
    if-gez v0, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->oooo00o:F

    .line 8
    .line 9
    cmpl-float v0, v0, p1

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    return-void

    .line 14
    :cond_1
    iput p1, p0, Lcom/ninja/engine/oo0ooOO0;->oooo00o:F

    .line 15
    .line 16
    return-void
.end method

.method public o00OO0o0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo0:I

    .line 2
    .line 3
    return-void
.end method

.method public o00OO0oO(I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0o:I

    .line 8
    .line 9
    if-ne v0, p1, :cond_1

    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    iput p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0o:I

    .line 13
    .line 14
    return-void
.end method

.method public o00OO0oo(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0O:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iput-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0O:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method

.method public o00OOO0(F)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p1, v0

    .line 3
    .line 4
    if-gez v0, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0O0:F

    .line 8
    .line 9
    cmpl-float v0, v0, p1

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    return-void

    .line 14
    :cond_1
    iput p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0O0:F

    .line 15
    .line 16
    return-void
.end method

.method public o00OOO00(Ljava/lang/CharSequence;)V
    .locals 2
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0Oo:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000Oooo:Z

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0Oo:Ljava/lang/String;

    .line 24
    .line 25
    return-void
.end method

.method public final o00OOO0O(Z)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-lt v0, v1, :cond_6

    .line 5
    .line 6
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 7
    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    if-eqz p1, :cond_3

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oo:[[Z

    .line 16
    .line 17
    array-length v2, v2

    .line 18
    if-ge p1, v2, :cond_2

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    :goto_1
    iget-object v3, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oo:[[Z

    .line 22
    .line 23
    aget-object v4, v3, v0

    .line 24
    .line 25
    array-length v4, v4

    .line 26
    if-ge v2, v4, :cond_1

    .line 27
    .line 28
    aget-object v3, v3, p1

    .line 29
    .line 30
    aput-boolean v1, v3, v2

    .line 31
    .line 32
    add-int/lit8 v2, v2, 0x1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000oOoo:Ljava/util/Set;

    .line 39
    .line 40
    invoke-interface {p1}, Ljava/util/Set;->clear()V

    .line 41
    .line 42
    .line 43
    :cond_3
    iput v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0oO:I

    .line 44
    .line 45
    iget-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0o0:Ljava/lang/String;

    .line 46
    .line 47
    if-eqz p1, :cond_4

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-nez p1, :cond_4

    .line 58
    .line 59
    iget-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0o0:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oo0ooOO0;->o00OO000(Ljava/lang/String;Z)[[I

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0ooOO0;->o00O0o0o([[I)V

    .line 68
    .line 69
    .line 70
    :cond_4
    iget-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0Oo:Ljava/lang/String;

    .line 71
    .line 72
    if-eqz p1, :cond_5

    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-nez p1, :cond_5

    .line 83
    .line 84
    iget-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0Oo:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {p0, p1, v1}, Lcom/ninja/engine/oo0ooOO0;->o00OO000(Ljava/lang/String;Z)[[I

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    iput-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo0O:[[I

    .line 91
    .line 92
    :cond_5
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o00O0OO()V

    .line 93
    .line 94
    .line 95
    iget-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000oo0O:[[I

    .line 96
    .line 97
    if-eqz p1, :cond_6

    .line 98
    .line 99
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0ooOO0;->o00O0o([[I)V

    .line 100
    .line 101
    .line 102
    :cond_6
    :goto_2
    return-void
.end method

.method public final o00oOOo(I)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o0o:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 7
    .line 8
    rem-int/2addr p1, v0

    .line 9
    return p1

    .line 10
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 11
    .line 12
    div-int/2addr p1, v0

    .line 13
    return p1
.end method

.method public o00oOoo(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/ninja/engine/JH;->o00oOoo(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lcom/ninja/engine/oO00oOO;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000Ooo0:Lcom/ninja/engine/oO00oOO;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0ooOO0;->o00OOO0O(Z)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000Ooo0:Lcom/ninja/engine/oO00oOO;

    .line 17
    .line 18
    iget-object p2, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Lcom/ninja/engine/BI;->o000oo([Lcom/ninja/engine/oO00oOO0;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final o0o0Oo()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00o:I

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iput v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 11
    .line 12
    :goto_0
    iput v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 13
    .line 14
    goto :goto_3

    .line 15
    :cond_1
    :goto_1
    iget v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00o:I

    .line 16
    .line 17
    if-lez v1, :cond_2

    .line 18
    .line 19
    iput v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00O:I

    .line 20
    .line 21
    iget v0, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oo:I

    .line 22
    .line 23
    add-int/2addr v0, v1

    .line 24
    add-int/lit8 v0, v0, -0x1

    .line 25
    .line 26
    div-int/2addr v0, v1

    .line 27
    iput v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 28
    .line 29
    goto :goto_3

    .line 30
    :cond_2
    if-lez v0, :cond_3

    .line 31
    .line 32
    :goto_2
    iput v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o000:I

    .line 33
    .line 34
    iget v1, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oo:I

    .line 35
    .line 36
    add-int/2addr v1, v0

    .line 37
    add-int/lit8 v1, v1, -0x1

    .line 38
    .line 39
    div-int/2addr v1, v0

    .line 40
    goto :goto_0

    .line 41
    :cond_3
    iget v0, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oo:I

    .line 42
    .line 43
    int-to-double v0, v0

    .line 44
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 45
    .line 46
    .line 47
    move-result-wide v0

    .line 48
    const-wide/high16 v2, 0x3ff8000000000000L    # 1.5

    .line 49
    .line 50
    add-double/2addr v0, v2

    .line 51
    double-to-int v0, v0

    .line 52
    goto :goto_2

    .line 53
    :goto_3
    return-void
.end method

.method public oo0O(I)V
    .locals 1

    .line 1
    const/16 v0, 0x32

    .line 2
    .line 3
    if-le p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00:I

    .line 7
    .line 8
    if-ne v0, p1, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    iput p1, p0, Lcom/ninja/engine/oo0ooOO0;->o000o00:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o0o0Oo()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooOO0;->o00O0oOO()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final oo0o0O0(Lcom/ninja/engine/oO00oOO0;IIII)V
    .locals 3

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 4
    .line 5
    aget-object v1, v1, p3

    .line 6
    .line 7
    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOo00ooO;->OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z

    .line 11
    .line 12
    .line 13
    iget-object v0, p1, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 16
    .line 17
    aget-object v1, v1, p2

    .line 18
    .line 19
    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOo00ooO;->OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z

    .line 22
    .line 23
    .line 24
    iget-object v0, p1, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 27
    .line 28
    add-int/2addr p3, p5

    .line 29
    add-int/lit8 p3, p3, -0x1

    .line 30
    .line 31
    aget-object p3, v1, p3

    .line 32
    .line 33
    iget-object p3, p3, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 34
    .line 35
    invoke-virtual {v0, p3, v2}, Lcom/ninja/engine/oOo00ooO;->OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z

    .line 36
    .line 37
    .line 38
    iget-object p1, p1, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 39
    .line 40
    iget-object p3, p0, Lcom/ninja/engine/oo0ooOO0;->o000OooO:[Lcom/ninja/engine/oO00oOO0;

    .line 41
    .line 42
    add-int/2addr p2, p4

    .line 43
    add-int/lit8 p2, p2, -0x1

    .line 44
    .line 45
    aget-object p2, p3, p2

    .line 46
    .line 47
    iget-object p2, p2, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 48
    .line 49
    invoke-virtual {p1, p2, v2}, Lcom/ninja/engine/oOo00ooO;->OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public oo0oOO0()Lcom/ninja/engine/oO00oOO;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooOO0;->o000Ooo0:Lcom/ninja/engine/oO00oOO;

    .line 2
    .line 3
    return-object v0
.end method
