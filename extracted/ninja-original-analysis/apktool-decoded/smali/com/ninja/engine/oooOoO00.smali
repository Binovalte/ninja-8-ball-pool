.class public final Lcom/ninja/engine/oooOoO00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Lcom/ninja/engine/oooOOOoo;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oooOOoo;

.field public final OooOo00:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/io/Reader;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/oooOOoo;

    invoke-direct {v0, p1}, Lcom/ninja/engine/oooOOoo;-><init>(Ljava/io/Reader;)V

    iput-object v0, p0, Lcom/ninja/engine/oooOoO00;->OooOOoo:Lcom/ninja/engine/oooOOoo;

    const/4 p1, 0x1

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oooOOoo;->oo000o(Z)V

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oooOoO00;->OooOo00:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 2
    new-instance v0, Ljava/io/StringReader;

    invoke-direct {v0, p1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lcom/ninja/engine/oooOoO00;-><init>(Ljava/io/Reader;)V

    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/oooOOOoo;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/oooOOoO;
        }
    .end annotation

    .line 1
    const-string v0, "Failed parsing JSON source to Json"

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/oooOoO00;->hasNext()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/oooOoO00;->OooOOoo:Lcom/ninja/engine/oooOOoo;

    .line 10
    .line 11
    invoke-static {v1}, Lcom/ninja/engine/Jv;->OooO00o(Lcom/ninja/engine/oooOOoo;)Lcom/ninja/engine/oooOOOoo;

    .line 12
    .line 13
    .line 14
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/StackOverflowError; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/ninja/engine/oooOOoO; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    return-object v0

    .line 16
    :catch_0
    move-exception v0

    .line 17
    goto :goto_0

    .line 18
    :catch_1
    move-exception v1

    .line 19
    goto :goto_1

    .line 20
    :catch_2
    move-exception v1

    .line 21
    goto :goto_2

    .line 22
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    instance-of v1, v1, Ljava/io/EOFException;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 33
    .line 34
    .line 35
    :cond_0
    throw v0

    .line 36
    :goto_1
    new-instance v2, Lcom/ninja/engine/oooOOoO;

    .line 37
    .line 38
    invoke-direct {v2, v0, v1}, Lcom/ninja/engine/oooOOoO;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    throw v2

    .line 42
    :goto_2
    new-instance v2, Lcom/ninja/engine/oooOOoO;

    .line 43
    .line 44
    invoke-direct {v2, v0, v1}, Lcom/ninja/engine/oooOOoO;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    throw v2

    .line 48
    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 51
    .line 52
    .line 53
    throw v0
.end method

.method public hasNext()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOoO00;->OooOo00:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/oooOoO00;->OooOOoo:Lcom/ninja/engine/oooOOoo;

    .line 5
    .line 6
    invoke-virtual {v1}, Lcom/ninja/engine/oooOOoo;->OooooOo()Lcom/ninja/engine/oooOoO0O;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    sget-object v2, Lcom/ninja/engine/oooOoO0O;->OooOoo0:Lcom/ninja/engine/oooOoO0O;
    :try_end_0
    .catch Lcom/ninja/engine/v0; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    if-eq v1, v2, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    :goto_0
    :try_start_1
    monitor-exit v0

    .line 18
    return v1

    .line 19
    :catchall_0
    move-exception v1

    .line 20
    goto :goto_3

    .line 21
    :catch_0
    move-exception v1

    .line 22
    goto :goto_1

    .line 23
    :catch_1
    move-exception v1

    .line 24
    goto :goto_2

    .line 25
    :goto_1
    new-instance v2, Lcom/ninja/engine/oooOOo0;

    .line 26
    .line 27
    invoke-direct {v2, v1}, Lcom/ninja/engine/oooOOo0;-><init>(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    throw v2

    .line 31
    :goto_2
    new-instance v2, Lcom/ninja/engine/oooOoO0;

    .line 32
    .line 33
    invoke-direct {v2, v1}, Lcom/ninja/engine/oooOoO0;-><init>(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    throw v2

    .line 37
    :goto_3
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    throw v1
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oooOoO00;->OooO00o()Lcom/ninja/engine/oooOOOoo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public remove()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method
