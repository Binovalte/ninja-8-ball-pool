.class public Lcom/ninja/engine/dA;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/dA$OooO0O0;
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/ooOo00oO;

.field public final OooO0O0:Lcom/ninja/engine/oO0oOooO;


# direct methods
.method public constructor <init>()V
    .locals 7

    .line 1
    const-string v0, "UTC"

    invoke-static {v0}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    invoke-direct/range {v1 .. v6}, Lcom/ninja/engine/dA;-><init>(IIILjava/util/TimeZone;Z)V

    return-void
.end method

.method public constructor <init>(IIILjava/util/TimeZone;Z)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/ooOo00oO;

    invoke-direct {v0, p1, p2, p3}, Lcom/ninja/engine/ooOo00oO;-><init>(III)V

    iput-object v0, p0, Lcom/ninja/engine/dA;->OooO00o:Lcom/ninja/engine/ooOo00oO;

    new-instance p1, Lcom/ninja/engine/oO0oOooO;

    invoke-direct {p1, p4, p5}, Lcom/ninja/engine/oO0oOooO;-><init>(Ljava/util/TimeZone;Z)V

    iput-object p1, p0, Lcom/ninja/engine/dA;->OooO0O0:Lcom/ninja/engine/oO0oOooO;

    return-void
.end method

.method public synthetic constructor <init>(IIILjava/util/TimeZone;ZLcom/ninja/engine/dA$OooO00o;)V
    .locals 0

    .line 3
    invoke-direct/range {p0 .. p5}, Lcom/ninja/engine/dA;-><init>(IIILjava/util/TimeZone;Z)V

    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Ljava/io/StringWriter;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/StringWriter;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/dA;->OooO0Oo(Ljava/lang/Object;Ljava/io/Writer;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    return-object p1

    .line 14
    :catch_0
    move-exception p1

    .line 15
    new-instance v0, Ljava/lang/RuntimeException;

    .line 16
    .line 17
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    throw v0
.end method

.method public OooO0O0(Ljava/lang/Object;Ljava/io/File;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/FileOutputStream;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/dA;->OooO0OO(Ljava/lang/Object;Ljava/io/OutputStream;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public OooO0OO(Ljava/lang/Object;Ljava/io/OutputStream;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/OutputStreamWriter;

    .line 2
    .line 3
    const-string v1, "UTF-8"

    .line 4
    .line 5
    invoke-direct {v0, p2, v1}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/dA;->OooO0Oo(Ljava/lang/Object;Ljava/io/Writer;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/io/OutputStreamWriter;->flush()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public OooO0Oo(Ljava/lang/Object;Ljava/io/Writer;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/EF;->OooO00o:Lcom/ninja/engine/EF;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/EF;->OooO00o(Ljava/lang/Object;)Lcom/ninja/engine/DF;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/ninja/engine/G0;->OooO00o:Lcom/ninja/engine/DF;

    .line 8
    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    sget-object v1, Lcom/ninja/engine/ub;->OooO00o:Lcom/ninja/engine/DF;

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    new-instance v0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v1, "An object of class "

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string p1, " cannot produce valid TOML. Please pass in a Map or a custom type."

    .line 40
    .line 41
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p2

    .line 52
    :cond_1
    :goto_0
    new-instance v1, Lcom/ninja/engine/lK;

    .line 53
    .line 54
    iget-object v2, p0, Lcom/ninja/engine/dA;->OooO00o:Lcom/ninja/engine/ooOo00oO;

    .line 55
    .line 56
    iget-object v3, p0, Lcom/ninja/engine/dA;->OooO0O0:Lcom/ninja/engine/oO0oOooO;

    .line 57
    .line 58
    invoke-direct {v1, v2, v3, p2}, Lcom/ninja/engine/lK;-><init>(Lcom/ninja/engine/ooOo00oO;Lcom/ninja/engine/oO0oOooO;Ljava/io/Writer;)V

    .line 59
    .line 60
    .line 61
    invoke-interface {v0, p1, v1}, Lcom/ninja/engine/DF;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/lK;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method
