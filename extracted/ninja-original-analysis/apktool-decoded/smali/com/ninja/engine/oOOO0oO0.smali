.class public abstract Lcom/ninja/engine/oOOO0oO0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO0O0:Ljava/lang/String; = "DocumentFile"


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oOOO0oO0;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOO0oO0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oOOO0oO0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oOOO0oO0;->OooO00o:Lcom/ninja/engine/oOOO0oO0;

    .line 5
    .line 6
    return-void
.end method

.method public static OooO(Landroid/content/Context;Landroid/net/Uri;)Lcom/ninja/engine/oOOO0oO0;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/st;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, p0, p1}, Lcom/ninja/engine/st;-><init>(Lcom/ninja/engine/oOOO0oO0;Landroid/content/Context;Landroid/net/Uri;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public static OooO0oo(Ljava/io/File;)Lcom/ninja/engine/oOOO0oO0;
    .locals 2
    .param p0    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Fk;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, p0}, Lcom/ninja/engine/Fk;-><init>(Lcom/ninja/engine/oOOO0oO0;Ljava/io/File;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public static OooOO0(Landroid/content/Context;Landroid/net/Uri;)Lcom/ninja/engine/oOOO0oO0;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/GB;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/provider/DocumentsContract;->getTreeDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {p1, v1}, Landroid/provider/DocumentsContract;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1, p0, p1}, Lcom/ninja/engine/GB;-><init>(Lcom/ninja/engine/oOOO0oO0;Landroid/content/Context;Landroid/net/Uri;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public static OooOOOo(Landroid/content/Context;Landroid/net/Uri;)Z
    .locals 0
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-static {p0, p1}, Landroid/provider/DocumentsContract;->isDocumentUri(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public abstract OooO00o()Z
.end method

.method public abstract OooO0O0()Z
.end method

.method public abstract OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oOOO0oO0;
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end method

.method public abstract OooO0Oo(Ljava/lang/String;Ljava/lang/String;)Lcom/ninja/engine/oOOO0oO0;
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end method

.method public abstract OooO0o()Z
.end method

.method public abstract OooO0o0()Z
.end method

.method public OooO0oO(Ljava/lang/String;)Lcom/ninja/engine/oOOO0oO0;
    .locals 5
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOOO0oO0;->OooOo0()[Lcom/ninja/engine/oOOO0oO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    invoke-virtual {v3}, Lcom/ninja/engine/oOOO0oO0;->OooOO0O()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    return-object v3

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p1, 0x0

    .line 26
    return-object p1
.end method

.method public abstract OooOO0O()Ljava/lang/String;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end method

.method public OooOO0o()Lcom/ninja/engine/oOOO0oO0;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOO0oO0;->OooO00o:Lcom/ninja/engine/oOOO0oO0;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract OooOOO()Landroid/net/Uri;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end method

.method public abstract OooOOO0()Ljava/lang/String;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end method

.method public abstract OooOOOO()Z
.end method

.method public abstract OooOOo()Z
.end method

.method public abstract OooOOo0()Z
.end method

.method public abstract OooOOoo()J
.end method

.method public abstract OooOo0()[Lcom/ninja/engine/oOOO0oO0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end method

.method public abstract OooOo00()J
.end method

.method public abstract OooOo0O(Ljava/lang/String;)Z
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
.end method
