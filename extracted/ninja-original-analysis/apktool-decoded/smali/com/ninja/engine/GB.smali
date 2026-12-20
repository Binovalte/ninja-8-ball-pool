.class public Lcom/ninja/engine/GB;
.super Lcom/ninja/engine/oOOO0oO0;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x15
.end annotation


# instance fields
.field public OooO0OO:Landroid/content/Context;

.field public OooO0Oo:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOO0oO0;Landroid/content/Context;Landroid/net/Uri;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oOOO0oO0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/oOOO0oO0;-><init>(Lcom/ninja/engine/oOOO0oO0;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 7
    .line 8
    return-void
.end method

.method public static OooOo(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;
    .locals 0
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1, p2, p3}, Landroid/provider/DocumentsContract;->createDocument(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object p0

    .line 10
    :catch_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public static OooOo0o(Ljava/lang/AutoCloseable;)V
    .locals 0
    .param p0    # Ljava/lang/AutoCloseable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catch_0
    move-exception p0

    .line 8
    throw p0

    .line 9
    :catch_1
    :cond_0
    :goto_0
    return-void
.end method


# virtual methods
.method public OooO00o()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/oOOO0oO;->OooO00o(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public OooO0O0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/oOOO0oO;->OooO0O0(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oOOO0oO0;
    .locals 3
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 4
    .line 5
    const-string v2, "vnd.android.document/directory"

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, Lcom/ninja/engine/GB;->OooOo(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    new-instance v0, Lcom/ninja/engine/GB;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 16
    .line 17
    invoke-direct {v0, p0, v1, p1}, Lcom/ninja/engine/GB;-><init>(Lcom/ninja/engine/oOOO0oO0;Landroid/content/Context;Landroid/net/Uri;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    return-object v0
.end method

.method public OooO0Oo(Ljava/lang/String;Ljava/lang/String;)Lcom/ninja/engine/oOOO0oO0;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/GB;->OooOo(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance p2, Lcom/ninja/engine/GB;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 14
    .line 15
    invoke-direct {p2, p0, v0, p1}, Lcom/ninja/engine/GB;-><init>(Lcom/ninja/engine/oOOO0oO0;Landroid/content/Context;Landroid/net/Uri;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p2, 0x0

    .line 20
    :goto_0
    return-object p2
.end method

.method public OooO0o()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/oOOO0oO;->OooO0Oo(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public OooO0o0()Z
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 8
    .line 9
    invoke-static {v0, v1}, Landroid/provider/DocumentsContract;->deleteDocument(Landroid/content/ContentResolver;Landroid/net/Uri;)Z

    .line 10
    .line 11
    .line 12
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    return v0

    .line 14
    :catch_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public OooOO0O()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/oOOO0oO;->OooO0o(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public OooOOO()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOO0()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/oOOO0oO;->OooO0oo(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public OooOOOO()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/oOOO0oO;->OooO(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public OooOOo()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/oOOO0oO;->OooOO0O(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public OooOOo0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/oOOO0oO;->OooOO0(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public OooOOoo()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/oOOO0oO;->OooOO0o(Landroid/content/Context;Landroid/net/Uri;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public OooOo0()[Lcom/ninja/engine/oOOO0oO0;
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 8
    .line 9
    invoke-static {v0}, Landroid/provider/DocumentsContract;->getDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-static {v0, v2}, Landroid/provider/DocumentsContract;->buildChildDocumentsUriUsingTree(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    const/4 v7, 0x0

    .line 23
    const/4 v8, 0x0

    .line 24
    :try_start_0
    const-string v3, "document_id"

    .line 25
    .line 26
    filled-new-array {v3}, [Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    :goto_0
    invoke-interface {v8}, Landroid/database/Cursor;->moveToNext()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    invoke-interface {v8, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget-object v2, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 48
    .line 49
    invoke-static {v2, v1}, Landroid/provider/DocumentsContract;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    goto :goto_5

    .line 59
    :catch_0
    move-exception v1

    .line 60
    goto :goto_2

    .line 61
    :cond_0
    :goto_1
    invoke-static {v8}, Lcom/ninja/engine/GB;->OooOo0o(Ljava/lang/AutoCloseable;)V

    .line 62
    .line 63
    .line 64
    goto :goto_3

    .line 65
    :goto_2
    :try_start_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v3, "Failed query: "

    .line 71
    .line 72
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :goto_3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    new-array v1, v1, [Landroid/net/Uri;

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, [Landroid/net/Uri;

    .line 90
    .line 91
    array-length v1, v0

    .line 92
    new-array v1, v1, [Lcom/ninja/engine/oOOO0oO0;

    .line 93
    .line 94
    :goto_4
    array-length v2, v0

    .line 95
    if-ge v7, v2, :cond_1

    .line 96
    .line 97
    new-instance v2, Lcom/ninja/engine/GB;

    .line 98
    .line 99
    iget-object v3, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 100
    .line 101
    aget-object v4, v0, v7

    .line 102
    .line 103
    invoke-direct {v2, p0, v3, v4}, Lcom/ninja/engine/GB;-><init>(Lcom/ninja/engine/oOOO0oO0;Landroid/content/Context;Landroid/net/Uri;)V

    .line 104
    .line 105
    .line 106
    aput-object v2, v1, v7

    .line 107
    .line 108
    add-int/lit8 v7, v7, 0x1

    .line 109
    .line 110
    goto :goto_4

    .line 111
    :cond_1
    return-object v1

    .line 112
    :goto_5
    invoke-static {v8}, Lcom/ninja/engine/GB;->OooOo0o(Ljava/lang/AutoCloseable;)V

    .line 113
    .line 114
    .line 115
    throw v0
.end method

.method public OooOo00()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/oOOO0oO;->OooOOO0(Landroid/content/Context;Landroid/net/Uri;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public OooOo0O(Ljava/lang/String;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/GB;->OooO0OO:Landroid/content/Context;

    .line 3
    .line 4
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    iget-object v2, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;

    .line 9
    .line 10
    invoke-static {v1, v2, p1}, Landroid/provider/DocumentsContract;->renameDocument(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iput-object p1, p0, Lcom/ninja/engine/GB;->OooO0Oo:Landroid/net/Uri;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    return p1

    .line 20
    :catch_0
    :cond_0
    return v0
.end method
