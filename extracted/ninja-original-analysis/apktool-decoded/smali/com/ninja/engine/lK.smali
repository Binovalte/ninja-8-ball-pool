.class public Lcom/ninja/engine/lK;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final OooO:Lcom/ninja/engine/oO0oOooO;

.field public OooO00o:Ljava/lang/String;

.field public OooO0O0:Z

.field public OooO0OO:Z

.field public final OooO0Oo:Ljava/lang/String;

.field public final OooO0o:Ljava/lang/String;

.field public final OooO0o0:Ljava/lang/String;

.field public final OooO0oO:Ljava/io/Writer;

.field public final OooO0oo:Lcom/ninja/engine/ooOo00oO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/ooOo00oO;Lcom/ninja/engine/oO0oOooO;Ljava/io/Writer;)V
    .locals 6

    .line 1
    const-string v1, ""

    const-string v2, ""

    move-object v0, p0

    move-object v3, p3

    move-object v4, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/lK;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/io/Writer;Lcom/ninja/engine/ooOo00oO;Lcom/ninja/engine/oO0oOooO;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/io/Writer;Lcom/ninja/engine/ooOo00oO;Lcom/ninja/engine/oO0oOooO;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/lK;->OooO00o:Ljava/lang/String;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ninja/engine/lK;->OooO0O0:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/lK;->OooO0OO:Z

    iput-object p1, p0, Lcom/ninja/engine/lK;->OooO0Oo:Ljava/lang/String;

    iput-object p3, p0, Lcom/ninja/engine/lK;->OooO0oO:Ljava/io/Writer;

    iput-object p4, p0, Lcom/ninja/engine/lK;->OooO0oo:Lcom/ninja/engine/ooOo00oO;

    iput-object p2, p0, Lcom/ninja/engine/lK;->OooO0o0:Ljava/lang/String;

    iput-object p5, p0, Lcom/ninja/engine/lK;->OooO:Lcom/ninja/engine/oO0oOooO;

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Lcom/ninja/engine/ooOo00oO;->OooO0O0()I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/lK;->OooO00o(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/lK;->OooO0o:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public OooO(Z)Lcom/ninja/engine/lK;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/lK;->OooO0O0:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final OooO00o(I)Ljava/lang/String;
    .locals 1

    .line 1
    new-array p1, p1, [C

    .line 2
    .line 3
    const/16 v0, 0x20

    .line 4
    .line 5
    invoke-static {p1, v0}, Ljava/util/Arrays;->fill([CC)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ljava/lang/String;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Ljava/lang/String;-><init>([C)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public OooO0O0()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/lK;->OooO0Oo:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/lK;->OooO00o:Ljava/lang/String;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lcom/ninja/engine/lK;->OooO0Oo:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, "."

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lcom/ninja/engine/lK;->OooO00o:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :goto_0
    return-object v0
.end method

.method public OooO0OO()Lcom/ninja/engine/oO0oOooO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/lK;->OooO:Lcom/ninja/engine/oO0oOooO;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0Oo(Lcom/ninja/engine/ooOo00oO;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/lK;->OooO0o0:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/ooOo00oO;->OooO0OO()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-virtual {p0, p1}, Lcom/ninja/engine/lK;->OooO00o(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public OooO0o(Ljava/lang/String;)Lcom/ninja/engine/lK;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/lK;->OooO0Oo:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/lK;->OooO0oo:Lcom/ninja/engine/ooOo00oO;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/ninja/engine/lK;->OooO0Oo(Lcom/ninja/engine/ooOo00oO;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :goto_0
    move-object v3, v0

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    const-string v0, ""

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :goto_1
    iget-object v0, p0, Lcom/ninja/engine/lK;->OooO0Oo:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    :goto_2
    move-object v2, p1

    .line 29
    goto :goto_3

    .line 30
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/ninja/engine/lK;->OooO0Oo:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, "."

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    goto :goto_2

    .line 53
    :goto_3
    new-instance p1, Lcom/ninja/engine/lK;

    .line 54
    .line 55
    iget-object v4, p0, Lcom/ninja/engine/lK;->OooO0oO:Ljava/io/Writer;

    .line 56
    .line 57
    iget-object v5, p0, Lcom/ninja/engine/lK;->OooO0oo:Lcom/ninja/engine/ooOo00oO;

    .line 58
    .line 59
    iget-object v6, p0, Lcom/ninja/engine/lK;->OooO:Lcom/ninja/engine/oO0oOooO;

    .line 60
    .line 61
    move-object v1, p1

    .line 62
    invoke-direct/range {v1 .. v6}, Lcom/ninja/engine/lK;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/io/Writer;Lcom/ninja/engine/ooOo00oO;Lcom/ninja/engine/oO0oOooO;)V

    .line 63
    .line 64
    .line 65
    iget-boolean v0, p0, Lcom/ninja/engine/lK;->OooO0OO:Z

    .line 66
    .line 67
    if-nez v0, :cond_2

    .line 68
    .line 69
    const/4 v0, 0x0

    .line 70
    iput-boolean v0, p1, Lcom/ninja/engine/lK;->OooO0OO:Z

    .line 71
    .line 72
    :cond_2
    return-object p1
.end method

.method public OooO0o0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/lK;->OooO0Oo:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/lK;->OooO0o:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/ninja/engine/lK;->OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/lK;

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public OooO0oO()Lcom/ninja/engine/lK;
    .locals 7

    .line 1
    new-instance v6, Lcom/ninja/engine/lK;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/lK;->OooO0Oo:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/lK;->OooO0o0:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/ninja/engine/lK;->OooO0oO:Ljava/io/Writer;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/ninja/engine/lK;->OooO0oo:Lcom/ninja/engine/ooOo00oO;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/ninja/engine/lK;->OooO:Lcom/ninja/engine/oO0oOooO;

    .line 12
    .line 13
    move-object v0, v6

    .line 14
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/lK;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/io/Writer;Lcom/ninja/engine/ooOo00oO;Lcom/ninja/engine/oO0oOooO;)V

    .line 15
    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/ninja/engine/lK;->OooO0OO:Z

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, v6, Lcom/ninja/engine/lK;->OooO0OO:Z

    .line 23
    .line 24
    :cond_0
    const/4 v0, 0x1

    .line 25
    invoke-virtual {v6, v0}, Lcom/ninja/engine/lK;->OooO(Z)Lcom/ninja/engine/lK;

    .line 26
    .line 27
    .line 28
    return-object v6
.end method

.method public OooO0oo(Ljava/lang/String;)Lcom/ninja/engine/lK;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/lK;->OooO00o:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOO0(C)Lcom/ninja/engine/lK;
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/lK;->OooO0oO:Ljava/io/Writer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/io/Writer;->write(I)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/ninja/engine/lK;->OooO0OO:Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :catch_0
    move-exception p1

    .line 11
    new-instance v0, Ljava/lang/RuntimeException;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    throw v0
.end method

.method public OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/lK;
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/lK;->OooO0oO:Ljava/io/Writer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/ninja/engine/lK;->OooO0OO:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iput-boolean p1, p0, Lcom/ninja/engine/lK;->OooO0OO:Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception p1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    return-object p0

    .line 23
    :goto_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 24
    .line 25
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    throw v0
.end method

.method public OooOO0o([C)V
    .locals 3

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    .line 5
    aget-char v2, p1, v1

    .line 6
    .line 7
    invoke-virtual {p0, v2}, Lcom/ninja/engine/lK;->OooOO0(C)Lcom/ninja/engine/lK;

    .line 8
    .line 9
    .line 10
    add-int/lit8 v1, v1, 0x1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-void
.end method

.method public OooOOO()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/lK;->OooO0Oo:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-boolean v0, p0, Lcom/ninja/engine/lK;->OooO0OO:Z

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const/16 v0, 0xa

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/ninja/engine/lK;->OooOO0(C)Lcom/ninja/engine/lK;

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/lK;->OooO0o0:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lcom/ninja/engine/lK;->OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/lK;

    .line 22
    .line 23
    .line 24
    iget-boolean v0, p0, Lcom/ninja/engine/lK;->OooO0O0:Z

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    const-string v0, "[["

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lcom/ninja/engine/lK;->OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/lK;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v1, p0, Lcom/ninja/engine/lK;->OooO0Oo:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lcom/ninja/engine/lK;->OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/lK;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-string v1, "]]\n"

    .line 41
    .line 42
    :goto_0
    invoke-virtual {v0, v1}, Lcom/ninja/engine/lK;->OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/lK;

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    const/16 v0, 0x5b

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lcom/ninja/engine/lK;->OooOO0(C)Lcom/ninja/engine/lK;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget-object v1, p0, Lcom/ninja/engine/lK;->OooO0Oo:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Lcom/ninja/engine/lK;->OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/lK;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v1, "]\n"

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :goto_1
    return-void
.end method

.method public OooOOO0()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/lK;->OooO0oo:Lcom/ninja/engine/ooOo00oO;

    .line 3
    .line 4
    invoke-virtual {v1}, Lcom/ninja/engine/ooOo00oO;->OooO00o()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    const/16 v1, 0x20

    .line 11
    .line 12
    invoke-virtual {p0, v1}, Lcom/ninja/engine/lK;->OooOO0(C)Lcom/ninja/engine/lK;

    .line 13
    .line 14
    .line 15
    add-int/lit8 v0, v0, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-void
.end method
