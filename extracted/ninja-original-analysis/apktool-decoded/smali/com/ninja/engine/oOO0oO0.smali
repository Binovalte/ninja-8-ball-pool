.class public Lcom/ninja/engine/oOO0oO0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oOO0oO0$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO:Ljava/lang/Object;

.field public static final OooOO0:Ljava/lang/Object;

.field public static final OooOO0O:Ljava/lang/Object;

.field public static final OooOO0o:Ljava/lang/Object;

.field public static final OooOOO:Ljava/lang/Object;

.field public static final OooOOO0:Ljava/lang/Object;


# instance fields
.field public final OooO00o:I

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:F

.field public OooO0o:Ljava/lang/String;

.field public OooO0o0:I

.field public OooO0oO:Ljava/lang/Object;

.field public OooO0oo:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "FIXED_DIMENSION"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/ninja/engine/oOO0oO0;->OooO:Ljava/lang/Object;

    .line 9
    .line 10
    new-instance v0, Ljava/lang/String;

    .line 11
    .line 12
    const-string v1, "WRAP_DIMENSION"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/ninja/engine/oOO0oO0;->OooOO0:Ljava/lang/Object;

    .line 18
    .line 19
    new-instance v0, Ljava/lang/String;

    .line 20
    .line 21
    const-string v1, "SPREAD_DIMENSION"

    .line 22
    .line 23
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/ninja/engine/oOO0oO0;->OooOO0O:Ljava/lang/Object;

    .line 27
    .line 28
    new-instance v0, Ljava/lang/String;

    .line 29
    .line 30
    const-string v1, "PARENT_DIMENSION"

    .line 31
    .line 32
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/ninja/engine/oOO0oO0;->OooOO0o:Ljava/lang/Object;

    .line 36
    .line 37
    new-instance v0, Ljava/lang/String;

    .line 38
    .line 39
    const-string v1, "PERCENT_DIMENSION"

    .line 40
    .line 41
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sput-object v0, Lcom/ninja/engine/oOO0oO0;->OooOOO0:Ljava/lang/Object;

    .line 45
    .line 46
    new-instance v0, Ljava/lang/String;

    .line 47
    .line 48
    const-string v1, "RATIO_DIMENSION"

    .line 49
    .line 50
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sput-object v0, Lcom/ninja/engine/oOO0oO0;->OooOOO:Ljava/lang/Object;

    .line 54
    .line 55
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x2

    iput v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO00o:I

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO0O0:I

    const v1, 0x7fffffff

    iput v1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0OO:I

    const/high16 v1, 0x3f800000    # 1.0f

    iput v1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0Oo:F

    iput v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO0o0:I

    const/4 v1, 0x0

    iput-object v1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0o:Ljava/lang/String;

    sget-object v1, Lcom/ninja/engine/oOO0oO0;->OooOO0:Ljava/lang/Object;

    iput-object v1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oO:Ljava/lang/Object;

    iput-boolean v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oo:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x2

    iput v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO00o:I

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO0O0:I

    const v1, 0x7fffffff

    iput v1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0OO:I

    const/high16 v1, 0x3f800000    # 1.0f

    iput v1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0Oo:F

    iput v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO0o0:I

    const/4 v1, 0x0

    iput-object v1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0o:Ljava/lang/String;

    iput-boolean v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oo:Z

    iput-object p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oO:Ljava/lang/Object;

    return-void
.end method

.method public static OooO(Ljava/lang/Object;)Lcom/ninja/engine/oOO0oO0;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oOO0oO0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oOO0oO0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oOO0oO0;->OooOo0o(Ljava/lang/Object;)Lcom/ninja/engine/oOO0oO0;

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static OooO0O0(I)Lcom/ninja/engine/oOO0oO0;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/oOO0oO0;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oOO0oO0;->OooO:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/oOO0oO0;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oOO0oO0;->OooOO0o(I)Lcom/ninja/engine/oOO0oO0;

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static OooO0OO(Ljava/lang/Object;)Lcom/ninja/engine/oOO0oO0;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/oOO0oO0;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oOO0oO0;->OooO:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/oOO0oO0;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oOO0oO0;->OooOOO0(Ljava/lang/Object;)Lcom/ninja/engine/oOO0oO0;

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static OooO0Oo()Lcom/ninja/engine/oOO0oO0;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/oOO0oO0;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oOO0oO0;->OooOO0o:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/oOO0oO0;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static OooO0o(Ljava/lang/String;)Lcom/ninja/engine/oOO0oO0;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/oOO0oO0;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oOO0oO0;->OooOOO:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/oOO0oO0;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oOO0oO0;->OooOo00(Ljava/lang/String;)Lcom/ninja/engine/oOO0oO0;

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static OooO0o0(Ljava/lang/Object;F)Lcom/ninja/engine/oOO0oO0;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/oOO0oO0;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oOO0oO0;->OooOOO0:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/oOO0oO0;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/oOO0oO0;->OooOOoo(Ljava/lang/Object;F)Lcom/ninja/engine/oOO0oO0;

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static OooO0oO()Lcom/ninja/engine/oOO0oO0;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/oOO0oO0;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oOO0oO0;->OooOO0O:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/oOO0oO0;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static OooO0oo(I)Lcom/ninja/engine/oOO0oO0;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oOO0oO0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oOO0oO0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oOO0oO0;->OooOo0O(I)Lcom/ninja/engine/oOO0oO0;

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static OooOO0()Lcom/ninja/engine/oOO0oO0;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/oOO0oO0;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oOO0oO0;->OooOO0:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/oOO0oO0;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/dv;Lcom/ninja/engine/oO00oOO0;I)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0o:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oO00oOO0;->o000O000(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    const p1, 0x7fffffff

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    const/4 v1, 0x1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-nez p3, :cond_8

    .line 15
    .line 16
    iget-boolean p3, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oo:Z

    .line 17
    .line 18
    if-eqz p3, :cond_3

    .line 19
    .line 20
    sget-object p1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 21
    .line 22
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oO00oOO0;->o000OO00(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oO:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lcom/ninja/engine/oOO0oO0;->OooOO0:Ljava/lang/Object;

    .line 28
    .line 29
    if-ne p1, p3, :cond_1

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    sget-object p3, Lcom/ninja/engine/oOO0oO0;->OooOOO0:Ljava/lang/Object;

    .line 34
    .line 35
    if-ne p1, p3, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    const/4 v0, 0x0

    .line 39
    :goto_0
    iget p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0O0:I

    .line 40
    .line 41
    iget p3, p0, Lcom/ninja/engine/oOO0oO0;->OooO0OO:I

    .line 42
    .line 43
    iget v1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0Oo:F

    .line 44
    .line 45
    invoke-virtual {p2, v0, p1, p3, v1}, Lcom/ninja/engine/oO00oOO0;->o0OoO0o(IIIF)V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_4

    .line 49
    .line 50
    :cond_3
    iget p3, p0, Lcom/ninja/engine/oOO0oO0;->OooO0O0:I

    .line 51
    .line 52
    if-lez p3, :cond_4

    .line 53
    .line 54
    invoke-virtual {p2, p3}, Lcom/ninja/engine/oO00oOO0;->o000Ooo0(I)V

    .line 55
    .line 56
    .line 57
    :cond_4
    iget p3, p0, Lcom/ninja/engine/oOO0oO0;->OooO0OO:I

    .line 58
    .line 59
    if-ge p3, p1, :cond_5

    .line 60
    .line 61
    invoke-virtual {p2, p3}, Lcom/ninja/engine/oO00oOO0;->o000Oo(I)V

    .line 62
    .line 63
    .line 64
    :cond_5
    iget-object p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oO:Ljava/lang/Object;

    .line 65
    .line 66
    sget-object p3, Lcom/ninja/engine/oOO0oO0;->OooOO0:Ljava/lang/Object;

    .line 67
    .line 68
    if-ne p1, p3, :cond_6

    .line 69
    .line 70
    sget-object p1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 71
    .line 72
    :goto_1
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oO00oOO0;->o000OO00(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    .line 73
    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_6
    sget-object p3, Lcom/ninja/engine/oOO0oO0;->OooOO0o:Ljava/lang/Object;

    .line 77
    .line 78
    if-ne p1, p3, :cond_7

    .line 79
    .line 80
    sget-object p1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0O:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_7
    if-nez p1, :cond_10

    .line 84
    .line 85
    sget-object p1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 86
    .line 87
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oO00oOO0;->o000OO00(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    .line 88
    .line 89
    .line 90
    iget p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0o0:I

    .line 91
    .line 92
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oO00oOO0;->o000o0o(I)V

    .line 93
    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_8
    iget-boolean p3, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oo:Z

    .line 97
    .line 98
    if-eqz p3, :cond_b

    .line 99
    .line 100
    sget-object p1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 101
    .line 102
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oO00oOO0;->o000o0O(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    .line 103
    .line 104
    .line 105
    iget-object p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oO:Ljava/lang/Object;

    .line 106
    .line 107
    sget-object p3, Lcom/ninja/engine/oOO0oO0;->OooOO0:Ljava/lang/Object;

    .line 108
    .line 109
    if-ne p1, p3, :cond_9

    .line 110
    .line 111
    const/4 v0, 0x1

    .line 112
    goto :goto_2

    .line 113
    :cond_9
    sget-object p3, Lcom/ninja/engine/oOO0oO0;->OooOOO0:Ljava/lang/Object;

    .line 114
    .line 115
    if-ne p1, p3, :cond_a

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_a
    const/4 v0, 0x0

    .line 119
    :goto_2
    iget p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0O0:I

    .line 120
    .line 121
    iget p3, p0, Lcom/ninja/engine/oOO0oO0;->OooO0OO:I

    .line 122
    .line 123
    iget v1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0Oo:F

    .line 124
    .line 125
    invoke-virtual {p2, v0, p1, p3, v1}, Lcom/ninja/engine/oO00oOO0;->o000o0OO(IIIF)V

    .line 126
    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_b
    iget p3, p0, Lcom/ninja/engine/oOO0oO0;->OooO0O0:I

    .line 130
    .line 131
    if-lez p3, :cond_c

    .line 132
    .line 133
    invoke-virtual {p2, p3}, Lcom/ninja/engine/oO00oOO0;->o000OoOo(I)V

    .line 134
    .line 135
    .line 136
    :cond_c
    iget p3, p0, Lcom/ninja/engine/oOO0oO0;->OooO0OO:I

    .line 137
    .line 138
    if-ge p3, p1, :cond_d

    .line 139
    .line 140
    invoke-virtual {p2, p3}, Lcom/ninja/engine/oO00oOO0;->o000Oo0o(I)V

    .line 141
    .line 142
    .line 143
    :cond_d
    iget-object p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oO:Ljava/lang/Object;

    .line 144
    .line 145
    sget-object p3, Lcom/ninja/engine/oOO0oO0;->OooOO0:Ljava/lang/Object;

    .line 146
    .line 147
    if-ne p1, p3, :cond_e

    .line 148
    .line 149
    sget-object p1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 150
    .line 151
    :goto_3
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oO00oOO0;->o000o0O(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    .line 152
    .line 153
    .line 154
    goto :goto_4

    .line 155
    :cond_e
    sget-object p3, Lcom/ninja/engine/oOO0oO0;->OooOO0o:Ljava/lang/Object;

    .line 156
    .line 157
    if-ne p1, p3, :cond_f

    .line 158
    .line 159
    sget-object p1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0O:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 160
    .line 161
    goto :goto_3

    .line 162
    :cond_f
    if-nez p1, :cond_10

    .line 163
    .line 164
    sget-object p1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 165
    .line 166
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oO00oOO0;->o000o0O(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    .line 167
    .line 168
    .line 169
    iget p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0o0:I

    .line 170
    .line 171
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oO00oOO0;->o000O0O0(I)V

    .line 172
    .line 173
    .line 174
    :cond_10
    :goto_4
    return-void
.end method

.method public OooOO0O(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oO:Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO0o0:I

    .line 6
    .line 7
    if-ne v0, p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method public OooOO0o(I)Lcom/ninja/engine/oOO0oO0;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oO:Ljava/lang/Object;

    .line 3
    .line 4
    iput p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0o0:I

    .line 5
    .line 6
    return-object p0
.end method

.method public OooOOO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO0o0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOO0(Ljava/lang/Object;)Lcom/ninja/engine/oOO0oO0;
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oO:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v0, p1, Ljava/lang/Integer;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0o0:I

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oO:Ljava/lang/Object;

    .line 17
    .line 18
    :cond_0
    return-object p0
.end method

.method public OooOOOO(I)Lcom/ninja/engine/oOO0oO0;
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO0OO:I

    .line 2
    .line 3
    if-ltz v0, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0OO:I

    .line 6
    .line 7
    :cond_0
    return-object p0
.end method

.method public OooOOOo(Ljava/lang/Object;)Lcom/ninja/engine/oOO0oO0;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oOO0oO0;->OooOO0:Ljava/lang/Object;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oo:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oO:Ljava/lang/Object;

    .line 10
    .line 11
    const p1, 0x7fffffff

    .line 12
    .line 13
    .line 14
    iput p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0OO:I

    .line 15
    .line 16
    :cond_0
    return-object p0
.end method

.method public OooOOo(Ljava/lang/Object;)Lcom/ninja/engine/oOO0oO0;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oOO0oO0;->OooOO0:Ljava/lang/Object;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const/4 p1, -0x2

    .line 6
    iput p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0O0:I

    .line 7
    .line 8
    :cond_0
    return-object p0
.end method

.method public OooOOo0(I)Lcom/ninja/engine/oOO0oO0;
    .locals 0

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iput p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0O0:I

    .line 4
    .line 5
    :cond_0
    return-object p0
.end method

.method public OooOOoo(Ljava/lang/Object;F)Lcom/ninja/engine/oOO0oO0;
    .locals 0

    .line 1
    iput p2, p0, Lcom/ninja/engine/oOO0oO0;->OooO0Oo:F

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOo0(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oo:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oO:Ljava/lang/Object;

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0o0:I

    .line 8
    .line 9
    return-void
.end method

.method public OooOo00(Ljava/lang/String;)Lcom/ninja/engine/oOO0oO0;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0o:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOo0O(I)Lcom/ninja/engine/oOO0oO0;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oo:Z

    .line 3
    .line 4
    if-ltz p1, :cond_0

    .line 5
    .line 6
    iput p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0OO:I

    .line 7
    .line 8
    :cond_0
    return-object p0
.end method

.method public OooOo0o(Ljava/lang/Object;)Lcom/ninja/engine/oOO0oO0;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oO:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/ninja/engine/oOO0oO0;->OooO0oo:Z

    .line 5
    .line 6
    return-object p0
.end method
