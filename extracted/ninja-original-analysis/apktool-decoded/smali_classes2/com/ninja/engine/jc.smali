.class public Lcom/ninja/engine/jc;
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

.field public OooO0O0:Landroid/app/ProgressDialog;

.field public OooO0OO:Lcom/ninja/engine/iQ;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/rQ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/iQ;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/jc;->OooO0o0(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final OooO00o()Lcom/ninja/engine/ic;
    .locals 10
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const-string v0, "X-xCode"

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v2, -0x1

    .line 9
    const/4 v3, 0x0

    .line 10
    :try_start_0
    iget-object v4, p0, Lcom/ninja/engine/jc;->OooO00o:Lcom/ninja/engine/rQ;

    .line 11
    .line 12
    iget-object v4, v4, Lcom/ninja/engine/rQ;->OooO0O0:Ljava/net/URL;

    .line 13
    .line 14
    invoke-virtual {v4}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    check-cast v4, Ljava/net/HttpURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 19
    .line 20
    :try_start_1
    iget-object v5, p0, Lcom/ninja/engine/jc;->OooO00o:Lcom/ninja/engine/rQ;

    .line 21
    .line 22
    iget-object v5, v5, Lcom/ninja/engine/rQ;->OooO0Oo:Lcom/ninja/engine/rQ$OooO00o;

    .line 23
    .line 24
    sget-object v6, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    .line 25
    .line 26
    if-ne v5, v6, :cond_0

    .line 27
    .line 28
    const-string v5, "POST"

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    move-object v3, v4

    .line 33
    goto/16 :goto_6

    .line 34
    .line 35
    :catch_0
    nop

    .line 36
    goto/16 :goto_7

    .line 37
    .line 38
    :cond_0
    const-string v5, "GET"

    .line 39
    .line 40
    :goto_0
    invoke-virtual {v4, v5}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const/16 v5, 0x15b3

    .line 44
    .line 45
    invoke-virtual {v4, v5}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, v5}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 49
    .line 50
    .line 51
    const/4 v5, 0x1

    .line 52
    invoke-virtual {v4, v5}, Ljava/net/URLConnection;->setDoInput(Z)V

    .line 53
    .line 54
    .line 55
    iget-object v6, p0, Lcom/ninja/engine/jc;->OooO00o:Lcom/ninja/engine/rQ;

    .line 56
    .line 57
    iget-object v6, v6, Lcom/ninja/engine/rQ;->OooO0OO:Lcom/ninja/engine/XP;

    .line 58
    .line 59
    if-eqz v6, :cond_1

    .line 60
    .line 61
    invoke-virtual {v4, v5}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    new-instance v7, Ljava/io/BufferedWriter;

    .line 69
    .line 70
    new-instance v8, Ljava/io/OutputStreamWriter;

    .line 71
    .line 72
    sget-object v9, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 73
    .line 74
    invoke-direct {v8, v6, v9}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    .line 75
    .line 76
    .line 77
    invoke-direct {v7, v8}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V

    .line 78
    .line 79
    .line 80
    iget-object v8, p0, Lcom/ninja/engine/jc;->OooO00o:Lcom/ninja/engine/rQ;

    .line 81
    .line 82
    iget-object v8, v8, Lcom/ninja/engine/rQ;->OooO0OO:Lcom/ninja/engine/XP;

    .line 83
    .line 84
    invoke-virtual {p0, v8}, Lcom/ninja/engine/jc;->OooO0OO(Ljava/util/Map;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    invoke-virtual {v7, v8}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v7}, Ljava/io/BufferedWriter;->flush()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v7}, Ljava/io/BufferedWriter;->close()V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v6}, Ljava/io/OutputStream;->close()V

    .line 98
    .line 99
    .line 100
    :cond_1
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 101
    .line 102
    .line 103
    move-result v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 104
    const/16 v6, 0xc8

    .line 105
    .line 106
    const-string v7, "\n"

    .line 107
    .line 108
    const/4 v8, 0x0

    .line 109
    if-ne v2, v6, :cond_4

    .line 110
    .line 111
    :try_start_2
    invoke-virtual {v4, v0}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    if-eqz v6, :cond_2

    .line 116
    .line 117
    invoke-virtual {v4, v0}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    move v2, v0

    .line 126
    :cond_2
    invoke-virtual {v4}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    new-instance v6, Ljava/io/BufferedReader;

    .line 131
    .line 132
    new-instance v9, Ljava/io/InputStreamReader;

    .line 133
    .line 134
    invoke-direct {v9, v0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 135
    .line 136
    .line 137
    invoke-direct {v6, v9}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 138
    .line 139
    .line 140
    :goto_1
    invoke-virtual {v6}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    if-eqz v0, :cond_6

    .line 145
    .line 146
    if-eqz v5, :cond_3

    .line 147
    .line 148
    const/4 v5, 0x0

    .line 149
    goto :goto_2

    .line 150
    :cond_3
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    :goto_2
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_4
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    new-instance v6, Ljava/io/BufferedReader;

    .line 162
    .line 163
    new-instance v9, Ljava/io/InputStreamReader;

    .line 164
    .line 165
    invoke-direct {v9, v0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 166
    .line 167
    .line 168
    invoke-direct {v6, v9}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 169
    .line 170
    .line 171
    :goto_3
    invoke-virtual {v6}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    if-eqz v0, :cond_6

    .line 176
    .line 177
    if-eqz v5, :cond_5

    .line 178
    .line 179
    const/4 v5, 0x0

    .line 180
    goto :goto_4

    .line 181
    :cond_5
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    :goto_4
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 185
    .line 186
    .line 187
    goto :goto_3

    .line 188
    :cond_6
    :goto_5
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 189
    .line 190
    .line 191
    goto :goto_8

    .line 192
    :catchall_1
    move-exception v0

    .line 193
    goto :goto_6

    .line 194
    :catch_1
    nop

    .line 195
    move-object v4, v3

    .line 196
    goto :goto_7

    .line 197
    :goto_6
    if-eqz v3, :cond_7

    .line 198
    .line 199
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 200
    .line 201
    .line 202
    :cond_7
    throw v0

    .line 203
    :goto_7
    if-eqz v4, :cond_8

    .line 204
    .line 205
    goto :goto_5

    .line 206
    :cond_8
    :goto_8
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->trimToSize()V

    .line 207
    .line 208
    .line 209
    new-instance v0, Lcom/ninja/engine/ic;

    .line 210
    .line 211
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-direct {v0, v2, v3, v1}, Lcom/ninja/engine/ic;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    return-object v0
.end method

.method public varargs OooO0O0([Lcom/ninja/engine/rQ;)Lcom/ninja/engine/ic;
    .locals 0
    .param p1    # [Lcom/ninja/engine/rQ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/jc;->OooO00o()Lcom/ninja/engine/ic;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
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
    .param p1    # Lcom/ninja/engine/ic;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroid/os/AsyncTask;->onPostExecute(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/jc;->OooO0OO:Lcom/ninja/engine/iQ;

    .line 5
    .line 6
    invoke-interface {v0, p1}, Lcom/ninja/engine/iQ;->OooO00o(Lcom/ninja/engine/ic;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/jc;->OooO0O0:Landroid/app/ProgressDialog;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/app/Dialog;->cancel()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final OooO0o0(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/jc;->OooO00o:Lcom/ninja/engine/rQ;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/jc;->OooO0OO:Lcom/ninja/engine/iQ;

    .line 4
    .line 5
    return-void
.end method

.method public bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # [Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    check-cast p1, [Lcom/ninja/engine/rQ;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/jc;->OooO0O0([Lcom/ninja/engine/rQ;)Lcom/ninja/engine/ic;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/ninja/engine/ic;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/jc;->OooO0Oo(Lcom/ninja/engine/ic;)V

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
    iget-object v0, p0, Lcom/ninja/engine/jc;->OooO00o:Lcom/ninja/engine/rQ;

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
    iget-object v1, p0, Lcom/ninja/engine/jc;->OooO00o:Lcom/ninja/engine/rQ;

    .line 13
    .line 14
    iget-object v1, v1, Lcom/ninja/engine/rQ;->OooO00o:Landroid/content/Context;

    .line 15
    .line 16
    invoke-direct {v0, v1}, Landroid/app/ProgressDialog;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/ninja/engine/jc;->OooO0O0:Landroid/app/ProgressDialog;

    .line 20
    .line 21
    const-string v1, "Connecting..."

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setTitle(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/ninja/engine/jc;->OooO0O0:Landroid/app/ProgressDialog;

    .line 27
    .line 28
    const-string v1, "Connecting, please wait..."

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/app/ProgressDialog;->setMessage(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/ninja/engine/jc;->OooO0O0:Landroid/app/ProgressDialog;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-virtual {v0, v1}, Landroid/app/ProgressDialog;->setIndeterminate(Z)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/ninja/engine/jc;->OooO0O0:Landroid/app/ProgressDialog;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/ninja/engine/jc;->OooO0O0:Landroid/app/ProgressDialog;

    .line 45
    .line 46
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method
