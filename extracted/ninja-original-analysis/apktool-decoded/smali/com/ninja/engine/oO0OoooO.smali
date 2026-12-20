.class public Lcom/ninja/engine/oO0OoooO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oO0OoooO$OooO0Oo;,
        Lcom/ninja/engine/oO0OoooO$OooO0o0;,
        Lcom/ninja/engine/oO0OoooO$OooO0oO;,
        Lcom/ninja/engine/oO0OoooO$OooO0oo;,
        Lcom/ninja/engine/oO0OoooO$OooO0OO;,
        Lcom/ninja/engine/oO0OoooO$OooO0O0;,
        Lcom/ninja/engine/oO0OoooO$OooO00o;,
        Lcom/ninja/engine/oO0OoooO$OooO0o;
    }
.end annotation


# static fields
.field public static final Oooo0O0:Lcom/ninja/engine/oO0OoooO;

.field public static Oooo0OO:I

.field public static Oooo0o0:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/ninja/engine/oO0OoooO$OooO0OO;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public OooO:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

.field public final OooO00o:Ljava/lang/String;

.field public OooO0O0:Ljava/lang/String;

.field public OooO0OO:Ljava/lang/String;

.field public OooO0Oo:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

.field public OooO0o:Lcom/ninja/engine/oO0OoooO$OooO0oO;

.field public OooO0o0:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

.field public OooO0oO:Lcom/ninja/engine/oO0OoooO$OooO0oO;

.field public OooO0oo:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

.field public OooOO0:Lcom/ninja/engine/oO0OoooO$OooO0oO;

.field public OooOO0O:I

.field public OooOO0o:I

.field public OooOOO:F

.field public OooOOO0:F

.field public OooOOOO:Ljava/lang/String;

.field public OooOOOo:Ljava/lang/String;

.field public OooOOo:F

.field public OooOOo0:I

.field public OooOOoo:I

.field public OooOo:Lcom/ninja/engine/oO0OoooO$OooO0OO;

.field public OooOo0:F

.field public OooOo00:I

.field public OooOo0O:F

.field public OooOo0o:Lcom/ninja/engine/oO0OoooO$OooO0OO;

.field public OooOoO:Lcom/ninja/engine/oO0OoooO$OooO0O0;

.field public OooOoO0:Lcom/ninja/engine/oO0OoooO$OooO0O0;

.field public OooOoOO:I

.field public OooOoo:I

.field public OooOoo0:I

.field public OooOooO:I

.field public OooOooo:F

.field public Oooo0:Z

.field public Oooo000:F

.field public Oooo00O:[Ljava/lang/String;

.field public Oooo00o:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/oO0OoooO;

    .line 2
    .line 3
    const-string v1, "parent"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/oO0OoooO;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/ninja/engine/oO0OoooO;->Oooo0O0:Lcom/ninja/engine/oO0OoooO;

    .line 9
    .line 10
    const/high16 v0, -0x80000000

    .line 11
    .line 12
    sput v0, Lcom/ninja/engine/oO0OoooO;->Oooo0OO:I

    .line 13
    .line 14
    new-instance v0, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/ninja/engine/oO0OoooO;->Oooo0o0:Ljava/util/Map;

    .line 20
    .line 21
    sget-object v1, Lcom/ninja/engine/oO0OoooO$OooO0OO;->OooOOoo:Lcom/ninja/engine/oO0OoooO$OooO0OO;

    .line 22
    .line 23
    const-string v2, "spread"

    .line 24
    .line 25
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    sget-object v0, Lcom/ninja/engine/oO0OoooO;->Oooo0o0:Ljava/util/Map;

    .line 29
    .line 30
    sget-object v1, Lcom/ninja/engine/oO0OoooO$OooO0OO;->OooOo00:Lcom/ninja/engine/oO0OoooO$OooO0OO;

    .line 31
    .line 32
    const-string v2, "spread_inside"

    .line 33
    .line 34
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    sget-object v0, Lcom/ninja/engine/oO0OoooO;->Oooo0o0:Ljava/util/Map;

    .line 38
    .line 39
    sget-object v1, Lcom/ninja/engine/oO0OoooO$OooO0OO;->OooOo0:Lcom/ninja/engine/oO0OoooO$OooO0OO;

    .line 40
    .line 41
    const-string v2, "packed"

    .line 42
    .line 43
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooO0O0:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooO0OO:Ljava/lang/String;

    .line 8
    .line 9
    new-instance v1, Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 10
    .line 11
    sget-object v2, Lcom/ninja/engine/oO0OoooO$OooO0o0;->OooOOoo:Lcom/ninja/engine/oO0OoooO$OooO0o0;

    .line 12
    .line 13
    invoke-direct {v1, p0, v2}, Lcom/ninja/engine/oO0OoooO$OooO0Oo;-><init>(Lcom/ninja/engine/oO0OoooO;Lcom/ninja/engine/oO0OoooO$OooO0o0;)V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooO0Oo:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 17
    .line 18
    new-instance v1, Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 19
    .line 20
    sget-object v2, Lcom/ninja/engine/oO0OoooO$OooO0o0;->OooOo00:Lcom/ninja/engine/oO0OoooO$OooO0o0;

    .line 21
    .line 22
    invoke-direct {v1, p0, v2}, Lcom/ninja/engine/oO0OoooO$OooO0Oo;-><init>(Lcom/ninja/engine/oO0OoooO;Lcom/ninja/engine/oO0OoooO$OooO0o0;)V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooO0o0:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 26
    .line 27
    new-instance v1, Lcom/ninja/engine/oO0OoooO$OooO0oO;

    .line 28
    .line 29
    sget-object v2, Lcom/ninja/engine/oO0OoooO$OooO0oo;->OooOOoo:Lcom/ninja/engine/oO0OoooO$OooO0oo;

    .line 30
    .line 31
    invoke-direct {v1, p0, v2}, Lcom/ninja/engine/oO0OoooO$OooO0oO;-><init>(Lcom/ninja/engine/oO0OoooO;Lcom/ninja/engine/oO0OoooO$OooO0oo;)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooO0o:Lcom/ninja/engine/oO0OoooO$OooO0oO;

    .line 35
    .line 36
    new-instance v1, Lcom/ninja/engine/oO0OoooO$OooO0oO;

    .line 37
    .line 38
    sget-object v2, Lcom/ninja/engine/oO0OoooO$OooO0oo;->OooOo00:Lcom/ninja/engine/oO0OoooO$OooO0oo;

    .line 39
    .line 40
    invoke-direct {v1, p0, v2}, Lcom/ninja/engine/oO0OoooO$OooO0oO;-><init>(Lcom/ninja/engine/oO0OoooO;Lcom/ninja/engine/oO0OoooO$OooO0oo;)V

    .line 41
    .line 42
    .line 43
    iput-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooO0oO:Lcom/ninja/engine/oO0OoooO$OooO0oO;

    .line 44
    .line 45
    new-instance v1, Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 46
    .line 47
    sget-object v2, Lcom/ninja/engine/oO0OoooO$OooO0o0;->OooOo0:Lcom/ninja/engine/oO0OoooO$OooO0o0;

    .line 48
    .line 49
    invoke-direct {v1, p0, v2}, Lcom/ninja/engine/oO0OoooO$OooO0Oo;-><init>(Lcom/ninja/engine/oO0OoooO;Lcom/ninja/engine/oO0OoooO$OooO0o0;)V

    .line 50
    .line 51
    .line 52
    iput-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooO0oo:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 53
    .line 54
    new-instance v1, Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 55
    .line 56
    sget-object v2, Lcom/ninja/engine/oO0OoooO$OooO0o0;->OooOo0O:Lcom/ninja/engine/oO0OoooO$OooO0o0;

    .line 57
    .line 58
    invoke-direct {v1, p0, v2}, Lcom/ninja/engine/oO0OoooO$OooO0Oo;-><init>(Lcom/ninja/engine/oO0OoooO;Lcom/ninja/engine/oO0OoooO$OooO0o0;)V

    .line 59
    .line 60
    .line 61
    iput-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooO:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 62
    .line 63
    new-instance v1, Lcom/ninja/engine/oO0OoooO$OooO0oO;

    .line 64
    .line 65
    sget-object v2, Lcom/ninja/engine/oO0OoooO$OooO0oo;->OooOo0:Lcom/ninja/engine/oO0OoooO$OooO0oo;

    .line 66
    .line 67
    invoke-direct {v1, p0, v2}, Lcom/ninja/engine/oO0OoooO$OooO0oO;-><init>(Lcom/ninja/engine/oO0OoooO;Lcom/ninja/engine/oO0OoooO$OooO0oo;)V

    .line 68
    .line 69
    .line 70
    iput-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOO0:Lcom/ninja/engine/oO0OoooO$OooO0oO;

    .line 71
    .line 72
    sget v1, Lcom/ninja/engine/oO0OoooO;->Oooo0OO:I

    .line 73
    .line 74
    iput v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOO0O:I

    .line 75
    .line 76
    iput v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOO0o:I

    .line 77
    .line 78
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 79
    .line 80
    iput v2, p0, Lcom/ninja/engine/oO0OoooO;->OooOOO0:F

    .line 81
    .line 82
    iput v2, p0, Lcom/ninja/engine/oO0OoooO;->OooOOO:F

    .line 83
    .line 84
    iput-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOOOO:Ljava/lang/String;

    .line 85
    .line 86
    iput-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOOOo:Ljava/lang/String;

    .line 87
    .line 88
    const/high16 v3, -0x80000000

    .line 89
    .line 90
    iput v3, p0, Lcom/ninja/engine/oO0OoooO;->OooOOo0:I

    .line 91
    .line 92
    iput v2, p0, Lcom/ninja/engine/oO0OoooO;->OooOOo:F

    .line 93
    .line 94
    iput v3, p0, Lcom/ninja/engine/oO0OoooO;->OooOOoo:I

    .line 95
    .line 96
    iput v3, p0, Lcom/ninja/engine/oO0OoooO;->OooOo00:I

    .line 97
    .line 98
    iput v2, p0, Lcom/ninja/engine/oO0OoooO;->OooOo0:F

    .line 99
    .line 100
    iput v2, p0, Lcom/ninja/engine/oO0OoooO;->OooOo0O:F

    .line 101
    .line 102
    iput-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOo0o:Lcom/ninja/engine/oO0OoooO$OooO0OO;

    .line 103
    .line 104
    iput-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOo:Lcom/ninja/engine/oO0OoooO$OooO0OO;

    .line 105
    .line 106
    iput-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOoO0:Lcom/ninja/engine/oO0OoooO$OooO0O0;

    .line 107
    .line 108
    iput-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOoO:Lcom/ninja/engine/oO0OoooO$OooO0O0;

    .line 109
    .line 110
    iput v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoOO:I

    .line 111
    .line 112
    iput v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoo0:I

    .line 113
    .line 114
    iput v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoo:I

    .line 115
    .line 116
    iput v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOooO:I

    .line 117
    .line 118
    iput v2, p0, Lcom/ninja/engine/oO0OoooO;->OooOooo:F

    .line 119
    .line 120
    iput v2, p0, Lcom/ninja/engine/oO0OoooO;->Oooo000:F

    .line 121
    .line 122
    iput-object v0, p0, Lcom/ninja/engine/oO0OoooO;->Oooo00O:[Ljava/lang/String;

    .line 123
    .line 124
    const/4 v0, 0x0

    .line 125
    iput-boolean v0, p0, Lcom/ninja/engine/oO0OoooO;->Oooo00o:Z

    .line 126
    .line 127
    iput-boolean v0, p0, Lcom/ninja/engine/oO0OoooO;->Oooo0:Z

    .line 128
    .line 129
    iput-object p1, p0, Lcom/ninja/engine/oO0OoooO;->OooO00o:Ljava/lang/String;

    .line 130
    .line 131
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/oO0OoooO;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oO0OoooO;->OooO00o:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public OooO()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOOOO:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0(Ljava/lang/StringBuilder;Ljava/lang/String;F)V
    .locals 1

    .line 1
    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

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
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p2, ":"

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string p2, ",\n"

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public OooO0OO([Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "["

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    array-length v2, p1

    .line 10
    if-ge v1, v2, :cond_1

    .line 11
    .line 12
    const-string v2, "\'"

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    move-object v3, v2

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const-string v3, ",\'"

    .line 19
    .line 20
    :goto_1
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    aget-object v3, p1, v1

    .line 24
    .line 25
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const-string p1, "]"

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method public OooO0Oo()Lcom/ninja/engine/oO0OoooO$OooO0oO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOO0:Lcom/ninja/engine/oO0OoooO$OooO0oO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOOo:F

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o0()Lcom/ninja/engine/oO0OoooO$OooO0oO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooO0oO:Lcom/ninja/engine/oO0OoooO$OooO0oO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oO()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOOOo:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOOo0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOOoo:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0O()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOo00:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0o()Lcom/ninja/engine/oO0OoooO$OooO0Oo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooO:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOO()Lcom/ninja/engine/oO0OoooO$OooO0O0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOoO:Lcom/ninja/engine/oO0OoooO$OooO0O0;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOO0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOO0o:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOOO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOoo0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOOo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOooO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOo()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOOO0:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOOo0()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0OoooO;->Oooo000:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOOoo()Lcom/ninja/engine/oO0OoooO$OooO0OO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOo0o:Lcom/ninja/engine/oO0OoooO$OooO0OO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo()Lcom/ninja/engine/oO0OoooO$OooO0Oo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooO0oo:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo0()Lcom/ninja/engine/oO0OoooO$OooO0Oo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooO0Oo:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo00()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOo0O:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOo0O()[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->Oooo00O:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo0o()Lcom/ninja/engine/oO0OoooO$OooO0Oo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooO0o0:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOoO()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOOO:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOoO0()Lcom/ninja/engine/oO0OoooO$OooO0oO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooO0o:Lcom/ninja/engine/oO0OoooO$OooO0oO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOoOO()Lcom/ninja/engine/oO0OoooO$OooO0OO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOo:Lcom/ninja/engine/oO0OoooO$OooO0OO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOoo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOO0O:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOoo0()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOo0:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOooO()Lcom/ninja/engine/oO0OoooO$OooO0O0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOoO0:Lcom/ninja/engine/oO0OoooO$OooO0O0;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOooo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOoOO:I

    .line 2
    .line 3
    return v0
.end method

.method public Oooo(Lcom/ninja/engine/oO0OoooO$OooO0Oo;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oO0OoooO;->OoooO00(Lcom/ninja/engine/oO0OoooO$OooO0Oo;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public Oooo0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oO0OoooO;->Oooo00o:Z

    .line 2
    .line 3
    return v0
.end method

.method public Oooo000()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOoo:I

    .line 2
    .line 3
    return v0
.end method

.method public Oooo00O()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOooo:F

    .line 2
    .line 3
    return v0
.end method

.method public Oooo00o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oO0OoooO;->Oooo0:Z

    .line 2
    .line 3
    return v0
.end method

.method public Oooo0O0(Lcom/ninja/engine/oO0OoooO$OooO0oO;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oO0OoooO;->Oooo0OO(Lcom/ninja/engine/oO0OoooO$OooO0oO;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public Oooo0OO(Lcom/ninja/engine/oO0OoooO$OooO0oO;I)V
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/oO0OoooO;->Oooo0o0(Lcom/ninja/engine/oO0OoooO$OooO0oO;II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo0o(Lcom/ninja/engine/oO0OoooO$OooO0oO;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oO0OoooO;->Oooo0oO(Lcom/ninja/engine/oO0OoooO$OooO0oO;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public Oooo0o0(Lcom/ninja/engine/oO0OoooO$OooO0oO;II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooOO0:Lcom/ninja/engine/oO0OoooO$OooO0oO;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0O0:Lcom/ninja/engine/oO0OoooO$OooO00o;

    .line 4
    .line 5
    iput p2, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0OO:I

    .line 6
    .line 7
    iput p3, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0Oo:I

    .line 8
    .line 9
    return-void
.end method

.method public Oooo0oO(Lcom/ninja/engine/oO0OoooO$OooO0oO;I)V
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/oO0OoooO;->Oooo0oo(Lcom/ninja/engine/oO0OoooO$OooO0oO;II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo0oo(Lcom/ninja/engine/oO0OoooO$OooO0oO;II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooO0oO:Lcom/ninja/engine/oO0OoooO$OooO0oO;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0O0:Lcom/ninja/engine/oO0OoooO$OooO00o;

    .line 4
    .line 5
    iput p2, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0OO:I

    .line 6
    .line 7
    iput p3, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0Oo:I

    .line 8
    .line 9
    return-void
.end method

.method public OoooO(Lcom/ninja/engine/oO0OoooO$OooO0Oo;I)V
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/oO0OoooO;->OoooOO0(Lcom/ninja/engine/oO0OoooO$OooO0Oo;II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OoooO0(Lcom/ninja/engine/oO0OoooO$OooO0Oo;II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooO:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0O0:Lcom/ninja/engine/oO0OoooO$OooO00o;

    .line 4
    .line 5
    iput p2, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0OO:I

    .line 6
    .line 7
    iput p3, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0Oo:I

    .line 8
    .line 9
    return-void
.end method

.method public OoooO00(Lcom/ninja/engine/oO0OoooO$OooO0Oo;I)V
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/oO0OoooO;->OoooO0(Lcom/ninja/engine/oO0OoooO$OooO0Oo;II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OoooO0O(Lcom/ninja/engine/oO0OoooO$OooO0Oo;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oO0OoooO;->OoooO(Lcom/ninja/engine/oO0OoooO$OooO0Oo;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public OoooOO0(Lcom/ninja/engine/oO0OoooO$OooO0Oo;II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooO0Oo:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0O0:Lcom/ninja/engine/oO0OoooO$OooO00o;

    .line 4
    .line 5
    iput p2, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0OO:I

    .line 6
    .line 7
    iput p3, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0Oo:I

    .line 8
    .line 9
    return-void
.end method

.method public OoooOOO(Lcom/ninja/engine/oO0OoooO$OooO0Oo;I)V
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/oO0OoooO;->OoooOOo(Lcom/ninja/engine/oO0OoooO$OooO0Oo;II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OoooOOo(Lcom/ninja/engine/oO0OoooO$OooO0Oo;II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooO0o0:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0O0:Lcom/ninja/engine/oO0OoooO$OooO00o;

    .line 4
    .line 5
    iput p2, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0OO:I

    .line 6
    .line 7
    iput p3, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0Oo:I

    .line 8
    .line 9
    return-void
.end method

.method public OoooOo0(Lcom/ninja/engine/oO0OoooO$OooO0Oo;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oO0OoooO;->OoooOoO(Lcom/ninja/engine/oO0OoooO$OooO0Oo;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public OoooOoO(Lcom/ninja/engine/oO0OoooO$OooO0Oo;I)V
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/oO0OoooO;->OoooOoo(Lcom/ninja/engine/oO0OoooO$OooO0Oo;II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OoooOoo(Lcom/ninja/engine/oO0OoooO$OooO0Oo;II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooO0oo:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0O0:Lcom/ninja/engine/oO0OoooO$OooO00o;

    .line 4
    .line 5
    iput p2, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0OO:I

    .line 6
    .line 7
    iput p3, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0Oo:I

    .line 8
    .line 9
    return-void
.end method

.method public Ooooo00(Lcom/ninja/engine/oO0OoooO$OooO0oO;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oO0OoooO;->Ooooo0o(Lcom/ninja/engine/oO0OoooO$OooO0oO;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public Ooooo0o(Lcom/ninja/engine/oO0OoooO$OooO0oO;I)V
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/oO0OoooO;->OooooO0(Lcom/ninja/engine/oO0OoooO$OooO0oO;II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooooO0(Lcom/ninja/engine/oO0OoooO$OooO0oO;II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO;->OooO0o:Lcom/ninja/engine/oO0OoooO$OooO0oO;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0O0:Lcom/ninja/engine/oO0OoooO$OooO00o;

    .line 4
    .line 5
    iput p2, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0OO:I

    .line 6
    .line 7
    iput p3, v0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0Oo:I

    .line 8
    .line 9
    return-void
.end method

.method public OooooOO(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOo:F

    .line 2
    .line 3
    return-void
.end method

.method public OooooOo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOOo:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public Oooooo(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/oO0OoooO;->Oooo0:Z

    .line 2
    .line 3
    return-void
.end method

.method public Oooooo0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOo0:I

    .line 2
    .line 3
    return-void
.end method

.method public OoooooO(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/oO0OoooO;->Oooo00o:Z

    .line 2
    .line 3
    return-void
.end method

.method public Ooooooo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOOO:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public o000OOo(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOooo:F

    .line 2
    .line 3
    return-void
.end method

.method public o000oOoO(Lcom/ninja/engine/oO0OoooO$OooO0Oo;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oO0OoooO;->OoooOOO(Lcom/ninja/engine/oO0OoooO$OooO0Oo;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public o00O0O(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOO0o:I

    .line 2
    .line 3
    return-void
.end method

.method public o00Oo0(Lcom/ninja/engine/oO0OoooO$OooO0O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoO:Lcom/ninja/engine/oO0OoooO$OooO0O0;

    .line 2
    .line 3
    return-void
.end method

.method public o00Ooo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoo0:I

    .line 2
    .line 3
    return-void
.end method

.method public o00o0O(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOooO:I

    .line 2
    .line 3
    return-void
.end method

.method public o00oO0O(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOo0O:F

    .line 2
    .line 3
    return-void
.end method

.method public o00oO0o(Lcom/ninja/engine/oO0OoooO$OooO0OO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOo0o:Lcom/ninja/engine/oO0OoooO$OooO0OO;

    .line 2
    .line 3
    return-void
.end method

.method public o00ooo(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0OoooO;->Oooo000:F

    .line 2
    .line 3
    return-void
.end method

.method public o0O0O00(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoo:I

    .line 2
    .line 3
    return-void
.end method

.method public o0OO00O(Lcom/ninja/engine/oO0OoooO$OooO0O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoO0:Lcom/ninja/engine/oO0OoooO$OooO0O0;

    .line 2
    .line 3
    return-void
.end method

.method public o0OOO0o(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOo0:F

    .line 2
    .line 3
    return-void
.end method

.method public o0Oo0oo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOO0O:I

    .line 2
    .line 3
    return-void
.end method

.method public o0OoOo0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOoo:I

    .line 2
    .line 3
    return-void
.end method

.method public o0ooOO0([Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0OoooO;->Oooo00O:[Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public o0ooOOo(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOO:F

    .line 2
    .line 3
    return-void
.end method

.method public o0ooOoO(Lcom/ninja/engine/oO0OoooO$OooO0OO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOo:Lcom/ninja/engine/oO0OoooO$OooO0OO;

    .line 2
    .line 3
    return-void
.end method

.method public oo000o(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOO0:F

    .line 2
    .line 3
    return-void
.end method

.method public oo0o0Oo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoOO:I

    .line 2
    .line 3
    return-void
.end method

.method public ooOO(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0OoooO;->OooOo00:I

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 11

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lcom/ninja/engine/oO0OoooO;->OooO00o:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v2, ":{\n"

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooO0Oo:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO00o(Ljava/lang/StringBuilder;)V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooO0o0:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 31
    .line 32
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO00o(Ljava/lang/StringBuilder;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooO0o:Lcom/ninja/engine/oO0OoooO$OooO0oO;

    .line 36
    .line 37
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO00o(Ljava/lang/StringBuilder;)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooO0oO:Lcom/ninja/engine/oO0OoooO$OooO0oO;

    .line 41
    .line 42
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO00o(Ljava/lang/StringBuilder;)V

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooO0oo:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO00o(Ljava/lang/StringBuilder;)V

    .line 48
    .line 49
    .line 50
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooO:Lcom/ninja/engine/oO0OoooO$OooO0Oo;

    .line 51
    .line 52
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO00o(Ljava/lang/StringBuilder;)V

    .line 53
    .line 54
    .line 55
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOO0:Lcom/ninja/engine/oO0OoooO$OooO0oO;

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO00o(Ljava/lang/StringBuilder;)V

    .line 58
    .line 59
    .line 60
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOO0O:I

    .line 61
    .line 62
    sget v2, Lcom/ninja/engine/oO0OoooO;->Oooo0OO:I

    .line 63
    .line 64
    const-string v3, ",\n"

    .line 65
    .line 66
    if-eq v1, v2, :cond_0

    .line 67
    .line 68
    const-string v1, "width:"

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOO0O:I

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    :cond_0
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOO0o:I

    .line 82
    .line 83
    sget v2, Lcom/ninja/engine/oO0OoooO;->Oooo0OO:I

    .line 84
    .line 85
    if-eq v1, v2, :cond_1

    .line 86
    .line 87
    const-string v1, "height:"

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOO0o:I

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    :cond_1
    const-string v1, "horizontalBias"

    .line 101
    .line 102
    iget v2, p0, Lcom/ninja/engine/oO0OoooO;->OooOOO0:F

    .line 103
    .line 104
    invoke-virtual {p0, v0, v1, v2}, Lcom/ninja/engine/oO0OoooO;->OooO0O0(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 105
    .line 106
    .line 107
    const-string v1, "verticalBias"

    .line 108
    .line 109
    iget v2, p0, Lcom/ninja/engine/oO0OoooO;->OooOOO:F

    .line 110
    .line 111
    invoke-virtual {p0, v0, v1, v2}, Lcom/ninja/engine/oO0OoooO;->OooO0O0(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 112
    .line 113
    .line 114
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOOO:Ljava/lang/String;

    .line 115
    .line 116
    const-string v2, "\',\n"

    .line 117
    .line 118
    if-eqz v1, :cond_2

    .line 119
    .line 120
    const-string v1, "dimensionRatio:\'"

    .line 121
    .line 122
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOOO:Ljava/lang/String;

    .line 126
    .line 127
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOOo:Ljava/lang/String;

    .line 134
    .line 135
    const-string v4, "\'"

    .line 136
    .line 137
    if-eqz v1, :cond_7

    .line 138
    .line 139
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOo:F

    .line 140
    .line 141
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    const/high16 v5, -0x80000000

    .line 146
    .line 147
    if-eqz v1, :cond_3

    .line 148
    .line 149
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOo0:I

    .line 150
    .line 151
    if-eq v1, v5, :cond_7

    .line 152
    .line 153
    :cond_3
    const-string v1, "circular:[\'"

    .line 154
    .line 155
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOOo:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOo:F

    .line 167
    .line 168
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    const-string v6, ","

    .line 173
    .line 174
    if-nez v1, :cond_4

    .line 175
    .line 176
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOo:F

    .line 180
    .line 181
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    :cond_4
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOo0:I

    .line 185
    .line 186
    if-eq v1, v5, :cond_6

    .line 187
    .line 188
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOo:F

    .line 189
    .line 190
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    if-eqz v1, :cond_5

    .line 195
    .line 196
    const-string v1, ",0,"

    .line 197
    .line 198
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    :goto_0
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOOo0:I

    .line 202
    .line 203
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    goto :goto_1

    .line 207
    :cond_5
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    goto :goto_0

    .line 211
    :cond_6
    :goto_1
    const-string v1, "],\n"

    .line 212
    .line 213
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    :cond_7
    const-string v1, "verticalWeight"

    .line 217
    .line 218
    iget v5, p0, Lcom/ninja/engine/oO0OoooO;->OooOo0:F

    .line 219
    .line 220
    invoke-virtual {p0, v0, v1, v5}, Lcom/ninja/engine/oO0OoooO;->OooO0O0(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 221
    .line 222
    .line 223
    const-string v1, "horizontalWeight"

    .line 224
    .line 225
    iget v5, p0, Lcom/ninja/engine/oO0OoooO;->OooOo0O:F

    .line 226
    .line 227
    invoke-virtual {p0, v0, v1, v5}, Lcom/ninja/engine/oO0OoooO;->OooO0O0(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 228
    .line 229
    .line 230
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOo0o:Lcom/ninja/engine/oO0OoooO$OooO0OO;

    .line 231
    .line 232
    if-eqz v1, :cond_8

    .line 233
    .line 234
    const-string v1, "horizontalChainStyle:\'"

    .line 235
    .line 236
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    sget-object v1, Lcom/ninja/engine/oO0OoooO;->Oooo0o0:Ljava/util/Map;

    .line 240
    .line 241
    iget-object v5, p0, Lcom/ninja/engine/oO0OoooO;->OooOo0o:Lcom/ninja/engine/oO0OoooO$OooO0OO;

    .line 242
    .line 243
    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    check-cast v1, Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    :cond_8
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOo:Lcom/ninja/engine/oO0OoooO$OooO0OO;

    .line 256
    .line 257
    if-eqz v1, :cond_9

    .line 258
    .line 259
    const-string v1, "verticalChainStyle:\'"

    .line 260
    .line 261
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    sget-object v1, Lcom/ninja/engine/oO0OoooO;->Oooo0o0:Ljava/util/Map;

    .line 265
    .line 266
    iget-object v5, p0, Lcom/ninja/engine/oO0OoooO;->OooOo:Lcom/ninja/engine/oO0OoooO$OooO0OO;

    .line 267
    .line 268
    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    check-cast v1, Ljava/lang/String;

    .line 273
    .line 274
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    :cond_9
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoO0:Lcom/ninja/engine/oO0OoooO$OooO0O0;

    .line 281
    .line 282
    const-string v5, ",min:"

    .line 283
    .line 284
    const-string v6, ",max:"

    .line 285
    .line 286
    const-string v7, "width:\'"

    .line 287
    .line 288
    const-string v8, "},\n"

    .line 289
    .line 290
    if-eqz v1, :cond_d

    .line 291
    .line 292
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoOO:I

    .line 293
    .line 294
    sget v9, Lcom/ninja/engine/oO0OoooO;->Oooo0OO:I

    .line 295
    .line 296
    if-ne v1, v9, :cond_a

    .line 297
    .line 298
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoo:I

    .line 299
    .line 300
    if-ne v1, v9, :cond_a

    .line 301
    .line 302
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoO0:Lcom/ninja/engine/oO0OoooO$OooO0O0;

    .line 306
    .line 307
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    goto :goto_2

    .line 322
    :cond_a
    const-string v1, "width:{value:\'"

    .line 323
    .line 324
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoO0:Lcom/ninja/engine/oO0OoooO$OooO0O0;

    .line 328
    .line 329
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoOO:I

    .line 344
    .line 345
    sget v9, Lcom/ninja/engine/oO0OoooO;->Oooo0OO:I

    .line 346
    .line 347
    if-eq v1, v9, :cond_b

    .line 348
    .line 349
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoOO:I

    .line 353
    .line 354
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    :cond_b
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoo:I

    .line 358
    .line 359
    sget v9, Lcom/ninja/engine/oO0OoooO;->Oooo0OO:I

    .line 360
    .line 361
    if-eq v1, v9, :cond_c

    .line 362
    .line 363
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 364
    .line 365
    .line 366
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoo:I

    .line 367
    .line 368
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 369
    .line 370
    .line 371
    :cond_c
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 372
    .line 373
    .line 374
    :cond_d
    :goto_2
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoO:Lcom/ninja/engine/oO0OoooO$OooO0O0;

    .line 375
    .line 376
    const-string v9, "height:\'"

    .line 377
    .line 378
    if-eqz v1, :cond_11

    .line 379
    .line 380
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoo0:I

    .line 381
    .line 382
    sget v10, Lcom/ninja/engine/oO0OoooO;->Oooo0OO:I

    .line 383
    .line 384
    if-ne v1, v10, :cond_e

    .line 385
    .line 386
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOooO:I

    .line 387
    .line 388
    if-ne v1, v10, :cond_e

    .line 389
    .line 390
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 391
    .line 392
    .line 393
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoO:Lcom/ninja/engine/oO0OoooO$OooO0O0;

    .line 394
    .line 395
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v1

    .line 399
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 404
    .line 405
    .line 406
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 407
    .line 408
    .line 409
    goto :goto_3

    .line 410
    :cond_e
    const-string v1, "height:{value:\'"

    .line 411
    .line 412
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 413
    .line 414
    .line 415
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoO:Lcom/ninja/engine/oO0OoooO$OooO0O0;

    .line 416
    .line 417
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v1

    .line 421
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v1

    .line 425
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 426
    .line 427
    .line 428
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 429
    .line 430
    .line 431
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoo0:I

    .line 432
    .line 433
    sget v2, Lcom/ninja/engine/oO0OoooO;->Oooo0OO:I

    .line 434
    .line 435
    if-eq v1, v2, :cond_f

    .line 436
    .line 437
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 438
    .line 439
    .line 440
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOoo0:I

    .line 441
    .line 442
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 443
    .line 444
    .line 445
    :cond_f
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOooO:I

    .line 446
    .line 447
    sget v2, Lcom/ninja/engine/oO0OoooO;->Oooo0OO:I

    .line 448
    .line 449
    if-eq v1, v2, :cond_10

    .line 450
    .line 451
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 452
    .line 453
    .line 454
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOooO:I

    .line 455
    .line 456
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 457
    .line 458
    .line 459
    :cond_10
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 460
    .line 461
    .line 462
    :cond_11
    :goto_3
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOooo:F

    .line 463
    .line 464
    float-to-double v1, v1

    .line 465
    invoke-static {v1, v2}, Ljava/lang/Double;->isNaN(D)Z

    .line 466
    .line 467
    .line 468
    move-result v1

    .line 469
    const-string v2, "%\',\n"

    .line 470
    .line 471
    if-nez v1, :cond_12

    .line 472
    .line 473
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 474
    .line 475
    .line 476
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->OooOooo:F

    .line 477
    .line 478
    float-to-int v1, v1

    .line 479
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 480
    .line 481
    .line 482
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 483
    .line 484
    .line 485
    :cond_12
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->Oooo000:F

    .line 486
    .line 487
    float-to-double v4, v1

    .line 488
    invoke-static {v4, v5}, Ljava/lang/Double;->isNaN(D)Z

    .line 489
    .line 490
    .line 491
    move-result v1

    .line 492
    if-nez v1, :cond_13

    .line 493
    .line 494
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 495
    .line 496
    .line 497
    iget v1, p0, Lcom/ninja/engine/oO0OoooO;->Oooo000:F

    .line 498
    .line 499
    float-to-int v1, v1

    .line 500
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 501
    .line 502
    .line 503
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 504
    .line 505
    .line 506
    :cond_13
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->Oooo00O:[Ljava/lang/String;

    .line 507
    .line 508
    if-eqz v1, :cond_14

    .line 509
    .line 510
    const-string v1, "referenceIds:"

    .line 511
    .line 512
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 513
    .line 514
    .line 515
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO;->Oooo00O:[Ljava/lang/String;

    .line 516
    .line 517
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oO0OoooO;->OooO0OO([Ljava/lang/String;)Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v1

    .line 521
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 522
    .line 523
    .line 524
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 525
    .line 526
    .line 527
    :cond_14
    iget-boolean v1, p0, Lcom/ninja/engine/oO0OoooO;->Oooo00o:Z

    .line 528
    .line 529
    if-eqz v1, :cond_15

    .line 530
    .line 531
    const-string v1, "constrainedWidth:"

    .line 532
    .line 533
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 534
    .line 535
    .line 536
    iget-boolean v1, p0, Lcom/ninja/engine/oO0OoooO;->Oooo00o:Z

    .line 537
    .line 538
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 539
    .line 540
    .line 541
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 542
    .line 543
    .line 544
    :cond_15
    iget-boolean v1, p0, Lcom/ninja/engine/oO0OoooO;->Oooo0:Z

    .line 545
    .line 546
    if-eqz v1, :cond_16

    .line 547
    .line 548
    const-string v1, "constrainedHeight:"

    .line 549
    .line 550
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 551
    .line 552
    .line 553
    iget-boolean v1, p0, Lcom/ninja/engine/oO0OoooO;->Oooo0:Z

    .line 554
    .line 555
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 556
    .line 557
    .line 558
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 559
    .line 560
    .line 561
    :cond_16
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 562
    .line 563
    .line 564
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 565
    .line 566
    .line 567
    move-result-object v0

    .line 568
    return-object v0
.end method
