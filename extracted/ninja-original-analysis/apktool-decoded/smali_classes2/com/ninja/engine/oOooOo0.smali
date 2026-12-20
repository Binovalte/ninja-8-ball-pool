.class public Lcom/ninja/engine/oOooOo0;
.super Lcom/ninja/engine/oOooOOo;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oOooOOo;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final Oooo0O0(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;)Lcom/ninja/engine/oOooOO00;
    .locals 1
    .param p0    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oOooOOO0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "direction"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/oOooOO00;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/oOooOO00;-><init>(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static synthetic Oooo0OO(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;ILjava/lang/Object;)Lcom/ninja/engine/oOooOO00;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/oOooOOO0;->OooOOoo:Lcom/ninja/engine/oOooOOO0;

    .line 6
    .line 7
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/oOooOo0;->Oooo0O0(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;)Lcom/ninja/engine/oOooOO00;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final Oooo0o(Ljava/io/File;)Lcom/ninja/engine/oOooOO00;
    .locals 1
    .param p0    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/oOooOOO0;->OooOOoo:Lcom/ninja/engine/oOooOOO0;

    .line 7
    .line 8
    invoke-static {p0, v0}, Lcom/ninja/engine/oOooOo0;->Oooo0O0(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;)Lcom/ninja/engine/oOooOO00;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static final Oooo0o0(Ljava/io/File;)Lcom/ninja/engine/oOooOO00;
    .locals 1
    .param p0    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/oOooOOO0;->OooOo00:Lcom/ninja/engine/oOooOOO0;

    .line 7
    .line 8
    invoke-static {p0, v0}, Lcom/ninja/engine/oOooOo0;->Oooo0O0(Ljava/io/File;Lcom/ninja/engine/oOooOOO0;)Lcom/ninja/engine/oOooOO00;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
