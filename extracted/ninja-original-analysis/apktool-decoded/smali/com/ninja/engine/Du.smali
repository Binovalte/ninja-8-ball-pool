.class public final Lcom/ninja/engine/Du;
.super Lcom/ninja/engine/oOOo0OOO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/oOOo0OOO<",
        "Lcom/ninja/engine/Du;",
        ">;"
    }
.end annotation


# static fields
.field public static final Oooo0O0:F = 3.4028235E38f


# instance fields
.field public Oooo0:Z

.field public Oooo00O:Lcom/ninja/engine/Eu;

.field public Oooo00o:F


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo000Ooo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/oOOo0OOO;-><init>(Lcom/ninja/engine/oo000Ooo;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    const p1, 0x7f7fffff    # Float.MAX_VALUE

    iput p1, p0, Lcom/ninja/engine/Du;->Oooo00o:F

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/ninja/engine/Du;->Oooo0:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Lcom/ninja/engine/oo0OOOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(TK;",
            "Lcom/ninja/engine/oo0OOOO<",
            "TK;>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/oOOo0OOO;-><init>(Ljava/lang/Object;Lcom/ninja/engine/oo0OOOO;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    const p1, 0x7f7fffff    # Float.MAX_VALUE

    iput p1, p0, Lcom/ninja/engine/Du;->Oooo00o:F

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/ninja/engine/Du;->Oooo0:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Lcom/ninja/engine/oo0OOOO;F)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(TK;",
            "Lcom/ninja/engine/oo0OOOO<",
            "TK;>;F)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/oOOo0OOO;-><init>(Ljava/lang/Object;Lcom/ninja/engine/oo0OOOO;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    const p1, 0x7f7fffff    # Float.MAX_VALUE

    iput p1, p0, Lcom/ninja/engine/Du;->Oooo00o:F

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/ninja/engine/Du;->Oooo0:Z

    new-instance p1, Lcom/ninja/engine/Eu;

    invoke-direct {p1, p3}, Lcom/ninja/engine/Eu;-><init>(F)V

    iput-object p1, p0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    return-void
.end method


# virtual methods
.method public OooO0o(FF)F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/Eu;->OooO0O0(FF)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooOO0(FF)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/Eu;->OooO00o(FF)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooOo0O(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOo0o()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Du;->OooOoo()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/oOOo0OOO;->OooO()F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    float-to-double v1, v1

    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/Eu;->OooOO0(D)V

    .line 12
    .line 13
    .line 14
    invoke-super {p0}, Lcom/ninja/engine/oOOo0OOO;->OooOo0o()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public OooOoO(F)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOOo0OOO;->OooOO0O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/Du;->Oooo00o:F

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    new-instance v0, Lcom/ninja/engine/Eu;

    .line 15
    .line 16
    invoke-direct {v0, p1}, Lcom/ninja/engine/Eu;-><init>(F)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Eu;->OooO0oo(F)Lcom/ninja/engine/Eu;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/ninja/engine/Du;->OooOo0o()V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method public OooOoO0(J)Z
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/ninja/engine/Du;->Oooo0:Z

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const v5, 0x7f7fffff    # Float.MAX_VALUE

    .line 9
    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget v1, v0, Lcom/ninja/engine/Du;->Oooo00o:F

    .line 14
    .line 15
    cmpl-float v6, v1, v5

    .line 16
    .line 17
    if-eqz v6, :cond_0

    .line 18
    .line 19
    iget-object v6, v0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 20
    .line 21
    invoke-virtual {v6, v1}, Lcom/ninja/engine/Eu;->OooO0oo(F)Lcom/ninja/engine/Eu;

    .line 22
    .line 23
    .line 24
    iput v5, v0, Lcom/ninja/engine/Du;->Oooo00o:F

    .line 25
    .line 26
    :cond_0
    iget-object v1, v0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/ninja/engine/Eu;->OooO0Oo()F

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    iput v1, v0, Lcom/ninja/engine/oOOo0OOO;->OooO0O0:F

    .line 33
    .line 34
    iput v4, v0, Lcom/ninja/engine/oOOo0OOO;->OooO00o:F

    .line 35
    .line 36
    iput-boolean v3, v0, Lcom/ninja/engine/Du;->Oooo0:Z

    .line 37
    .line 38
    return v2

    .line 39
    :cond_1
    iget v1, v0, Lcom/ninja/engine/Du;->Oooo00o:F

    .line 40
    .line 41
    cmpl-float v1, v1, v5

    .line 42
    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    iget-object v1, v0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 46
    .line 47
    invoke-virtual {v1}, Lcom/ninja/engine/Eu;->OooO0Oo()F

    .line 48
    .line 49
    .line 50
    iget-object v6, v0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 51
    .line 52
    iget v1, v0, Lcom/ninja/engine/oOOo0OOO;->OooO0O0:F

    .line 53
    .line 54
    float-to-double v7, v1

    .line 55
    iget v1, v0, Lcom/ninja/engine/oOOo0OOO;->OooO00o:F

    .line 56
    .line 57
    float-to-double v9, v1

    .line 58
    const-wide/16 v11, 0x2

    .line 59
    .line 60
    div-long v18, p1, v11

    .line 61
    .line 62
    move-wide/from16 v11, v18

    .line 63
    .line 64
    invoke-virtual/range {v6 .. v12}, Lcom/ninja/engine/Eu;->OooOO0O(DDJ)Lcom/ninja/engine/oOOo0OOO$OooOOOo;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    iget-object v6, v0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 69
    .line 70
    iget v7, v0, Lcom/ninja/engine/Du;->Oooo00o:F

    .line 71
    .line 72
    invoke-virtual {v6, v7}, Lcom/ninja/engine/Eu;->OooO0oo(F)Lcom/ninja/engine/Eu;

    .line 73
    .line 74
    .line 75
    iput v5, v0, Lcom/ninja/engine/Du;->Oooo00o:F

    .line 76
    .line 77
    iget-object v13, v0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 78
    .line 79
    iget v5, v1, Lcom/ninja/engine/oOOo0OOO$OooOOOo;->OooO00o:F

    .line 80
    .line 81
    float-to-double v14, v5

    .line 82
    iget v1, v1, Lcom/ninja/engine/oOOo0OOO$OooOOOo;->OooO0O0:F

    .line 83
    .line 84
    float-to-double v5, v1

    .line 85
    move-wide/from16 v16, v5

    .line 86
    .line 87
    :goto_0
    invoke-virtual/range {v13 .. v19}, Lcom/ninja/engine/Eu;->OooOO0O(DDJ)Lcom/ninja/engine/oOOo0OOO$OooOOOo;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    iget v5, v1, Lcom/ninja/engine/oOOo0OOO$OooOOOo;->OooO00o:F

    .line 92
    .line 93
    iput v5, v0, Lcom/ninja/engine/oOOo0OOO;->OooO0O0:F

    .line 94
    .line 95
    iget v1, v1, Lcom/ninja/engine/oOOo0OOO$OooOOOo;->OooO0O0:F

    .line 96
    .line 97
    iput v1, v0, Lcom/ninja/engine/oOOo0OOO;->OooO00o:F

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    iget-object v13, v0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 101
    .line 102
    iget v1, v0, Lcom/ninja/engine/oOOo0OOO;->OooO0O0:F

    .line 103
    .line 104
    float-to-double v14, v1

    .line 105
    iget v1, v0, Lcom/ninja/engine/oOOo0OOO;->OooO00o:F

    .line 106
    .line 107
    float-to-double v5, v1

    .line 108
    move-wide/from16 v16, v5

    .line 109
    .line 110
    move-wide/from16 v18, p1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :goto_1
    iget v1, v0, Lcom/ninja/engine/oOOo0OOO;->OooO0O0:F

    .line 114
    .line 115
    iget v5, v0, Lcom/ninja/engine/oOOo0OOO;->OooO0oo:F

    .line 116
    .line 117
    invoke-static {v1, v5}, Ljava/lang/Math;->max(FF)F

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    iput v1, v0, Lcom/ninja/engine/oOOo0OOO;->OooO0O0:F

    .line 122
    .line 123
    iget v5, v0, Lcom/ninja/engine/oOOo0OOO;->OooO0oO:F

    .line 124
    .line 125
    invoke-static {v1, v5}, Ljava/lang/Math;->min(FF)F

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    iput v1, v0, Lcom/ninja/engine/oOOo0OOO;->OooO0O0:F

    .line 130
    .line 131
    iget v5, v0, Lcom/ninja/engine/oOOo0OOO;->OooO00o:F

    .line 132
    .line 133
    invoke-virtual {v0, v1, v5}, Lcom/ninja/engine/Du;->OooOO0(FF)Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-eqz v1, :cond_3

    .line 138
    .line 139
    iget-object v1, v0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 140
    .line 141
    invoke-virtual {v1}, Lcom/ninja/engine/Eu;->OooO0Oo()F

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    iput v1, v0, Lcom/ninja/engine/oOOo0OOO;->OooO0O0:F

    .line 146
    .line 147
    iput v4, v0, Lcom/ninja/engine/oOOo0OOO;->OooO00o:F

    .line 148
    .line 149
    return v2

    .line 150
    :cond_3
    return v3
.end method

.method public OooOoOO()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 2
    .line 3
    iget-wide v0, v0, Lcom/ninja/engine/Eu;->OooO0O0:D

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmpl-double v4, v0, v2

    .line 8
    .line 9
    if-lez v4, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public final OooOoo()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/Eu;->OooO0Oo()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    float-to-double v0, v0

    .line 10
    iget v2, p0, Lcom/ninja/engine/oOOo0OOO;->OooO0oO:F

    .line 11
    .line 12
    float-to-double v2, v2

    .line 13
    cmpl-double v4, v0, v2

    .line 14
    .line 15
    if-gtz v4, :cond_1

    .line 16
    .line 17
    iget v2, p0, Lcom/ninja/engine/oOOo0OOO;->OooO0oo:F

    .line 18
    .line 19
    float-to-double v2, v2

    .line 20
    cmpg-double v4, v0, v2

    .line 21
    .line 22
    if-ltz v4, :cond_0

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 26
    .line 27
    const-string v1, "Final position of the spring cannot be less than the min value."

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0

    .line 33
    :cond_1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 34
    .line 35
    const-string v1, "Final position of the spring cannot be greater than the max value."

    .line 36
    .line 37
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0

    .line 41
    :cond_2
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 42
    .line 43
    const-string v1, "Incomplete SpringAnimation: Either final position or a spring force needs to be set."

    .line 44
    .line 45
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw v0
.end method

.method public OooOoo0()Lcom/ninja/engine/Eu;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOooO(Lcom/ninja/engine/Eu;)Lcom/ninja/engine/Du;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Du;->Oooo00O:Lcom/ninja/engine/Eu;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOooo()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Du;->OooOoOO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-ne v0, v1, :cond_1

    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/ninja/engine/oOOo0OOO;->OooO0o:Z

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Lcom/ninja/engine/Du;->Oooo0:Z

    .line 23
    .line 24
    :cond_0
    return-void

    .line 25
    :cond_1
    new-instance v0, Landroid/util/AndroidRuntimeException;

    .line 26
    .line 27
    const-string v1, "Animations may only be started on the main thread"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0

    .line 33
    :cond_2
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 34
    .line 35
    const-string v1, "Spring animations can only come to an end when there is damping"

    .line 36
    .line 37
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0
.end method
