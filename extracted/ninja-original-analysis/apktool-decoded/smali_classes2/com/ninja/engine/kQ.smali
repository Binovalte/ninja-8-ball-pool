.class public Lcom/ninja/engine/kQ;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Lcom/ninja/engine/rQ;",
        "Ljava/lang/Integer;",
        "Lcom/ninja/engine/ic;",
        ">;"
    }
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/rQ;

.field public OooO0O0:Lcom/ninja/engine/iQ;

.field public OooO0OO:Landroid/app/ProgressDialog;

.field public OooO0Oo:Ljava/io/File;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/rQ;Ljava/io/File;Lcom/ninja/engine/iQ;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p3, p2}, Lcom/ninja/engine/kQ;->OooO0o0(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;Ljava/io/File;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final OooO00o(Ljava/net/URL;Ljava/util/Map;Lcom/ninja/engine/rQ$OooO00o;)Lcom/ninja/engine/ic;
    .locals 16
    .param p1    # Ljava/net/URL;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/rQ$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lcom/ninja/engine/rQ$OooO00o;",
            ")",
            "Lcom/ninja/engine/ic;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    const/4 v2, 0x0

    const/4 v3, 0x1

    .line 1
    const-string v4, "X-xCode"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v6, -0x1

    :try_start_0
    invoke-virtual/range {p1 .. p1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v8

    check-cast v8, Ljavax/net/ssl/HttpsURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_4
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    :try_start_1
    sget-object v9, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    move-object/from16 v10, p3

    if-ne v10, v9, :cond_0

    :try_start_2
    const-string v9, "POST"
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object v7, v8

    goto/16 :goto_8

    :catch_0
    move-exception v0

    goto/16 :goto_6

    :cond_0
    :try_start_3
    const-string v9, "GET"

    :goto_0
    invoke-virtual {v8, v9}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    const v9, 0x8235

    invoke-virtual {v8, v9}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    invoke-virtual {v8, v3}, Ljava/net/URLConnection;->setDoInput(Z)V

    invoke-virtual {v8, v3}, Ljava/net/URLConnection;->setDoOutput(Z)V

    invoke-virtual {v8}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v9

    new-instance v10, Ljava/io/BufferedWriter;

    new-instance v11, Ljava/io/OutputStreamWriter;

    sget-object v12, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v11, v9, v12}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    invoke-direct {v10, v11}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-eqz v0, :cond_1

    :try_start_4
    invoke-virtual {v1, v0}, Lcom/ninja/engine/kQ;->OooO0OO(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v10, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :cond_1
    :try_start_5
    invoke-virtual {v10}, Ljava/io/BufferedWriter;->flush()V

    invoke-virtual {v10}, Ljava/io/BufferedWriter;->close()V

    invoke-virtual {v9}, Ljava/io/OutputStream;->close()V

    invoke-virtual {v8}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v6

    const/16 v0, 0xc8

    if-ne v6, v0, :cond_4

    invoke-virtual {v8, v4}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {v8, v4}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v6

    const/16 v0, 0x3e7

    if-ne v6, v0, :cond_4

    const-string v0, "X-xF"

    invoke-virtual {v8, v0}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v4, "X-xSz"

    invoke-virtual {v8, v4}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v4

    int-to-long v9, v4

    if-eqz v0, :cond_4

    new-instance v4, Ljava/io/File;

    iget-object v11, v1, Lcom/ninja/engine/kQ;->OooO0Oo:Ljava/io/File;

    invoke-direct {v4, v11, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    move-result v11
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    if-eqz v11, :cond_2

    :try_start_6
    invoke-virtual {v4}, Ljava/io/File;->delete()Z
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :cond_2
    :try_start_7
    invoke-virtual {v4}, Ljava/io/File;->createNewFile()Z

    new-instance v11, Ljava/io/FileOutputStream;

    invoke-direct {v11, v4}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    invoke-virtual {v8}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v4

    const/16 v12, 0x1400

    new-array v12, v12, [B

    const-wide/16 v13, 0x0

    :goto_1
    invoke-virtual {v4, v12}, Ljava/io/InputStream;->read([B)I

    move-result v15

    if-lez v15, :cond_3

    invoke-virtual {v11, v12, v2, v15}, Ljava/io/FileOutputStream;->write([BII)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    move-object/from16 p1, v8

    int-to-long v7, v15

    add-long/2addr v13, v7

    long-to-float v7, v13

    const/high16 v8, 0x42c80000    # 100.0f

    mul-float v7, v7, v8

    long-to-float v8, v9

    div-float/2addr v7, v8

    float-to-int v7, v7

    :try_start_8
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    new-array v8, v3, [Ljava/lang/Integer;

    aput-object v7, v8, v2

    invoke-virtual {v1, v8}, Landroid/os/AsyncTask;->publishProgress([Ljava/lang/Object;)V

    move-object/from16 v8, p1

    goto :goto_1

    :catchall_1
    move-exception v0

    :goto_2
    move-object/from16 v7, p1

    goto/16 :goto_8

    :catch_1
    move-exception v0

    move-object/from16 v8, p1

    goto :goto_6

    :catchall_2
    move-exception v0

    move-object/from16 p1, v8

    goto :goto_2

    :catch_2
    move-exception v0

    move-object/from16 p1, v8

    goto :goto_6

    :cond_3
    move-object/from16 p1, v8

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    :try_start_9
    invoke-virtual {v11}, Ljava/io/OutputStream;->flush()V

    invoke-virtual {v11}, Ljava/io/FileOutputStream;->close()V

    invoke-virtual {v4}, Ljava/io/InputStream;->close()V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_3
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    move-object v5, v2

    goto :goto_5

    :catch_3
    move-exception v0

    move-object/from16 v8, p1

    move-object v5, v2

    goto :goto_6

    :cond_4
    move-object/from16 p1, v8

    goto :goto_5

    :cond_5
    move-object/from16 p1, v8

    :try_start_a
    invoke-virtual/range {p1 .. p1}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    new-instance v4, Ljava/io/BufferedReader;

    new-instance v7, Ljava/io/InputStreamReader;

    invoke-direct {v7, v0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    invoke-direct {v4, v7}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    :goto_3
    invoke-virtual {v4}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_7

    if-eqz v3, :cond_6

    const/4 v3, 0x0

    goto :goto_4

    :cond_6
    const-string v7, "\n"

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_4
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    goto :goto_3

    :cond_7
    :goto_5
    invoke-virtual/range {p1 .. p1}, Ljava/net/HttpURLConnection;->disconnect()V

    goto :goto_7

    :catchall_3
    move-exception v0

    const/4 v7, 0x0

    goto :goto_8

    :catch_4
    move-exception v0

    const/4 v8, 0x0

    :goto_6
    :try_start_b
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    if-eqz v8, :cond_8

    invoke-virtual {v8}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_8
    :goto_7
    new-instance v0, Lcom/ninja/engine/ic;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    invoke-direct {v0, v6, v3, v2}, Lcom/ninja/engine/ic;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    return-object v0

    :goto_8
    if-eqz v7, :cond_9

    invoke-virtual {v7}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_9
    throw v0
.end method

.method public varargs OooO0O0([Lcom/ninja/engine/rQ;)Lcom/ninja/engine/ic;
    .locals 2
    .param p1    # [Lcom/ninja/engine/rQ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/kQ;->OooO00o:Lcom/ninja/engine/rQ;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/ninja/engine/rQ;->OooO0O0:Ljava/net/URL;

    .line 4
    .line 5
    iget-object v1, p1, Lcom/ninja/engine/rQ;->OooO0OO:Lcom/ninja/engine/XP;

    .line 6
    .line 7
    iget-object p1, p1, Lcom/ninja/engine/rQ;->OooO0Oo:Lcom/ninja/engine/rQ$OooO00o;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1, p1}, Lcom/ninja/engine/kQ;->OooO00o(Ljava/net/URL;Ljava/util/Map;Lcom/ninja/engine/rQ$OooO00o;)Lcom/ninja/engine/ic;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final OooO0OO(Ljava/util/Map;)Ljava/lang/String;
    .locals 5
    .param p1    # Ljava/util/Map;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v1, 0x1

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ljava/util/Map$Entry;

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    const-string v3, "&"

    .line 32
    .line 33
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    :goto_1
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Ljava/lang/String;

    .line 41
    .line 42
    const-string v4, "UTF-8"

    .line 43
    .line 44
    invoke-static {v3, v4}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v3, "="

    .line 52
    .line 53
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {v2, v4}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    return-object p1
.end method

.method public OooO0Oo(Lcom/ninja/engine/ic;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/os/AsyncTask;->onPostExecute(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/kQ;->OooO0OO:Landroid/app/ProgressDialog;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/app/Dialog;->cancel()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/kQ;->OooO0O0:Lcom/ninja/engine/iQ;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lcom/ninja/engine/iQ;->OooO00o(Lcom/ninja/engine/ic;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public varargs OooO0o([Ljava/lang/Integer;)V
    .locals 2
    .param p1    # [Ljava/lang/Integer;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroid/os/AsyncTask;->onProgressUpdate([Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/kQ;->OooO0OO:Landroid/app/ProgressDialog;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    aget-object p1, p1, v1

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1}, Landroid/app/ProgressDialog;->setProgress(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final OooO0o0(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;Ljava/io/File;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/kQ;->OooO00o:Lcom/ninja/engine/rQ;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/kQ;->OooO0O0:Lcom/ninja/engine/iQ;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/kQ;->OooO0Oo:Ljava/io/File;

    .line 6
    .line 7
    return-void
.end method

.method public bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # [Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p1, [Lcom/ninja/engine/rQ;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/kQ;->OooO0O0([Lcom/ninja/engine/rQ;)Lcom/ninja/engine/ic;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/ic;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/kQ;->OooO0Oo(Lcom/ninja/engine/ic;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onPreExecute()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/os/AsyncTask;->onPreExecute()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/kQ;->OooO00o:Lcom/ninja/engine/rQ;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/ninja/engine/rQ;->OooO00o:Landroid/content/Context;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Landroid/app/ProgressDialog;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/ninja/engine/kQ;->OooO00o:Lcom/ninja/engine/rQ;

    .line 13
    .line 14
    iget-object v1, v1, Lcom/ninja/engine/rQ;->OooO00o:Landroid/content/Context;

    .line 15
    .line 16
    invoke-direct {v0, v1}, Landroid/app/ProgressDialog;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/ninja/engine/kQ;->OooO0OO:Landroid/app/ProgressDialog;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-virtual {v0, v1}, Landroid/app/ProgressDialog;->setProgressStyle(I)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/ninja/engine/kQ;->OooO0OO:Landroid/app/ProgressDialog;

    .line 26
    .line 27
    const/16 v1, 0x64

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/app/ProgressDialog;->setMax(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/ninja/engine/kQ;->OooO0OO:Landroid/app/ProgressDialog;

    .line 33
    .line 34
    const-string v1, "Updating..."

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setTitle(Ljava/lang/CharSequence;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/ninja/engine/kQ;->OooO0OO:Landroid/app/ProgressDialog;

    .line 40
    .line 41
    const-string v1, "Updating, please wait..."

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/app/ProgressDialog;->setMessage(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/ninja/engine/kQ;->OooO0OO:Landroid/app/ProgressDialog;

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-virtual {v0, v1}, Landroid/app/ProgressDialog;->setIndeterminate(Z)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/ninja/engine/kQ;->OooO0OO:Landroid/app/ProgressDialog;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/ninja/engine/kQ;->OooO0OO:Landroid/app/ProgressDialog;

    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 60
    .line 61
    .line 62
    :cond_0
    return-void
.end method

.method public bridge synthetic onProgressUpdate([Ljava/lang/Object;)V
    .locals 0
    .param p1    # [Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p1, [Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/kQ;->OooO0o([Ljava/lang/Integer;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
