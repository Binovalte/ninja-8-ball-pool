.class public final Lcom/ninja/engine/oooOOoOO;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oooOOoo;)Lcom/ninja/engine/oooOOOoo;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/oooOOo0;,
            Lcom/ninja/engine/oooOoO0;
        }
    .end annotation

    .line 1
    const-string v0, " to Json"

    .line 2
    .line 3
    const-string v1, "Failed parsing JSON source: "

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOoo;->OooOOo()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x1

    .line 10
    invoke-virtual {p1, v3}, Lcom/ninja/engine/oooOOoo;->oo000o(Z)V

    .line 11
    .line 12
    .line 13
    :try_start_0
    invoke-static {p1}, Lcom/ninja/engine/Jv;->OooO00o(Lcom/ninja/engine/oooOOoo;)Lcom/ninja/engine/oooOOOoo;

    .line 14
    .line 15
    .line 16
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/StackOverflowError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-virtual {p1, v2}, Lcom/ninja/engine/oooOOoo;->oo000o(Z)V

    .line 18
    .line 19
    .line 20
    return-object v0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v3

    .line 24
    :try_start_1
    new-instance v4, Lcom/ninja/engine/oooOOoO;

    .line 25
    .line 26
    new-instance v5, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-direct {v4, v0, v3}, Lcom/ninja/engine/oooOOoO;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    throw v4

    .line 48
    :catch_1
    move-exception v3

    .line 49
    new-instance v4, Lcom/ninja/engine/oooOOoO;

    .line 50
    .line 51
    new-instance v5, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-direct {v4, v0, v3}, Lcom/ninja/engine/oooOOoO;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    throw v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    :goto_0
    invoke-virtual {p1, v2}, Lcom/ninja/engine/oooOOoo;->oo000o(Z)V

    .line 74
    .line 75
    .line 76
    throw v0
.end method

.method public OooO0O0(Ljava/io/Reader;)Lcom/ninja/engine/oooOOOoo;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/oooOOo0;,
            Lcom/ninja/engine/oooOoO0;
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, Lcom/ninja/engine/oooOOoo;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/oooOOoo;-><init>(Ljava/io/Reader;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oooOOoOO;->OooO00o(Lcom/ninja/engine/oooOOoo;)Lcom/ninja/engine/oooOOOoo;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOOoo;->OooOo00()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/ninja/engine/oooOOoo;->OooooOo()Lcom/ninja/engine/oooOoO0O;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lcom/ninja/engine/oooOoO0O;->OooOoo0:Lcom/ninja/engine/oooOoO0O;

    .line 21
    .line 22
    if-ne v0, v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance p1, Lcom/ninja/engine/oooOoO0;

    .line 26
    .line 27
    const-string v0, "Did not consume the entire document."

    .line 28
    .line 29
    invoke-direct {p1, v0}, Lcom/ninja/engine/oooOoO0;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p1
    :try_end_0
    .catch Lcom/ninja/engine/v0; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    :catch_0
    move-exception p1

    .line 34
    goto :goto_1

    .line 35
    :catch_1
    move-exception p1

    .line 36
    goto :goto_2

    .line 37
    :catch_2
    move-exception p1

    .line 38
    goto :goto_3

    .line 39
    :cond_1
    :goto_0
    return-object p1

    .line 40
    :goto_1
    new-instance v0, Lcom/ninja/engine/oooOoO0;

    .line 41
    .line 42
    invoke-direct {v0, p1}, Lcom/ninja/engine/oooOoO0;-><init>(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    throw v0

    .line 46
    :goto_2
    new-instance v0, Lcom/ninja/engine/oooOOo0;

    .line 47
    .line 48
    invoke-direct {v0, p1}, Lcom/ninja/engine/oooOOo0;-><init>(Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    throw v0

    .line 52
    :goto_3
    new-instance v0, Lcom/ninja/engine/oooOoO0;

    .line 53
    .line 54
    invoke-direct {v0, p1}, Lcom/ninja/engine/oooOoO0;-><init>(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    throw v0
.end method

.method public OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oooOOOoo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/oooOoO0;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/StringReader;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oooOOoOO;->OooO0O0(Ljava/io/Reader;)Lcom/ninja/engine/oooOOOoo;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method
