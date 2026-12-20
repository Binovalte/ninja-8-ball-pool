.class public Lcom/ninja/engine/iB;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public OooO:Ljava/lang/String;

.field public OooO00o:Lcom/ninja/engine/bc;

.field public final OooO0O0:I

.field public final OooO0OO:I

.field public final OooO0Oo:F

.field public OooO0o:Ljava/lang/String;

.field public OooO0o0:Ljava/lang/String;

.field public OooO0oO:Ljava/lang/String;

.field public OooO0oo:I

.field public OooOO0:I

.field public OooOO0O:I

.field public OooOO0o:F

.field public OooOOO0:Lcom/ninja/engine/oooooOOO;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/iB;->OooO00o:Lcom/ninja/engine/bc;

    const/4 v1, -0x1

    iput v1, p0, Lcom/ninja/engine/iB;->OooO0O0:I

    const/16 v2, 0x190

    iput v2, p0, Lcom/ninja/engine/iB;->OooO0OO:I

    const/4 v3, 0x0

    iput v3, p0, Lcom/ninja/engine/iB;->OooO0Oo:F

    iput-object v0, p0, Lcom/ninja/engine/iB;->OooO0o0:Ljava/lang/String;

    iput-object v0, p0, Lcom/ninja/engine/iB;->OooO0o:Ljava/lang/String;

    iput-object v0, p0, Lcom/ninja/engine/iB;->OooO0oO:Ljava/lang/String;

    const/4 v4, 0x0

    iput v4, p0, Lcom/ninja/engine/iB;->OooO0oo:I

    iput-object v0, p0, Lcom/ninja/engine/iB;->OooO:Ljava/lang/String;

    iput v1, p0, Lcom/ninja/engine/iB;->OooOO0:I

    iput v2, p0, Lcom/ninja/engine/iB;->OooOO0O:I

    iput v3, p0, Lcom/ninja/engine/iB;->OooOO0o:F

    new-instance v0, Lcom/ninja/engine/oooooOOO;

    invoke-direct {v0}, Lcom/ninja/engine/oooooOOO;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/iB;->OooOOO0:Lcom/ninja/engine/oooooOOO;

    const-string v0, "default"

    iput-object v0, p0, Lcom/ninja/engine/iB;->OooO0o0:Ljava/lang/String;

    iput-object p1, p0, Lcom/ninja/engine/iB;->OooO0oO:Ljava/lang/String;

    iput-object p2, p0, Lcom/ninja/engine/iB;->OooO0o:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/iB;->OooO00o:Lcom/ninja/engine/bc;

    const/4 v1, -0x1

    iput v1, p0, Lcom/ninja/engine/iB;->OooO0O0:I

    const/16 v2, 0x190

    iput v2, p0, Lcom/ninja/engine/iB;->OooO0OO:I

    const/4 v3, 0x0

    iput v3, p0, Lcom/ninja/engine/iB;->OooO0Oo:F

    iput-object v0, p0, Lcom/ninja/engine/iB;->OooO0o0:Ljava/lang/String;

    iput-object v0, p0, Lcom/ninja/engine/iB;->OooO0o:Ljava/lang/String;

    iput-object v0, p0, Lcom/ninja/engine/iB;->OooO0oO:Ljava/lang/String;

    const/4 v4, 0x0

    iput v4, p0, Lcom/ninja/engine/iB;->OooO0oo:I

    iput-object v0, p0, Lcom/ninja/engine/iB;->OooO:Ljava/lang/String;

    iput v1, p0, Lcom/ninja/engine/iB;->OooOO0:I

    iput v2, p0, Lcom/ninja/engine/iB;->OooOO0O:I

    iput v3, p0, Lcom/ninja/engine/iB;->OooOO0o:F

    new-instance v0, Lcom/ninja/engine/oooooOOO;

    invoke-direct {v0}, Lcom/ninja/engine/oooooOOO;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/iB;->OooOOO0:Lcom/ninja/engine/oooooOOO;

    iput-object p1, p0, Lcom/ninja/engine/iB;->OooO0o0:Ljava/lang/String;

    iput-object p2, p0, Lcom/ninja/engine/iB;->OooO0oO:Ljava/lang/String;

    iput-object p3, p0, Lcom/ninja/engine/iB;->OooO0o:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public OooO()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/iB;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public OooO00o()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/iB;->OooO0o0:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/iB;->OooOO0O:I

    .line 2
    .line 3
    return-void
.end method

.method public OooO0OO(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/iB;->OooO0oO:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public OooO0Oo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/iB;->OooO0o0:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public OooO0o(Lcom/ninja/engine/bc;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/iB;->OooO00o:Lcom/ninja/engine/bc;

    .line 2
    .line 3
    return-void
.end method

.method public OooO0o0(Lcom/ninja/engine/O000000;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/iB;->OooOOO0:Lcom/ninja/engine/oooooOOO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oooooOOO;->OooO00o(Lcom/ninja/engine/O000000;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0oO(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/iB;->OooOO0o:F

    .line 2
    .line 3
    return-void
.end method

.method public OooO0oo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/iB;->OooO0o:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/iB;->OooO0o0:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, ":{\nfrom:\'"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/ninja/engine/iB;->OooO0oO:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, "\',\nto:\'"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/ninja/engine/iB;->OooO0o:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v1, "\',\n"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget v1, p0, Lcom/ninja/engine/iB;->OooOO0O:I

    .line 41
    .line 42
    const/16 v2, 0x190

    .line 43
    .line 44
    const-string v3, ",\n"

    .line 45
    .line 46
    if-eq v1, v2, :cond_0

    .line 47
    .line 48
    new-instance v1, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v0, "duration:"

    .line 57
    .line 58
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    iget v0, p0, Lcom/ninja/engine/iB;->OooOO0O:I

    .line 62
    .line 63
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    :cond_0
    iget v1, p0, Lcom/ninja/engine/iB;->OooOO0o:F

    .line 74
    .line 75
    const/4 v2, 0x0

    .line 76
    cmpl-float v1, v1, v2

    .line 77
    .line 78
    if-eqz v1, :cond_1

    .line 79
    .line 80
    new-instance v1, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v0, "stagger:"

    .line 89
    .line 90
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    iget v0, p0, Lcom/ninja/engine/iB;->OooOO0o:F

    .line 94
    .line 95
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/iB;->OooO00o:Lcom/ninja/engine/bc;

    .line 106
    .line 107
    if-eqz v1, :cond_2

    .line 108
    .line 109
    new-instance v1, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    iget-object v0, p0, Lcom/ninja/engine/iB;->OooO00o:Lcom/ninja/engine/bc;

    .line 118
    .line 119
    invoke-virtual {v0}, Lcom/ninja/engine/bc;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    iget-object v0, p0, Lcom/ninja/engine/iB;->OooOOO0:Lcom/ninja/engine/oooooOOO;

    .line 139
    .line 140
    invoke-virtual {v0}, Lcom/ninja/engine/oooooOOO;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    new-instance v1, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    const-string v0, "},\n"

    .line 160
    .line 161
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    return-object v0
.end method
