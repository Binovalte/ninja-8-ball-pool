.class public Lcom/ninja/engine/o0Ooooo;
.super Lcom/ninja/engine/o0Oooo0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0Ooooo$OooO00o;
    }
.end annotation


# instance fields
.field public OooOoO:I

.field public OooOoOO:Lcom/ninja/engine/o0Ooooo$OooO00o;

.field public OooOoo:[C

.field public OooOoo0:[C

.field public OooOooO:[C


# direct methods
.method public constructor <init>([C)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/o0Oooo0;-><init>([C)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput p1, p0, Lcom/ninja/engine/o0Ooooo;->OooOoO:I

    .line 6
    .line 7
    sget-object p1, Lcom/ninja/engine/o0Ooooo$OooO00o;->OooOOoo:Lcom/ninja/engine/o0Ooooo$OooO00o;

    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/o0Ooooo;->OooOoOO:Lcom/ninja/engine/o0Ooooo$OooO00o;

    .line 10
    .line 11
    const-string p1, "true"

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/ninja/engine/o0Ooooo;->OooOoo0:[C

    .line 18
    .line 19
    const-string p1, "false"

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lcom/ninja/engine/o0Ooooo;->OooOoo:[C

    .line 26
    .line 27
    const-string p1, "null"

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lcom/ninja/engine/o0Ooooo;->OooOooO:[C

    .line 34
    .line 35
    return-void
.end method

.method public static OooOooO([C)Lcom/ninja/engine/o0Oooo0;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o0Ooooo;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0Ooooo;-><init>([C)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public OooOoo()Ljava/lang/String;
    .locals 2

    .line 1
    sget-boolean v0, Lcom/ninja/engine/o0OoooOO;->OooO0Oo:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "<"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oooo0;->OooO0o0()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, ">"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0

    .line 32
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oooo0;->OooO0o0()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    return-object v0
.end method

.method public OooOoo0(II)Ljava/lang/String;
    .locals 0

    .line 1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2, p1}, Lcom/ninja/engine/o0Oooo0;->OooO0OO(Ljava/lang/StringBuilder;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oooo0;->OooO0o0()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public OooOooo()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/o0OoooOo;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0Ooooo;->OooOoOO:Lcom/ninja/engine/o0Ooooo$OooO00o;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/o0Ooooo$OooO00o;->OooOo00:Lcom/ninja/engine/o0Ooooo$OooO00o;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    sget-object v1, Lcom/ninja/engine/o0Ooooo$OooO00o;->OooOo0:Lcom/ninja/engine/o0Ooooo$OooO00o;

    .line 10
    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    return v0

    .line 15
    :cond_1
    new-instance v0, Lcom/ninja/engine/o0OoooOo;

    .line 16
    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v2, "this token is not a boolean: <"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oooo0;->OooO0o0()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, ">"

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-direct {v0, v1, p0}, Lcom/ninja/engine/o0OoooOo;-><init>(Ljava/lang/String;Lcom/ninja/engine/o0Oooo0;)V

    .line 44
    .line 45
    .line 46
    throw v0
.end method

.method public Oooo000()Lcom/ninja/engine/o0Ooooo$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0Ooooo;->OooOoOO:Lcom/ninja/engine/o0Ooooo$OooO00o;

    .line 2
    .line 3
    return-object v0
.end method

.method public Oooo00O()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/o0OoooOo;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0Ooooo;->OooOoOO:Lcom/ninja/engine/o0Ooooo$OooO00o;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/o0Ooooo$OooO00o;->OooOo0O:Lcom/ninja/engine/o0Ooooo$OooO00o;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0OoooOo;

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "this token is not a null: <"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oooo0;->OooO0o0()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v2, ">"

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-direct {v0, v1, p0}, Lcom/ninja/engine/o0OoooOo;-><init>(Ljava/lang/String;Lcom/ninja/engine/o0Oooo0;)V

    .line 38
    .line 39
    .line 40
    throw v0
.end method

.method public Oooo00o(CJ)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0Ooooo;->OooOoOO:Lcom/ninja/engine/o0Ooooo$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_6

    .line 10
    .line 11
    if-eq v0, v1, :cond_4

    .line 12
    .line 13
    const/4 v3, 0x2

    .line 14
    if-eq v0, v3, :cond_2

    .line 15
    .line 16
    const/4 v3, 0x3

    .line 17
    if-eq v0, v3, :cond_0

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0Ooooo;->OooOooO:[C

    .line 21
    .line 22
    iget v3, p0, Lcom/ninja/engine/o0Ooooo;->OooOoO:I

    .line 23
    .line 24
    aget-char v4, v0, v3

    .line 25
    .line 26
    if-ne v4, p1, :cond_1

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    :cond_1
    if-eqz v2, :cond_9

    .line 30
    .line 31
    add-int/2addr v3, v1

    .line 32
    array-length p1, v0

    .line 33
    if-ne v3, p1, :cond_9

    .line 34
    .line 35
    :goto_0
    invoke-virtual {p0, p2, p3}, Lcom/ninja/engine/o0Oooo0;->OooOo(J)V

    .line 36
    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/o0Ooooo;->OooOoo:[C

    .line 40
    .line 41
    iget v3, p0, Lcom/ninja/engine/o0Ooooo;->OooOoO:I

    .line 42
    .line 43
    aget-char v4, v0, v3

    .line 44
    .line 45
    if-ne v4, p1, :cond_3

    .line 46
    .line 47
    const/4 v2, 0x1

    .line 48
    :cond_3
    if-eqz v2, :cond_9

    .line 49
    .line 50
    add-int/2addr v3, v1

    .line 51
    array-length p1, v0

    .line 52
    if-ne v3, p1, :cond_9

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_4
    iget-object v0, p0, Lcom/ninja/engine/o0Ooooo;->OooOoo0:[C

    .line 56
    .line 57
    iget v3, p0, Lcom/ninja/engine/o0Ooooo;->OooOoO:I

    .line 58
    .line 59
    aget-char v4, v0, v3

    .line 60
    .line 61
    if-ne v4, p1, :cond_5

    .line 62
    .line 63
    const/4 v2, 0x1

    .line 64
    :cond_5
    if-eqz v2, :cond_9

    .line 65
    .line 66
    add-int/2addr v3, v1

    .line 67
    array-length p1, v0

    .line 68
    if-ne v3, p1, :cond_9

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_6
    iget-object p2, p0, Lcom/ninja/engine/o0Ooooo;->OooOoo0:[C

    .line 72
    .line 73
    iget p3, p0, Lcom/ninja/engine/o0Ooooo;->OooOoO:I

    .line 74
    .line 75
    aget-char p2, p2, p3

    .line 76
    .line 77
    if-ne p2, p1, :cond_7

    .line 78
    .line 79
    sget-object p1, Lcom/ninja/engine/o0Ooooo$OooO00o;->OooOo00:Lcom/ninja/engine/o0Ooooo$OooO00o;

    .line 80
    .line 81
    :goto_1
    iput-object p1, p0, Lcom/ninja/engine/o0Ooooo;->OooOoOO:Lcom/ninja/engine/o0Ooooo$OooO00o;

    .line 82
    .line 83
    const/4 v2, 0x1

    .line 84
    goto :goto_2

    .line 85
    :cond_7
    iget-object p2, p0, Lcom/ninja/engine/o0Ooooo;->OooOoo:[C

    .line 86
    .line 87
    aget-char p2, p2, p3

    .line 88
    .line 89
    if-ne p2, p1, :cond_8

    .line 90
    .line 91
    sget-object p1, Lcom/ninja/engine/o0Ooooo$OooO00o;->OooOo0:Lcom/ninja/engine/o0Ooooo$OooO00o;

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_8
    iget-object p2, p0, Lcom/ninja/engine/o0Ooooo;->OooOooO:[C

    .line 95
    .line 96
    aget-char p2, p2, p3

    .line 97
    .line 98
    if-ne p2, p1, :cond_9

    .line 99
    .line 100
    sget-object p1, Lcom/ninja/engine/o0Ooooo$OooO00o;->OooOo0O:Lcom/ninja/engine/o0Ooooo$OooO00o;

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_9
    :goto_2
    iget p1, p0, Lcom/ninja/engine/o0Ooooo;->OooOoO:I

    .line 104
    .line 105
    add-int/2addr p1, v1

    .line 106
    iput p1, p0, Lcom/ninja/engine/o0Ooooo;->OooOoO:I

    .line 107
    .line 108
    return v2
.end method
