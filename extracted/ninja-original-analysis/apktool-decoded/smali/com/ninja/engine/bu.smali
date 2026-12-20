.class public Lcom/ninja/engine/bu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/bu$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/ninja/engine/bu;",
        ">;"
    }
.end annotation


# static fields
.field public static final Oooo:I = 0x3

.field public static final Oooo0O0:Z = false

.field public static final Oooo0OO:Z = false

.field public static final Oooo0o:I = 0x0

.field public static final Oooo0o0:Z = false

.field public static final Oooo0oO:I = 0x1

.field public static final Oooo0oo:I = 0x2

.field public static final OoooO:I = 0x7

.field public static final OoooO0:I = 0x5

.field public static final OoooO00:I = 0x4

.field public static final OoooO0O:I = 0x6

.field public static final OoooOO0:I = 0x8

.field public static OoooOOO:I = 0x1

.field public static OoooOOo:I = 0x1

.field public static OoooOo0:I = 0x1

.field public static OoooOoO:I = 0x1

.field public static final OoooOoo:I = 0x9

.field public static o000oOoO:I = 0x1


# instance fields
.field public OooOOoo:Z

.field public OooOo:F

.field public OooOo0:I

.field public OooOo00:Ljava/lang/String;

.field public OooOo0O:I

.field public OooOo0o:I

.field public OooOoO:[F

.field public OooOoO0:Z

.field public OooOoOO:[F

.field public OooOoo:[Lcom/ninja/engine/o00ooooO;

.field public OooOoo0:Lcom/ninja/engine/bu$OooO00o;

.field public OooOooO:I

.field public OooOooo:I

.field public Oooo0:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Lcom/ninja/engine/o00ooooO;",
            ">;"
        }
    .end annotation
.end field

.field public Oooo000:Z

.field public Oooo00O:I

.field public Oooo00o:F


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/bu$OooO00o;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p2, -0x1

    iput p2, p0, Lcom/ninja/engine/bu;->OooOo0:I

    iput p2, p0, Lcom/ninja/engine/bu;->OooOo0O:I

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/bu;->OooOo0o:I

    iput-boolean v0, p0, Lcom/ninja/engine/bu;->OooOoO0:Z

    const/16 v1, 0x9

    new-array v2, v1, [F

    iput-object v2, p0, Lcom/ninja/engine/bu;->OooOoO:[F

    new-array v1, v1, [F

    iput-object v1, p0, Lcom/ninja/engine/bu;->OooOoOO:[F

    const/16 v1, 0x10

    new-array v1, v1, [Lcom/ninja/engine/o00ooooO;

    iput-object v1, p0, Lcom/ninja/engine/bu;->OooOoo:[Lcom/ninja/engine/o00ooooO;

    iput v0, p0, Lcom/ninja/engine/bu;->OooOooO:I

    iput v0, p0, Lcom/ninja/engine/bu;->OooOooo:I

    iput-boolean v0, p0, Lcom/ninja/engine/bu;->Oooo000:Z

    iput p2, p0, Lcom/ninja/engine/bu;->Oooo00O:I

    const/4 p2, 0x0

    iput p2, p0, Lcom/ninja/engine/bu;->Oooo00o:F

    const/4 p2, 0x0

    iput-object p2, p0, Lcom/ninja/engine/bu;->Oooo0:Ljava/util/HashSet;

    iput-object p1, p0, Lcom/ninja/engine/bu;->OooOoo0:Lcom/ninja/engine/bu$OooO00o;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/ninja/engine/bu$OooO00o;)V
    .locals 4

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lcom/ninja/engine/bu;->OooOo0:I

    iput v0, p0, Lcom/ninja/engine/bu;->OooOo0O:I

    const/4 v1, 0x0

    iput v1, p0, Lcom/ninja/engine/bu;->OooOo0o:I

    iput-boolean v1, p0, Lcom/ninja/engine/bu;->OooOoO0:Z

    const/16 v2, 0x9

    new-array v3, v2, [F

    iput-object v3, p0, Lcom/ninja/engine/bu;->OooOoO:[F

    new-array v2, v2, [F

    iput-object v2, p0, Lcom/ninja/engine/bu;->OooOoOO:[F

    const/16 v2, 0x10

    new-array v2, v2, [Lcom/ninja/engine/o00ooooO;

    iput-object v2, p0, Lcom/ninja/engine/bu;->OooOoo:[Lcom/ninja/engine/o00ooooO;

    iput v1, p0, Lcom/ninja/engine/bu;->OooOooO:I

    iput v1, p0, Lcom/ninja/engine/bu;->OooOooo:I

    iput-boolean v1, p0, Lcom/ninja/engine/bu;->Oooo000:Z

    iput v0, p0, Lcom/ninja/engine/bu;->Oooo00O:I

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/bu;->Oooo00o:F

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/bu;->Oooo0:Ljava/util/HashSet;

    iput-object p1, p0, Lcom/ninja/engine/bu;->OooOo00:Ljava/lang/String;

    iput-object p2, p0, Lcom/ninja/engine/bu;->OooOoo0:Lcom/ninja/engine/bu$OooO00o;

    return-void
.end method

.method public static OooO0oo(Lcom/ninja/engine/bu$OooO00o;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    sget p1, Lcom/ninja/engine/bu;->OoooOOO:I

    .line 12
    .line 13
    :goto_0
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    const/4 v0, 0x1

    .line 26
    if-eqz p1, :cond_5

    .line 27
    .line 28
    if-eq p1, v0, :cond_4

    .line 29
    .line 30
    const/4 v1, 0x2

    .line 31
    if-eq p1, v1, :cond_3

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    if-eq p1, v1, :cond_2

    .line 35
    .line 36
    const/4 v1, 0x4

    .line 37
    if-ne p1, v1, :cond_1

    .line 38
    .line 39
    new-instance p0, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string p1, "V"

    .line 45
    .line 46
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    sget p1, Lcom/ninja/engine/bu;->OoooOoO:I

    .line 50
    .line 51
    add-int/2addr p1, v0

    .line 52
    sput p1, Lcom/ninja/engine/bu;->OoooOoO:I

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 56
    .line 57
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-direct {p1, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    throw p1

    .line 65
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string p1, "e"

    .line 71
    .line 72
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    sget p1, Lcom/ninja/engine/bu;->OoooOOO:I

    .line 76
    .line 77
    add-int/2addr p1, v0

    .line 78
    sput p1, Lcom/ninja/engine/bu;->OoooOOO:I

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    const-string p1, "S"

    .line 87
    .line 88
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    sget p1, Lcom/ninja/engine/bu;->o000oOoO:I

    .line 92
    .line 93
    add-int/2addr p1, v0

    .line 94
    sput p1, Lcom/ninja/engine/bu;->o000oOoO:I

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    const-string p1, "C"

    .line 103
    .line 104
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    sget p1, Lcom/ninja/engine/bu;->OoooOo0:I

    .line 108
    .line 109
    add-int/2addr p1, v0

    .line 110
    sput p1, Lcom/ninja/engine/bu;->OoooOo0:I

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_5
    new-instance p0, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 116
    .line 117
    .line 118
    const-string p1, "U"

    .line 119
    .line 120
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    sget p1, Lcom/ninja/engine/bu;->OoooOOo:I

    .line 124
    .line 125
    add-int/2addr p1, v0

    .line 126
    sput p1, Lcom/ninja/engine/bu;->OoooOOo:I

    .line 127
    .line 128
    goto :goto_0
.end method

.method public static OooOO0()V
    .locals 1

    .line 1
    sget v0, Lcom/ninja/engine/bu;->OoooOOO:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    sput v0, Lcom/ninja/engine/bu;->OoooOOO:I

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final OooO0OO(Lcom/ninja/engine/o00ooooO;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, Lcom/ninja/engine/bu;->OooOooO:I

    .line 3
    .line 4
    if-ge v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/bu;->OooOoo:[Lcom/ninja/engine/o00ooooO;

    .line 7
    .line 8
    aget-object v1, v1, v0

    .line 9
    .line 10
    if-ne v1, p1, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/bu;->OooOoo:[Lcom/ninja/engine/o00ooooO;

    .line 17
    .line 18
    array-length v2, v0

    .line 19
    if-lt v1, v2, :cond_2

    .line 20
    .line 21
    array-length v1, v0

    .line 22
    mul-int/lit8 v1, v1, 0x2

    .line 23
    .line 24
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, [Lcom/ninja/engine/o00ooooO;

    .line 29
    .line 30
    iput-object v0, p0, Lcom/ninja/engine/bu;->OooOoo:[Lcom/ninja/engine/o00ooooO;

    .line 31
    .line 32
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/bu;->OooOoo:[Lcom/ninja/engine/o00ooooO;

    .line 33
    .line 34
    iget v1, p0, Lcom/ninja/engine/bu;->OooOooO:I

    .line 35
    .line 36
    aput-object p1, v0, v1

    .line 37
    .line 38
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    iput v1, p0, Lcom/ninja/engine/bu;->OooOooO:I

    .line 41
    .line 42
    return-void
.end method

.method public OooO0Oo()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    const/16 v1, 0x9

    .line 3
    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/bu;->OooOoO:[F

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aput v2, v1, v0

    .line 10
    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void
.end method

.method public OooO0o()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/bu;->OooOo00:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o0(Lcom/ninja/engine/bu;)I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/bu;->OooOo0:I

    .line 2
    .line 3
    iget p1, p1, Lcom/ninja/engine/bu;->OooOo0:I

    .line 4
    .line 5
    sub-int/2addr v0, p1

    .line 6
    return v0
.end method

.method public final OooOO0O(Lcom/ninja/engine/o00ooooO;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/ninja/engine/bu;->OooOooO:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    if-ge v1, v0, :cond_2

    .line 5
    .line 6
    iget-object v2, p0, Lcom/ninja/engine/bu;->OooOoo:[Lcom/ninja/engine/o00ooooO;

    .line 7
    .line 8
    aget-object v2, v2, v1

    .line 9
    .line 10
    if-ne v2, p1, :cond_1

    .line 11
    .line 12
    :goto_1
    add-int/lit8 p1, v0, -0x1

    .line 13
    .line 14
    if-ge v1, p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/ninja/engine/bu;->OooOoo:[Lcom/ninja/engine/o00ooooO;

    .line 17
    .line 18
    add-int/lit8 v2, v1, 0x1

    .line 19
    .line 20
    aget-object v3, p1, v2

    .line 21
    .line 22
    aput-object v3, p1, v1

    .line 23
    .line 24
    move v1, v2

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    iget p1, p0, Lcom/ninja/engine/bu;->OooOooO:I

    .line 27
    .line 28
    add-int/lit8 p1, p1, -0x1

    .line 29
    .line 30
    iput p1, p0, Lcom/ninja/engine/bu;->OooOooO:I

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    return-void
.end method

.method public OooOO0o()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/bu;->OooOo00:Ljava/lang/String;

    .line 3
    .line 4
    sget-object v1, Lcom/ninja/engine/bu$OooO00o;->OooOo0o:Lcom/ninja/engine/bu$OooO00o;

    .line 5
    .line 6
    iput-object v1, p0, Lcom/ninja/engine/bu;->OooOoo0:Lcom/ninja/engine/bu$OooO00o;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput v1, p0, Lcom/ninja/engine/bu;->OooOo0o:I

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    iput v2, p0, Lcom/ninja/engine/bu;->OooOo0:I

    .line 13
    .line 14
    iput v2, p0, Lcom/ninja/engine/bu;->OooOo0O:I

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    iput v3, p0, Lcom/ninja/engine/bu;->OooOo:F

    .line 18
    .line 19
    iput-boolean v1, p0, Lcom/ninja/engine/bu;->OooOoO0:Z

    .line 20
    .line 21
    iput-boolean v1, p0, Lcom/ninja/engine/bu;->Oooo000:Z

    .line 22
    .line 23
    iput v2, p0, Lcom/ninja/engine/bu;->Oooo00O:I

    .line 24
    .line 25
    iput v3, p0, Lcom/ninja/engine/bu;->Oooo00o:F

    .line 26
    .line 27
    iget v2, p0, Lcom/ninja/engine/bu;->OooOooO:I

    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    :goto_0
    if-ge v4, v2, :cond_0

    .line 31
    .line 32
    iget-object v5, p0, Lcom/ninja/engine/bu;->OooOoo:[Lcom/ninja/engine/o00ooooO;

    .line 33
    .line 34
    aput-object v0, v5, v4

    .line 35
    .line 36
    add-int/lit8 v4, v4, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iput v1, p0, Lcom/ninja/engine/bu;->OooOooO:I

    .line 40
    .line 41
    iput v1, p0, Lcom/ninja/engine/bu;->OooOooo:I

    .line 42
    .line 43
    iput-boolean v1, p0, Lcom/ninja/engine/bu;->OooOOoo:Z

    .line 44
    .line 45
    iget-object v0, p0, Lcom/ninja/engine/bu;->OooOoOO:[F

    .line 46
    .line 47
    invoke-static {v0, v3}, Ljava/util/Arrays;->fill([FF)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public OooOOO(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/bu;->OooOo00:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public OooOOO0(Lcom/ninja/engine/o0O0OOo0;F)V
    .locals 3

    .line 1
    iput p2, p0, Lcom/ninja/engine/bu;->OooOo:F

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    iput-boolean p2, p0, Lcom/ninja/engine/bu;->OooOoO0:Z

    .line 5
    .line 6
    const/4 p2, 0x0

    .line 7
    iput-boolean p2, p0, Lcom/ninja/engine/bu;->Oooo000:Z

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    iput v0, p0, Lcom/ninja/engine/bu;->Oooo00O:I

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    iput v1, p0, Lcom/ninja/engine/bu;->Oooo00o:F

    .line 14
    .line 15
    iget v1, p0, Lcom/ninja/engine/bu;->OooOooO:I

    .line 16
    .line 17
    iput v0, p0, Lcom/ninja/engine/bu;->OooOo0O:I

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    :goto_0
    if-ge v0, v1, :cond_0

    .line 21
    .line 22
    iget-object v2, p0, Lcom/ninja/engine/bu;->OooOoo:[Lcom/ninja/engine/o00ooooO;

    .line 23
    .line 24
    aget-object v2, v2, v0

    .line 25
    .line 26
    invoke-virtual {v2, p1, p0, p2}, Lcom/ninja/engine/o00ooooO;->OooO0o(Lcom/ninja/engine/o0O0OOo0;Lcom/ninja/engine/bu;Z)V

    .line 27
    .line 28
    .line 29
    add-int/lit8 v0, v0, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iput p2, p0, Lcom/ninja/engine/bu;->OooOooO:I

    .line 33
    .line 34
    return-void
.end method

.method public OooOOOO(Lcom/ninja/engine/o0O0OOo0;Lcom/ninja/engine/bu;F)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/bu;->Oooo000:Z

    .line 3
    .line 4
    iget p2, p2, Lcom/ninja/engine/bu;->OooOo0:I

    .line 5
    .line 6
    iput p2, p0, Lcom/ninja/engine/bu;->Oooo00O:I

    .line 7
    .line 8
    iput p3, p0, Lcom/ninja/engine/bu;->Oooo00o:F

    .line 9
    .line 10
    iget p2, p0, Lcom/ninja/engine/bu;->OooOooO:I

    .line 11
    .line 12
    const/4 p3, -0x1

    .line 13
    iput p3, p0, Lcom/ninja/engine/bu;->OooOo0O:I

    .line 14
    .line 15
    const/4 p3, 0x0

    .line 16
    const/4 v0, 0x0

    .line 17
    :goto_0
    if-ge v0, p2, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/ninja/engine/bu;->OooOoo:[Lcom/ninja/engine/o00ooooO;

    .line 20
    .line 21
    aget-object v1, v1, v0

    .line 22
    .line 23
    invoke-virtual {v1, p1, p0, p3}, Lcom/ninja/engine/o00ooooO;->Oooo00O(Lcom/ninja/engine/o0O0OOo0;Lcom/ninja/engine/bu;Z)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput p3, p0, Lcom/ninja/engine/bu;->OooOooO:I

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/ninja/engine/o0O0OOo0;->OooOo()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public OooOOOo(Lcom/ninja/engine/bu$OooO00o;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/bu;->OooOoo0:Lcom/ninja/engine/bu$OooO00o;

    .line 2
    .line 3
    return-void
.end method

.method public final OooOOo(Lcom/ninja/engine/o0O0OOo0;Lcom/ninja/engine/o00ooooO;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/ninja/engine/bu;->OooOooO:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v0, :cond_0

    .line 6
    .line 7
    iget-object v3, p0, Lcom/ninja/engine/bu;->OooOoo:[Lcom/ninja/engine/o00ooooO;

    .line 8
    .line 9
    aget-object v3, v3, v2

    .line 10
    .line 11
    invoke-virtual {v3, p1, p2, v1}, Lcom/ninja/engine/o00ooooO;->OooO0o0(Lcom/ninja/engine/o0O0OOo0;Lcom/ninja/engine/o00ooooO;Z)V

    .line 12
    .line 13
    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iput v1, p0, Lcom/ninja/engine/bu;->OooOooO:I

    .line 18
    .line 19
    return-void
.end method

.method public OooOOo0()Ljava/lang/String;
    .locals 10

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string v1, "["

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v2, 0x1

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x1

    .line 23
    :goto_0
    iget-object v6, p0, Lcom/ninja/engine/bu;->OooOoO:[F

    .line 24
    .line 25
    array-length v6, v6

    .line 26
    if-ge v3, v6, :cond_4

    .line 27
    .line 28
    new-instance v6, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/ninja/engine/bu;->OooOoO:[F

    .line 37
    .line 38
    aget v0, v0, v3

    .line 39
    .line 40
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v6, p0, Lcom/ninja/engine/bu;->OooOoO:[F

    .line 48
    .line 49
    aget v7, v6, v3

    .line 50
    .line 51
    const/4 v8, 0x0

    .line 52
    cmpl-float v9, v7, v8

    .line 53
    .line 54
    if-lez v9, :cond_0

    .line 55
    .line 56
    const/4 v4, 0x0

    .line 57
    goto :goto_1

    .line 58
    :cond_0
    cmpg-float v9, v7, v8

    .line 59
    .line 60
    if-gez v9, :cond_1

    .line 61
    .line 62
    const/4 v4, 0x1

    .line 63
    :cond_1
    :goto_1
    cmpl-float v7, v7, v8

    .line 64
    .line 65
    if-eqz v7, :cond_2

    .line 66
    .line 67
    const/4 v5, 0x0

    .line 68
    :cond_2
    array-length v6, v6

    .line 69
    sub-int/2addr v6, v2

    .line 70
    if-ge v3, v6, :cond_3

    .line 71
    .line 72
    new-instance v6, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v0, ", "

    .line 81
    .line 82
    :goto_2
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    goto :goto_3

    .line 90
    :cond_3
    new-instance v6, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v0, "] "

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_4
    if-eqz v4, :cond_5

    .line 105
    .line 106
    new-instance v1, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    const-string v0, " (-)"

    .line 115
    .line 116
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    :cond_5
    if-eqz v5, :cond_6

    .line 124
    .line 125
    new-instance v1, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string v0, " (*)"

    .line 134
    .line 135
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    :cond_6
    return-object v0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/ninja/engine/bu;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/bu;->OooO0o0(Lcom/ninja/engine/bu;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/bu;->OooOo00:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/bu;->OooOo00:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    :goto_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget v1, p0, Lcom/ninja/engine/bu;->OooOo0:I

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :goto_1
    return-object v0
.end method
