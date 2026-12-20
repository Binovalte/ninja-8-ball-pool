.class public Lcom/ninja/engine/nz;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO0oOo0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/nz$OooO00o;,
        Lcom/ninja/engine/nz$OooO0O0;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oO0oOo0<",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOo0O:Ljava/lang/String; = "MediaStoreThumbFetcher"


# instance fields
.field public final OooOOoo:Landroid/net/Uri;

.field public OooOo0:Ljava/io/InputStream;

.field public final OooOo00:Lcom/ninja/engine/rz;


# direct methods
.method public constructor <init>(Landroid/net/Uri;Lcom/ninja/engine/rz;)V
    .locals 0
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/nz;->OooOOoo:Landroid/net/Uri;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/nz;->OooOo00:Lcom/ninja/engine/rz;

    .line 7
    .line 8
    return-void
.end method

.method public static OooO0OO(Landroid/content/Context;Landroid/net/Uri;Lcom/ninja/engine/pz;)Lcom/ninja/engine/nz;
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/bumptech/glide/OooO00o;->OooO0o0(Landroid/content/Context;)Lcom/bumptech/glide/OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/bumptech/glide/OooO00o;->OooO0oO()Lcom/ninja/engine/o00oooOO;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/ninja/engine/rz;

    .line 10
    .line 11
    invoke-static {p0}, Lcom/bumptech/glide/OooO00o;->OooO0o0(Landroid/content/Context;)Lcom/bumptech/glide/OooO00o;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Lcom/bumptech/glide/OooO00o;->OooOOO()Lcom/ninja/engine/ul;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Lcom/ninja/engine/ul;->OooO0oO()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-direct {v1, v2, p2, v0, p0}, Lcom/ninja/engine/rz;-><init>(Ljava/util/List;Lcom/ninja/engine/pz;Lcom/ninja/engine/o00oooOO;Landroid/content/ContentResolver;)V

    .line 28
    .line 29
    .line 30
    new-instance p0, Lcom/ninja/engine/nz;

    .line 31
    .line 32
    invoke-direct {p0, p1, v1}, Lcom/ninja/engine/nz;-><init>(Landroid/net/Uri;Lcom/ninja/engine/rz;)V

    .line 33
    .line 34
    .line 35
    return-object p0
.end method

.method public static OooO0o0(Landroid/content/Context;Landroid/net/Uri;)Lcom/ninja/engine/nz;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/nz$OooO00o;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lcom/ninja/engine/nz$OooO00o;-><init>(Landroid/content/ContentResolver;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p0, p1, v0}, Lcom/ninja/engine/nz;->OooO0OO(Landroid/content/Context;Landroid/net/Uri;Lcom/ninja/engine/pz;)Lcom/ninja/engine/nz;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static OooO0oO(Landroid/content/Context;Landroid/net/Uri;)Lcom/ninja/engine/nz;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/nz$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lcom/ninja/engine/nz$OooO0O0;-><init>(Landroid/content/ContentResolver;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p0, p1, v0}, Lcom/ninja/engine/nz;->OooO0OO(Landroid/content/Context;Landroid/net/Uri;Lcom/ninja/engine/pz;)Lcom/ninja/engine/nz;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method


# virtual methods
.method public OooO00o()Ljava/lang/Class;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/io/InputStream;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nz;->OooOo0:Ljava/io/InputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    :catch_0
    :cond_0
    return-void
.end method

.method public OooO0Oo()Lcom/ninja/engine/oO0oOo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oOo;->OooOOoo:Lcom/ninja/engine/oO0oOo;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o(Lcom/ninja/engine/Gh;Lcom/ninja/engine/oO0oOo0$OooO00o;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/Gh;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0oOo0$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Gh;",
            "Lcom/ninja/engine/oO0oOo0$OooO00o<",
            "-",
            "Ljava/io/InputStream;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/nz;->OooO0oo()Ljava/io/InputStream;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/ninja/engine/nz;->OooOo0:Ljava/io/InputStream;

    .line 6
    .line 7
    invoke-interface {p2, p1}, Lcom/ninja/engine/oO0oOo0$OooO00o;->OooO0o0(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catch_0
    move-exception p1

    .line 12
    const-string v0, "MediaStoreThumbFetcher"

    .line 13
    .line 14
    const/4 v1, 0x3

    .line 15
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 16
    .line 17
    .line 18
    invoke-interface {p2, p1}, Lcom/ninja/engine/oO0oOo0$OooO00o;->OooO0OO(Ljava/lang/Exception;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method public final OooO0oo()Ljava/io/InputStream;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nz;->OooOo00:Lcom/ninja/engine/rz;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/nz;->OooOOoo:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/ninja/engine/rz;->OooO0Oo(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, -0x1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v2, p0, Lcom/ninja/engine/nz;->OooOo00:Lcom/ninja/engine/rz;

    .line 13
    .line 14
    iget-object v3, p0, Lcom/ninja/engine/nz;->OooOOoo:Landroid/net/Uri;

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Lcom/ninja/engine/rz;->OooO00o(Landroid/net/Uri;)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v2, -0x1

    .line 22
    :goto_0
    if-eq v2, v1, :cond_1

    .line 23
    .line 24
    new-instance v1, Lcom/ninja/engine/oOoOOoOO;

    .line 25
    .line 26
    invoke-direct {v1, v0, v2}, Lcom/ninja/engine/oOoOOoOO;-><init>(Ljava/io/InputStream;I)V

    .line 27
    .line 28
    .line 29
    move-object v0, v1

    .line 30
    :cond_1
    return-object v0
.end method

.method public cancel()V
    .locals 0

    .line 1
    return-void
.end method
