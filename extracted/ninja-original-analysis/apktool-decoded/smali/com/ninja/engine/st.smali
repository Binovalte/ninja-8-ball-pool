.class public Lcom/ninja/engine/st;
.super Lcom/ninja/engine/oOOO0oO0;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x13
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
    iput-object p2, p0, Lcom/ninja/engine/st;->OooO0OO:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/ninja/engine/st;->OooO0Oo:Landroid/net/Uri;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/st;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/st;->OooO0Oo:Landroid/net/Uri;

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
    iget-object v0, p0, Lcom/ninja/engine/st;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/st;->OooO0Oo:Landroid/net/Uri;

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
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public OooO0Oo(Ljava/lang/String;Ljava/lang/String;)Lcom/ninja/engine/oOOO0oO0;
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public OooO0o()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/st;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/st;->OooO0Oo:Landroid/net/Uri;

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
    iget-object v0, p0, Lcom/ninja/engine/st;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/st;->OooO0Oo:Landroid/net/Uri;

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
    iget-object v0, p0, Lcom/ninja/engine/st;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/st;->OooO0Oo:Landroid/net/Uri;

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
    iget-object v0, p0, Lcom/ninja/engine/st;->OooO0Oo:Landroid/net/Uri;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOO0()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/st;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/st;->OooO0Oo:Landroid/net/Uri;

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
    iget-object v0, p0, Lcom/ninja/engine/st;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/st;->OooO0Oo:Landroid/net/Uri;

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
    iget-object v0, p0, Lcom/ninja/engine/st;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/st;->OooO0Oo:Landroid/net/Uri;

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
    iget-object v0, p0, Lcom/ninja/engine/st;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/st;->OooO0Oo:Landroid/net/Uri;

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
    iget-object v0, p0, Lcom/ninja/engine/st;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/st;->OooO0Oo:Landroid/net/Uri;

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

.method public OooOo00()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/st;->OooO0OO:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/st;->OooO0Oo:Landroid/net/Uri;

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
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method
