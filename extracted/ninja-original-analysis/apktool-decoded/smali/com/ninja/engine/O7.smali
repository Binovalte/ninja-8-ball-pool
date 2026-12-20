.class public final Lcom/ninja/engine/O7;
.super Lcom/ninja/engine/oO0o0o0;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 1
    invoke-direct {p0, v0, v1, v0}, Lcom/ninja/engine/O7;-><init>(Lcom/ninja/engine/oO0o0o0;ILcom/ninja/engine/oOO000oo;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oO0o0o0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0o0o0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 2
    const-string v0, "initialExtras"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/ninja/engine/oO0o0o0;-><init>()V

    invoke-virtual {p0}, Lcom/ninja/engine/oO0o0o0;->OooO0O0()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p1}, Lcom/ninja/engine/oO0o0o0;->OooO0O0()Ljava/util/Map;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/oO0o0o0;ILcom/ninja/engine/oOO000oo;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 3
    sget-object p1, Lcom/ninja/engine/oO0o0o0$OooO00o;->OooO0O0:Lcom/ninja/engine/oO0o0o0$OooO00o;

    :cond_0
    invoke-direct {p0, p1}, Lcom/ninja/engine/O7;-><init>(Lcom/ninja/engine/oO0o0o0;)V

    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oO0o0o0$OooO0O0;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0o0o0$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oO0o0o0$OooO0O0<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/oO0o0o0;->OooO0O0()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final OooO0OO(Lcom/ninja/engine/oO0o0o0$OooO0O0;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0o0o0$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oO0o0o0$OooO0O0<",
            "TT;>;TT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/oO0o0o0;->OooO0O0()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method
