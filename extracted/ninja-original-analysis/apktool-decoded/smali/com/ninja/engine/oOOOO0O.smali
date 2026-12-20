.class public Lcom/ninja/engine/oOOOO0O;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooOOO:J = 0x7d0L

.field public static final OooOOO0:I = 0x1000

.field public static final OooOOOO:J = 0x10000L


# instance fields
.field public OooO:I

.field public final OooO00o:Lcom/ninja/engine/oOOOoo00;

.field public OooO0O0:Lcom/ninja/engine/ei;

.field public OooO0OO:J

.field public OooO0Oo:J

.field public OooO0o:Lcom/ninja/engine/oOooO0;

.field public OooO0o0:Ljava/io/InputStream;

.field public OooO0oO:Lcom/ninja/engine/ooOO00Oo;

.field public OooO0oo:J

.field public OooOO0:Ljava/lang/String;

.field public OooOO0O:Z

.field public OooOO0o:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOOoo00;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 5
    .line 6
    return-void
.end method

.method public static OooO0Oo(Lcom/ninja/engine/oOOOoo00;)Lcom/ninja/engine/oOOOO0O;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oOOOO0O;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOOOO0O;-><init>(Lcom/ninja/engine/oOOOoo00;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public final OooO()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOOO0O;->OooO:I

    .line 2
    .line 3
    const/16 v1, 0xc8

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v1, 0x12c

    .line 8
    .line 9
    if-ge v0, v1, :cond_0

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

.method public final OooO00o(Lcom/ninja/engine/oOOOO00;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/IllegalAccessException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOOO0O;->OooO:I

    .line 2
    .line 3
    const/16 v1, 0x1a0

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOOO0O;->OooO0oo(Lcom/ninja/engine/oOOOO00;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOO0O;->OooOO0()V

    .line 19
    .line 20
    .line 21
    :cond_2
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOO0O;->OooO0o()V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 25
    .line 26
    const-wide/16 v0, 0x0

    .line 27
    .line 28
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/oOOOoo00;->Oooo0O0(J)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/oOOOoo00;->o000oOoO(J)V

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lcom/ninja/engine/oO00OoOo;->OooO0Oo()Lcom/ninja/engine/oO00OoOo;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Lcom/ninja/engine/oO00OoOo;->OooO0OO()Lcom/ninja/engine/ooOO00Oo;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iput-object p1, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oO:Lcom/ninja/engine/ooOO00Oo;

    .line 45
    .line 46
    iget-object v0, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 47
    .line 48
    invoke-interface {p1, v0}, Lcom/ninja/engine/ooOO00Oo;->OooO0oo(Lcom/ninja/engine/oOOOoo00;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oO:Lcom/ninja/engine/ooOO00Oo;

    .line 52
    .line 53
    iget-object v0, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 54
    .line 55
    invoke-static {p1, v0}, Lcom/ninja/engine/hF;->OooO0Oo(Lcom/ninja/engine/ooOO00Oo;Lcom/ninja/engine/oOOOoo00;)Lcom/ninja/engine/ooOO00Oo;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oO:Lcom/ninja/engine/ooOO00Oo;

    .line 60
    .line 61
    invoke-interface {p1}, Lcom/ninja/engine/ooOO00Oo;->OooOOo()I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    iput p1, p0, Lcom/ninja/engine/oOOOO0O;->OooO:I

    .line 66
    .line 67
    const/4 p1, 0x1

    .line 68
    return p1
.end method

.method public final OooO0O0(Lcom/ninja/engine/oOooO0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oO:Lcom/ninja/engine/ooOO00Oo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-interface {v0}, Lcom/ninja/engine/ooOO00Oo;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 11
    .line 12
    .line 13
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOO0O;->OooO0o0:Ljava/io/InputStream;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    :try_start_1
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :catch_1
    move-exception v0

    .line 22
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_1
    if-eqz p1, :cond_2

    .line 26
    .line 27
    :try_start_2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOOO0O;->OooOOO(Lcom/ninja/engine/oOooO0;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    .line 29
    .line 30
    goto :goto_4

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto :goto_2

    .line 33
    :catch_2
    move-exception v0

    .line 34
    :try_start_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 35
    .line 36
    .line 37
    goto :goto_4

    .line 38
    :goto_2
    :try_start_4
    invoke-interface {p1}, Lcom/ninja/engine/oOooO0;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 39
    .line 40
    .line 41
    goto :goto_3

    .line 42
    :catch_3
    move-exception p1

    .line 43
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 44
    .line 45
    .line 46
    :goto_3
    throw v0

    .line 47
    :cond_2
    :goto_4
    if-eqz p1, :cond_3

    .line 48
    .line 49
    :try_start_5
    invoke-interface {p1}, Lcom/ninja/engine/oOooO0;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 50
    .line 51
    .line 52
    goto :goto_5

    .line 53
    :catch_4
    move-exception p1

    .line 54
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 55
    .line 56
    .line 57
    :cond_3
    :goto_5
    return-void
.end method

.method public final OooO0OO(Ljava/io/InputStream;)Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :try_start_0
    new-instance v2, Ljava/io/BufferedReader;

    .line 10
    .line 11
    new-instance v3, Ljava/io/InputStreamReader;

    .line 12
    .line 13
    invoke-direct {v3, p1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {v2, v3}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 17
    .line 18
    .line 19
    :goto_0
    :try_start_1
    invoke-virtual {v2}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    move-object v1, v2

    .line 31
    goto :goto_1

    .line 32
    :catch_0
    nop

    .line 33
    move-object v1, v2

    .line 34
    goto :goto_2

    .line 35
    :cond_0
    :try_start_2
    invoke-virtual {v2}, Ljava/io/BufferedReader;->close()V
    :try_end_2
    .catch Ljava/lang/NullPointerException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_3

    .line 36
    .line 37
    .line 38
    goto :goto_3

    .line 39
    :catchall_1
    move-exception p1

    .line 40
    goto :goto_1

    .line 41
    :catch_1
    nop

    .line 42
    goto :goto_2

    .line 43
    :goto_1
    if-eqz v1, :cond_1

    .line 44
    .line 45
    :try_start_3
    invoke-virtual {v1}, Ljava/io/BufferedReader;->close()V
    :try_end_3
    .catch Ljava/lang/NullPointerException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    .line 46
    .line 47
    .line 48
    :catch_2
    :cond_1
    throw p1

    .line 49
    :goto_2
    if-eqz v1, :cond_2

    .line 50
    .line 51
    :try_start_4
    invoke-virtual {v1}, Ljava/io/BufferedReader;->close()V
    :try_end_4
    .catch Ljava/lang/NullPointerException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 52
    .line 53
    .line 54
    :catch_3
    :cond_2
    :goto_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    return-object p1
.end method

.method public final OooO0o()V
    .locals 2

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooOO0o:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final OooO0o0()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/oOOOO00;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oOOOO00;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOOo()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOO00;->OooOOO0(I)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOooo()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOO00;->OooOOOo(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooOO0:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOO00;->OooOO0O(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOOo0()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOO00;->OooO(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOo00()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOO00;->OooOO0o(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOOoo()J

    .line 50
    .line 51
    .line 52
    move-result-wide v1

    .line 53
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOOOO00;->OooOO0(J)V

    .line 54
    .line 55
    .line 56
    iget-wide v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oo:J

    .line 57
    .line 58
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOOOO00;->OooOOOO(J)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 62
    .line 63
    .line 64
    move-result-wide v1

    .line 65
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOOOO00;->OooOOO(J)V

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lcom/ninja/engine/oO00OoOo;->OooO0Oo()Lcom/ninja/engine/oO00OoOo;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v1}, Lcom/ninja/engine/oO00OoOo;->OooO0O0()Lcom/ninja/engine/oO0oo;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-interface {v1, v0}, Lcom/ninja/engine/oO0oo;->OooO0O0(Lcom/ninja/engine/oOOOO00;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final OooO0oO()Lcom/ninja/engine/oOOOO00;
    .locals 2

    .line 1
    invoke-static {}, Lcom/ninja/engine/oO00OoOo;->OooO0Oo()Lcom/ninja/engine/oO00OoOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oO00OoOo;->OooO0O0()Lcom/ninja/engine/oO0oo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOOo()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-interface {v0, v1}, Lcom/ninja/engine/oO0oo;->OooO0o0(I)Lcom/ninja/engine/oOOOO00;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public final OooO0oo(Lcom/ninja/engine/oOOOO00;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOO0O;->OooOO0:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/oOOOO00;->OooO0OO()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/ninja/engine/oOOOO00;->OooO0OO()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, Lcom/ninja/engine/oOOOO0O;->OooOO0:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    :goto_0
    return p1
.end method

.method public final OooOO0()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/ninja/engine/oO00OoOo;->OooO0Oo()Lcom/ninja/engine/oO00OoOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oO00OoOo;->OooO0O0()Lcom/ninja/engine/oO0oo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOOo()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-interface {v0, v1}, Lcom/ninja/engine/oO0oo;->remove(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public OooOO0O()Lcom/ninja/engine/Tm;
    .locals 12

    .line 1
    new-instance v0, Lcom/ninja/engine/Tm;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Tm;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOoo0()Lcom/ninja/engine/uv;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, Lcom/ninja/engine/uv;->OooOo0o:Lcom/ninja/engine/uv;

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, v3}, Lcom/ninja/engine/Tm;->OooO0o0(Z)V

    .line 18
    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOoo0()Lcom/ninja/engine/uv;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sget-object v4, Lcom/ninja/engine/uv;->OooOo0:Lcom/ninja/engine/uv;

    .line 28
    .line 29
    if-ne v1, v4, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0, v3}, Lcom/ninja/engine/Tm;->OooO0oO(Z)V

    .line 32
    .line 33
    .line 34
    return-object v0

    .line 35
    :cond_1
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOo0o()Lcom/ninja/engine/Wb;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    new-instance v1, Lcom/ninja/engine/ei;

    .line 44
    .line 45
    iget-object v5, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 46
    .line 47
    invoke-virtual {v5}, Lcom/ninja/engine/oOOOoo00;->OooOo0o()Lcom/ninja/engine/Wb;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-direct {v1, v5}, Lcom/ninja/engine/ei;-><init>(Lcom/ninja/engine/Wb;)V

    .line 52
    .line 53
    .line 54
    iput-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO0O0:Lcom/ninja/engine/ei;

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    goto/16 :goto_9

    .line 59
    .line 60
    :catch_0
    move-exception v1

    .line 61
    goto/16 :goto_7

    .line 62
    .line 63
    :catch_1
    move-exception v1

    .line 64
    goto/16 :goto_7

    .line 65
    .line 66
    :cond_2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 67
    .line 68
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOOo0()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iget-object v5, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 73
    .line 74
    invoke-virtual {v5}, Lcom/ninja/engine/oOOOoo00;->OooOo00()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    invoke-static {v1, v5}, Lcom/ninja/engine/hF;->OooO0o0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iput-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooOO0o:Ljava/lang/String;

    .line 83
    .line 84
    new-instance v1, Ljava/io/File;

    .line 85
    .line 86
    iget-object v5, p0, Lcom/ninja/engine/oOOOO0O;->OooOO0o:Ljava/lang/String;

    .line 87
    .line 88
    invoke-direct {v1, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOO0O;->OooO0oO()Lcom/ninja/engine/oOOOO00;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    const/4 v6, 0x0

    .line 96
    const-wide/16 v7, 0x0

    .line 97
    .line 98
    if-eqz v5, :cond_4

    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 101
    .line 102
    .line 103
    move-result v9

    .line 104
    if-eqz v9, :cond_3

    .line 105
    .line 106
    iget-object v9, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 107
    .line 108
    invoke-virtual {v5}, Lcom/ninja/engine/oOOOO00;->OooO0oO()J

    .line 109
    .line 110
    .line 111
    move-result-wide v10

    .line 112
    invoke-virtual {v9, v10, v11}, Lcom/ninja/engine/oOOOoo00;->o000oOoO(J)V

    .line 113
    .line 114
    .line 115
    iget-object v9, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 116
    .line 117
    invoke-virtual {v5}, Lcom/ninja/engine/oOOOO00;->OooO0O0()J

    .line 118
    .line 119
    .line 120
    move-result-wide v10

    .line 121
    invoke-virtual {v9, v10, v11}, Lcom/ninja/engine/oOOOoo00;->Oooo0O0(J)V

    .line 122
    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_3
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOO0O;->OooOO0()V

    .line 126
    .line 127
    .line 128
    iget-object v5, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 129
    .line 130
    invoke-virtual {v5, v7, v8}, Lcom/ninja/engine/oOOOoo00;->Oooo0O0(J)V

    .line 131
    .line 132
    .line 133
    iget-object v5, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 134
    .line 135
    invoke-virtual {v5, v7, v8}, Lcom/ninja/engine/oOOOoo00;->o000oOoO(J)V

    .line 136
    .line 137
    .line 138
    move-object v5, v6

    .line 139
    :cond_4
    :goto_1
    invoke-static {}, Lcom/ninja/engine/oO00OoOo;->OooO0Oo()Lcom/ninja/engine/oO00OoOo;

    .line 140
    .line 141
    .line 142
    move-result-object v9

    .line 143
    invoke-virtual {v9}, Lcom/ninja/engine/oO00OoOo;->OooO0OO()Lcom/ninja/engine/ooOO00Oo;

    .line 144
    .line 145
    .line 146
    move-result-object v9

    .line 147
    iput-object v9, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oO:Lcom/ninja/engine/ooOO00Oo;

    .line 148
    .line 149
    iget-object v10, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 150
    .line 151
    invoke-interface {v9, v10}, Lcom/ninja/engine/ooOO00Oo;->OooO0oo(Lcom/ninja/engine/oOOOoo00;)V

    .line 152
    .line 153
    .line 154
    iget-object v9, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 155
    .line 156
    invoke-virtual {v9}, Lcom/ninja/engine/oOOOoo00;->OooOoo0()Lcom/ninja/engine/uv;

    .line 157
    .line 158
    .line 159
    move-result-object v9

    .line 160
    if-ne v9, v2, :cond_5

    .line 161
    .line 162
    :goto_2
    invoke-virtual {v0, v3}, Lcom/ninja/engine/Tm;->OooO0o0(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 163
    .line 164
    .line 165
    :goto_3
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO0o:Lcom/ninja/engine/oOooO0;

    .line 166
    .line 167
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oOOOO0O;->OooO0O0(Lcom/ninja/engine/oOooO0;)V

    .line 168
    .line 169
    .line 170
    return-object v0

    .line 171
    :cond_5
    :try_start_1
    iget-object v9, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 172
    .line 173
    invoke-virtual {v9}, Lcom/ninja/engine/oOOOoo00;->OooOoo0()Lcom/ninja/engine/uv;

    .line 174
    .line 175
    .line 176
    move-result-object v9

    .line 177
    if-ne v9, v4, :cond_6

    .line 178
    .line 179
    :goto_4
    invoke-virtual {v0, v3}, Lcom/ninja/engine/Tm;->OooO0oO(Z)V

    .line 180
    .line 181
    .line 182
    goto :goto_3

    .line 183
    :cond_6
    iget-object v9, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oO:Lcom/ninja/engine/ooOO00Oo;

    .line 184
    .line 185
    iget-object v10, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 186
    .line 187
    invoke-static {v9, v10}, Lcom/ninja/engine/hF;->OooO0Oo(Lcom/ninja/engine/ooOO00Oo;Lcom/ninja/engine/oOOOoo00;)Lcom/ninja/engine/ooOO00Oo;

    .line 188
    .line 189
    .line 190
    move-result-object v9

    .line 191
    iput-object v9, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oO:Lcom/ninja/engine/ooOO00Oo;

    .line 192
    .line 193
    invoke-interface {v9}, Lcom/ninja/engine/ooOO00Oo;->OooOOo()I

    .line 194
    .line 195
    .line 196
    move-result v9

    .line 197
    iput v9, p0, Lcom/ninja/engine/oOOOO0O;->OooO:I

    .line 198
    .line 199
    iget-object v9, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oO:Lcom/ninja/engine/ooOO00Oo;

    .line 200
    .line 201
    const-string v10, "ETag"

    .line 202
    .line 203
    invoke-interface {v9, v10}, Lcom/ninja/engine/ooOO00Oo;->OooO0O0(Ljava/lang/String;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    iput-object v9, p0, Lcom/ninja/engine/oOOOO0O;->OooOO0:Ljava/lang/String;

    .line 208
    .line 209
    invoke-virtual {p0, v5}, Lcom/ninja/engine/oOOOO0O;->OooO00o(Lcom/ninja/engine/oOOOO00;)Z

    .line 210
    .line 211
    .line 212
    move-result v9

    .line 213
    if-eqz v9, :cond_7

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :cond_7
    move-object v6, v5

    .line 217
    :goto_5
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOO0O;->OooO()Z

    .line 218
    .line 219
    .line 220
    move-result v5

    .line 221
    if-nez v5, :cond_8

    .line 222
    .line 223
    new-instance v1, Lcom/ninja/engine/oOoO0ooO;

    .line 224
    .line 225
    invoke-direct {v1}, Lcom/ninja/engine/oOoO0ooO;-><init>()V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v1, v3}, Lcom/ninja/engine/oOoO0ooO;->OooOO0O(Z)V

    .line 229
    .line 230
    .line 231
    iget-object v2, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oO:Lcom/ninja/engine/ooOO00Oo;

    .line 232
    .line 233
    invoke-interface {v2}, Lcom/ninja/engine/ooOO00Oo;->OooO00o()Ljava/io/InputStream;

    .line 234
    .line 235
    .line 236
    move-result-object v2

    .line 237
    invoke-virtual {p0, v2}, Lcom/ninja/engine/oOOOO0O;->OooO0OO(Ljava/io/InputStream;)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    invoke-virtual {v1, v2}, Lcom/ninja/engine/oOoO0ooO;->OooOO0o(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    iget-object v2, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oO:Lcom/ninja/engine/ooOO00Oo;

    .line 245
    .line 246
    invoke-interface {v2}, Lcom/ninja/engine/ooOO00Oo;->OooOO0O()Ljava/util/Map;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-virtual {v1, v2}, Lcom/ninja/engine/oOoO0ooO;->OooO(Ljava/util/Map;)V

    .line 251
    .line 252
    .line 253
    iget v2, p0, Lcom/ninja/engine/oOOOO0O;->OooO:I

    .line 254
    .line 255
    invoke-virtual {v1, v2}, Lcom/ninja/engine/oOoO0ooO;->OooOO0(I)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v0, v1}, Lcom/ninja/engine/Tm;->OooO0o(Lcom/ninja/engine/oOoO0ooO;)V

    .line 259
    .line 260
    .line 261
    goto :goto_3

    .line 262
    :cond_8
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOO0O;->OooOOO0()V

    .line 263
    .line 264
    .line 265
    iget-object v5, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 266
    .line 267
    invoke-virtual {v5}, Lcom/ninja/engine/oOOOoo00;->OooOooO()J

    .line 268
    .line 269
    .line 270
    move-result-wide v9

    .line 271
    iput-wide v9, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oo:J

    .line 272
    .line 273
    iget-boolean v5, p0, Lcom/ninja/engine/oOOOO0O;->OooOO0O:Z

    .line 274
    .line 275
    if-nez v5, :cond_9

    .line 276
    .line 277
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOO0O;->OooO0o()V

    .line 278
    .line 279
    .line 280
    :cond_9
    iget-wide v9, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oo:J

    .line 281
    .line 282
    cmp-long v5, v9, v7

    .line 283
    .line 284
    if-nez v5, :cond_a

    .line 285
    .line 286
    iget-object v5, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oO:Lcom/ninja/engine/ooOO00Oo;

    .line 287
    .line 288
    invoke-interface {v5}, Lcom/ninja/engine/ooOO00Oo;->OooOoO0()J

    .line 289
    .line 290
    .line 291
    move-result-wide v9

    .line 292
    iput-wide v9, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oo:J

    .line 293
    .line 294
    iget-object v5, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 295
    .line 296
    invoke-virtual {v5, v9, v10}, Lcom/ninja/engine/oOOOoo00;->o000oOoO(J)V

    .line 297
    .line 298
    .line 299
    :cond_a
    iget-boolean v5, p0, Lcom/ninja/engine/oOOOO0O;->OooOO0O:Z

    .line 300
    .line 301
    if-eqz v5, :cond_b

    .line 302
    .line 303
    if-nez v6, :cond_b

    .line 304
    .line 305
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOO0O;->OooO0o0()V

    .line 306
    .line 307
    .line 308
    :cond_b
    iget-object v5, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 309
    .line 310
    invoke-virtual {v5}, Lcom/ninja/engine/oOOOoo00;->OooOoo0()Lcom/ninja/engine/uv;

    .line 311
    .line 312
    .line 313
    move-result-object v5

    .line 314
    if-ne v5, v2, :cond_c

    .line 315
    .line 316
    goto/16 :goto_2

    .line 317
    .line 318
    :cond_c
    iget-object v5, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 319
    .line 320
    invoke-virtual {v5}, Lcom/ninja/engine/oOOOoo00;->OooOoo0()Lcom/ninja/engine/uv;

    .line 321
    .line 322
    .line 323
    move-result-object v5

    .line 324
    if-ne v5, v4, :cond_d

    .line 325
    .line 326
    goto/16 :goto_4

    .line 327
    .line 328
    :cond_d
    iget-object v5, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 329
    .line 330
    invoke-virtual {v5}, Lcom/ninja/engine/oOOOoo00;->OooOO0()V

    .line 331
    .line 332
    .line 333
    iget-object v5, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oO:Lcom/ninja/engine/ooOO00Oo;

    .line 334
    .line 335
    invoke-interface {v5}, Lcom/ninja/engine/ooOO00Oo;->OooOOO0()Ljava/io/InputStream;

    .line 336
    .line 337
    .line 338
    move-result-object v5

    .line 339
    iput-object v5, p0, Lcom/ninja/engine/oOOOO0O;->OooO0o0:Ljava/io/InputStream;

    .line 340
    .line 341
    const/16 v5, 0x1000

    .line 342
    .line 343
    new-array v6, v5, [B

    .line 344
    .line 345
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 346
    .line 347
    .line 348
    move-result v9

    .line 349
    if-nez v9, :cond_f

    .line 350
    .line 351
    invoke-virtual {v1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 352
    .line 353
    .line 354
    move-result-object v9

    .line 355
    if-eqz v9, :cond_e

    .line 356
    .line 357
    invoke-virtual {v1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 358
    .line 359
    .line 360
    move-result-object v9

    .line 361
    invoke-virtual {v9}, Ljava/io/File;->exists()Z

    .line 362
    .line 363
    .line 364
    move-result v9

    .line 365
    if-nez v9, :cond_e

    .line 366
    .line 367
    invoke-virtual {v1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 368
    .line 369
    .line 370
    move-result-object v9

    .line 371
    invoke-virtual {v9}, Ljava/io/File;->mkdirs()Z

    .line 372
    .line 373
    .line 374
    move-result v9

    .line 375
    if-eqz v9, :cond_f

    .line 376
    .line 377
    :cond_e
    invoke-virtual {v1}, Ljava/io/File;->createNewFile()Z

    .line 378
    .line 379
    .line 380
    :cond_f
    invoke-static {v1}, Lcom/ninja/engine/oOooO0O0;->OooO0Oo(Ljava/io/File;)Lcom/ninja/engine/oOooO0;

    .line 381
    .line 382
    .line 383
    move-result-object v1

    .line 384
    iput-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO0o:Lcom/ninja/engine/oOooO0;

    .line 385
    .line 386
    iget-boolean v1, p0, Lcom/ninja/engine/oOOOO0O;->OooOO0O:Z

    .line 387
    .line 388
    if-eqz v1, :cond_10

    .line 389
    .line 390
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 391
    .line 392
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOOoo()J

    .line 393
    .line 394
    .line 395
    move-result-wide v9

    .line 396
    cmp-long v1, v9, v7

    .line 397
    .line 398
    if-eqz v1, :cond_10

    .line 399
    .line 400
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO0o:Lcom/ninja/engine/oOooO0;

    .line 401
    .line 402
    iget-object v7, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 403
    .line 404
    invoke-virtual {v7}, Lcom/ninja/engine/oOOOoo00;->OooOOoo()J

    .line 405
    .line 406
    .line 407
    move-result-wide v7

    .line 408
    invoke-interface {v1, v7, v8}, Lcom/ninja/engine/oOooO0;->OooO0OO(J)V

    .line 409
    .line 410
    .line 411
    :cond_10
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 412
    .line 413
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOoo0()Lcom/ninja/engine/uv;

    .line 414
    .line 415
    .line 416
    move-result-object v1

    .line 417
    if-ne v1, v2, :cond_11

    .line 418
    .line 419
    goto/16 :goto_2

    .line 420
    .line 421
    :cond_11
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 422
    .line 423
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOoo0()Lcom/ninja/engine/uv;

    .line 424
    .line 425
    .line 426
    move-result-object v1

    .line 427
    if-ne v1, v4, :cond_12

    .line 428
    .line 429
    goto/16 :goto_4

    .line 430
    .line 431
    :cond_12
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO0o0:Ljava/io/InputStream;

    .line 432
    .line 433
    const/4 v2, 0x0

    .line 434
    invoke-virtual {v1, v6, v2, v5}, Ljava/io/InputStream;->read([BII)I

    .line 435
    .line 436
    .line 437
    move-result v1

    .line 438
    const/4 v4, -0x1

    .line 439
    if-ne v1, v4, :cond_14

    .line 440
    .line 441
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 442
    .line 443
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOOo0()Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v1

    .line 447
    iget-object v2, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 448
    .line 449
    invoke-virtual {v2}, Lcom/ninja/engine/oOOOoo00;->OooOo00()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v2

    .line 453
    invoke-static {v1, v2}, Lcom/ninja/engine/hF;->OooO0OO(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v1

    .line 457
    iget-object v2, p0, Lcom/ninja/engine/oOOOO0O;->OooOO0o:Ljava/lang/String;

    .line 458
    .line 459
    invoke-static {v2, v1}, Lcom/ninja/engine/hF;->OooO0oo(Ljava/lang/String;Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    invoke-virtual {v0, v3}, Lcom/ninja/engine/Tm;->OooO0oo(Z)V

    .line 463
    .line 464
    .line 465
    iget-boolean v1, p0, Lcom/ninja/engine/oOOOO0O;->OooOO0O:Z

    .line 466
    .line 467
    if-eqz v1, :cond_13

    .line 468
    .line 469
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOO0O;->OooOO0()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 470
    .line 471
    .line 472
    :cond_13
    :goto_6
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO0o:Lcom/ninja/engine/oOooO0;

    .line 473
    .line 474
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oOOOO0O;->OooO0O0(Lcom/ninja/engine/oOooO0;)V

    .line 475
    .line 476
    .line 477
    goto :goto_8

    .line 478
    :cond_14
    :try_start_2
    iget-object v4, p0, Lcom/ninja/engine/oOOOO0O;->OooO0o:Lcom/ninja/engine/oOooO0;

    .line 479
    .line 480
    invoke-interface {v4, v6, v2, v1}, Lcom/ninja/engine/oOooO0;->OooO([BII)V

    .line 481
    .line 482
    .line 483
    iget-object v2, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 484
    .line 485
    invoke-virtual {v2}, Lcom/ninja/engine/oOOOoo00;->OooOOoo()J

    .line 486
    .line 487
    .line 488
    move-result-wide v7

    .line 489
    int-to-long v9, v1

    .line 490
    add-long/2addr v7, v9

    .line 491
    invoke-virtual {v2, v7, v8}, Lcom/ninja/engine/oOOOoo00;->Oooo0O0(J)V

    .line 492
    .line 493
    .line 494
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOO0O;->OooOO0o()V

    .line 495
    .line 496
    .line 497
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO0o:Lcom/ninja/engine/oOooO0;

    .line 498
    .line 499
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oOOOO0O;->OooOOOO(Lcom/ninja/engine/oOooO0;)V

    .line 500
    .line 501
    .line 502
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 503
    .line 504
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOoo0()Lcom/ninja/engine/uv;

    .line 505
    .line 506
    .line 507
    move-result-object v1

    .line 508
    sget-object v2, Lcom/ninja/engine/uv;->OooOo0o:Lcom/ninja/engine/uv;

    .line 509
    .line 510
    if-ne v1, v2, :cond_15

    .line 511
    .line 512
    goto/16 :goto_2

    .line 513
    .line 514
    :cond_15
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 515
    .line 516
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOoo0()Lcom/ninja/engine/uv;

    .line 517
    .line 518
    .line 519
    move-result-object v1

    .line 520
    sget-object v2, Lcom/ninja/engine/uv;->OooOo0:Lcom/ninja/engine/uv;

    .line 521
    .line 522
    if-ne v1, v2, :cond_12

    .line 523
    .line 524
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO0o:Lcom/ninja/engine/oOooO0;

    .line 525
    .line 526
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oOOOO0O;->OooOOO(Lcom/ninja/engine/oOooO0;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 527
    .line 528
    .line 529
    goto/16 :goto_4

    .line 530
    .line 531
    :goto_7
    :try_start_3
    iget-boolean v2, p0, Lcom/ninja/engine/oOOOO0O;->OooOO0O:Z

    .line 532
    .line 533
    if-nez v2, :cond_16

    .line 534
    .line 535
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOO0O;->OooO0o()V

    .line 536
    .line 537
    .line 538
    :cond_16
    new-instance v2, Lcom/ninja/engine/oOoO0ooO;

    .line 539
    .line 540
    invoke-direct {v2}, Lcom/ninja/engine/oOoO0ooO;-><init>()V

    .line 541
    .line 542
    .line 543
    invoke-virtual {v2, v3}, Lcom/ninja/engine/oOoO0ooO;->OooO0oO(Z)V

    .line 544
    .line 545
    .line 546
    invoke-virtual {v2, v1}, Lcom/ninja/engine/oOoO0ooO;->OooO0oo(Ljava/lang/Throwable;)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {v0, v2}, Lcom/ninja/engine/Tm;->OooO0o(Lcom/ninja/engine/oOoO0ooO;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 550
    .line 551
    .line 552
    goto :goto_6

    .line 553
    :goto_8
    return-object v0

    .line 554
    :goto_9
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O;->OooO0o:Lcom/ninja/engine/oOooO0;

    .line 555
    .line 556
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oOOOO0O;->OooO0O0(Lcom/ninja/engine/oOooO0;)V

    .line 557
    .line 558
    .line 559
    throw v0
.end method

.method public final OooOO0o()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOoo00;->OooOoo0()Lcom/ninja/engine/uv;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/ninja/engine/uv;->OooOo0o:Lcom/ninja/engine/uv;

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oOOOO0O;->OooO0O0:Lcom/ninja/engine/ei;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    new-instance v1, Lcom/ninja/engine/di;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 18
    .line 19
    invoke-virtual {v2}, Lcom/ninja/engine/oOOOoo00;->OooOOoo()J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    iget-wide v4, p0, Lcom/ninja/engine/oOOOO0O;->OooO0oo:J

    .line 24
    .line 25
    invoke-direct {v1, v2, v3, v4, v5}, Lcom/ninja/engine/di;-><init>(JJ)V

    .line 26
    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    invoke-virtual {v0, v2, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public final OooOOO(Lcom/ninja/engine/oOooO0;)V
    .locals 6

    .line 1
    :try_start_0
    invoke-interface {p1}, Lcom/ninja/engine/oOooO0;->OooO0O0()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/ninja/engine/oOOOO0O;->OooOO0O:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/ninja/engine/oO00OoOo;->OooO0Oo()Lcom/ninja/engine/oO00OoOo;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Lcom/ninja/engine/oO00OoOo;->OooO0O0()Lcom/ninja/engine/oO0oo;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object p1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/ninja/engine/oOOOoo00;->OooOOo()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iget-object p1, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/ninja/engine/oOOOoo00;->OooOOoo()J

    .line 25
    .line 26
    .line 27
    move-result-wide v2

    .line 28
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 29
    .line 30
    .line 31
    move-result-wide v4

    .line 32
    invoke-interface/range {v0 .. v5}, Lcom/ninja/engine/oO0oo;->OooO00o(IJJ)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception p1

    .line 37
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 38
    .line 39
    .line 40
    :cond_0
    :goto_0
    return-void
.end method

.method public final OooOOO0()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOOO0O;->OooO:I

    .line 2
    .line 3
    const/16 v1, 0xce

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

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
    iput-boolean v0, p0, Lcom/ninja/engine/oOOOO0O;->OooOO0O:Z

    .line 11
    .line 12
    return-void
.end method

.method public final OooOOOO(Lcom/ninja/engine/oOooO0;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOO0O;->OooO00o:Lcom/ninja/engine/oOOOoo00;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOoo00;->OooOOoo()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    iget-wide v4, p0, Lcom/ninja/engine/oOOOO0O;->OooO0Oo:J

    .line 12
    .line 13
    sub-long v4, v0, v4

    .line 14
    .line 15
    iget-wide v6, p0, Lcom/ninja/engine/oOOOO0O;->OooO0OO:J

    .line 16
    .line 17
    sub-long v6, v2, v6

    .line 18
    .line 19
    const-wide/32 v8, 0x10000

    .line 20
    .line 21
    .line 22
    cmp-long v10, v4, v8

    .line 23
    .line 24
    if-lez v10, :cond_0

    .line 25
    .line 26
    const-wide/16 v4, 0x7d0

    .line 27
    .line 28
    cmp-long v8, v6, v4

    .line 29
    .line 30
    if-lez v8, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOOO0O;->OooOOO(Lcom/ninja/engine/oOooO0;)V

    .line 33
    .line 34
    .line 35
    iput-wide v0, p0, Lcom/ninja/engine/oOOOO0O;->OooO0Oo:J

    .line 36
    .line 37
    iput-wide v2, p0, Lcom/ninja/engine/oOOOO0O;->OooO0OO:J

    .line 38
    .line 39
    :cond_0
    return-void
.end method
