.class public Lcom/ninja/engine/hq;
.super Lcom/ninja/engine/gq;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/gq;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final OooO(Lcom/ninja/engine/bq;)Lcom/ninja/engine/bq;
    .locals 1
    .param p0    # Lcom/ninja/engine/bq;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/bq<",
            "+",
            "Lcom/ninja/engine/bq<",
            "+TT;>;>;)",
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/hq$OooO0Oo;->OooOo00:Lcom/ninja/engine/hq$OooO0Oo;

    .line 7
    .line 8
    invoke-static {p0, v0}, Lcom/ninja/engine/hq;->OooOO0(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/bq;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static final OooO0Oo(Lcom/ninja/engine/oo0OO00o;)Lcom/ninja/engine/bq;
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo0OO00o<",
            "+",
            "Ljava/util/Iterator<",
            "+TT;>;>;)",
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "iterator"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/hq$OooO00o;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/ninja/engine/hq$OooO00o;-><init>(Lcom/ninja/engine/oo0OO00o;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static OooO0o(Lcom/ninja/engine/bq;)Lcom/ninja/engine/bq;
    .locals 1
    .param p0    # Lcom/ninja/engine/bq;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/bq<",
            "+TT;>;)",
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lcom/ninja/engine/oO00oO0;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance v0, Lcom/ninja/engine/oO00oO0;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/ninja/engine/oO00oO0;-><init>(Lcom/ninja/engine/bq;)V

    .line 14
    .line 15
    .line 16
    move-object p0, v0

    .line 17
    :goto_0
    return-object p0
.end method

.method public static OooO0o0(Ljava/util/Iterator;)Lcom/ninja/engine/bq;
    .locals 1
    .param p0    # Ljava/util/Iterator;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Iterator<",
            "+TT;>;)",
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/hq$OooO0O0;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/ninja/engine/hq$OooO0O0;-><init>(Ljava/util/Iterator;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lcom/ninja/engine/eq;->OooO0o(Lcom/ninja/engine/bq;)Lcom/ninja/engine/bq;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static OooO0oO()Lcom/ninja/engine/bq;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oOOooo;->OooO00o:Lcom/ninja/engine/oOOooo;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final OooO0oo(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/bq;
    .locals 2
    .param p0    # Lcom/ninja/engine/bq;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "C:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/bq<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Ljava/lang/Integer;",
            "-TT;+TC;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TC;+",
            "Ljava/util/Iterator<",
            "+TR;>;>;)",
            "Lcom/ninja/engine/bq<",
            "TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "transform"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "iterator"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lcom/ninja/engine/hq$OooO0OO;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-direct {v0, p0, p1, p2, v1}, Lcom/ninja/engine/hq$OooO0OO;-><init>(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oOo00OOO;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, Lcom/ninja/engine/eq;->OooO0O0(Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/bq;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static final OooOO0(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/bq;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/bq<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;+",
            "Ljava/util/Iterator<",
            "+TR;>;>;)",
            "Lcom/ninja/engine/bq<",
            "TR;>;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/LA;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/ninja/engine/LA;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/LA;->OooO0o0(Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/bq;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance v0, Lcom/ninja/engine/oOoooO0o;

    .line 13
    .line 14
    sget-object v1, Lcom/ninja/engine/hq$OooO0o;->OooOo00:Lcom/ninja/engine/hq$OooO0o;

    .line 15
    .line 16
    invoke-direct {v0, p0, v1, p1}, Lcom/ninja/engine/oOoooO0o;-><init>(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public static final OooOO0O(Lcom/ninja/engine/bq;)Lcom/ninja/engine/bq;
    .locals 1
    .param p0    # Lcom/ninja/engine/bq;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "flattenSequenceOfIterable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/bq<",
            "+",
            "Ljava/lang/Iterable<",
            "+TT;>;>;)",
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/hq$OooO0o0;->OooOo00:Lcom/ninja/engine/hq$OooO0o0;

    .line 7
    .line 8
    invoke-static {p0, v0}, Lcom/ninja/engine/hq;->OooOO0(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/bq;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static final OooOO0o(Lcom/ninja/engine/oo0OO00o;)Lcom/ninja/engine/bq;
    .locals 2
    .param p0    # Lcom/ninja/engine/oo0OO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo0OO00o<",
            "+TT;>;)",
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "nextFunction"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/oo0OoOoO;

    .line 7
    .line 8
    new-instance v1, Lcom/ninja/engine/hq$OooO0oO;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lcom/ninja/engine/hq$OooO0oO;-><init>(Lcom/ninja/engine/oo0OO00o;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/oo0OoOoO;-><init>(Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oo0OO00;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lcom/ninja/engine/eq;->OooO0o(Lcom/ninja/engine/bq;)Lcom/ninja/engine/bq;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static OooOOO(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/bq;
    .locals 2
    .param p0    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/G;
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;+TT;>;)",
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "nextFunction"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    sget-object p0, Lcom/ninja/engine/oOOooo;->OooO00o:Lcom/ninja/engine/oOOooo;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance v0, Lcom/ninja/engine/oo0OoOoO;

    .line 12
    .line 13
    new-instance v1, Lcom/ninja/engine/hq$OooO0oo;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/ninja/engine/hq$OooO0oo;-><init>(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/oo0OoOoO;-><init>(Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oo0OO00;)V

    .line 19
    .line 20
    .line 21
    move-object p0, v0

    .line 22
    :goto_0
    return-object p0
.end method

.method public static OooOOO0(Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/bq;
    .locals 1
    .param p0    # Lcom/ninja/engine/oo0OO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo0OO00o<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;+TT;>;)",
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "seedFunction"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "nextFunction"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/oo0OoOoO;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/oo0OoOoO;-><init>(Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oo0OO00;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static final OooOOOO(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO00o;)Lcom/ninja/engine/bq;
    .locals 2
    .param p0    # Lcom/ninja/engine/bq;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/bq<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO00o<",
            "+",
            "Lcom/ninja/engine/bq<",
            "+TT;>;>;)",
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "defaultValue"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/hq$OooO;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, p0, p1, v1}, Lcom/ninja/engine/hq$OooO;-><init>(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oOo00OOO;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Lcom/ninja/engine/eq;->OooO0O0(Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/bq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static final OooOOOo(Lcom/ninja/engine/bq;)Lcom/ninja/engine/bq;
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/bq<",
            "+TT;>;)",
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/ninja/engine/eq;->OooO0oO()Lcom/ninja/engine/bq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :cond_0
    return-object p0
.end method

.method public static final OooOOo(Lcom/ninja/engine/bq;)Lcom/ninja/engine/bq;
    .locals 1
    .param p0    # Lcom/ninja/engine/bq;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/bq<",
            "+TT;>;)",
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/vk;->OooOOoo:Lcom/ninja/engine/vk$OooO00o;

    .line 7
    .line 8
    invoke-static {p0, v0}, Lcom/ninja/engine/hq;->OooOOoo(Lcom/ninja/engine/bq;Lcom/ninja/engine/vk;)Lcom/ninja/engine/bq;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static varargs OooOOo0([Ljava/lang/Object;)Lcom/ninja/engine/bq;
    .locals 1
    .param p0    # [Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;)",
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "elements"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    array-length v0, p0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/ninja/engine/eq;->OooO0oO()Lcom/ninja/engine/bq;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {p0}, Lcom/ninja/engine/o0OoOoOo;->o00oo0o0([Ljava/lang/Object;)Lcom/ninja/engine/bq;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :goto_0
    return-object p0
.end method

.method public static final OooOOoo(Lcom/ninja/engine/bq;Lcom/ninja/engine/vk;)Lcom/ninja/engine/bq;
    .locals 2
    .param p0    # Lcom/ninja/engine/bq;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/vk;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/bq<",
            "+TT;>;",
            "Lcom/ninja/engine/vk;",
            ")",
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "random"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/hq$OooOO0;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, p0, p1, v1}, Lcom/ninja/engine/hq$OooOO0;-><init>(Lcom/ninja/engine/bq;Lcom/ninja/engine/vk;Lcom/ninja/engine/oOo00OOO;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Lcom/ninja/engine/eq;->OooO0O0(Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/bq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static final OooOo00(Lcom/ninja/engine/bq;)Lcom/ninja/engine/kd;
    .locals 4
    .param p0    # Lcom/ninja/engine/bq;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/bq<",
            "+",
            "Lcom/ninja/engine/kd<",
            "+TT;+TR;>;>;)",
            "Lcom/ninja/engine/kd<",
            "Ljava/util/List<",
            "TT;>;",
            "Ljava/util/List<",
            "TR;>;>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0}, Lcom/ninja/engine/bq;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/ninja/engine/kd;

    .line 31
    .line 32
    invoke-virtual {v2}, Lcom/ninja/engine/kd;->OooO0o0()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/ninja/engine/kd;->OooO0o()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-static {v0, v1}, Lcom/ninja/engine/MB;->OooO00o(Ljava/lang/Object;Ljava/lang/Object;)Lcom/ninja/engine/kd;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0
.end method
