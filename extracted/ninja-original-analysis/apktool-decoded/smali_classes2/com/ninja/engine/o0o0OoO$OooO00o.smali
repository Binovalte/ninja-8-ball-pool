.class public final Lcom/ninja/engine/o0o0OoO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0o0OoO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# direct methods
.method public static synthetic OooO00o(Lcom/ninja/engine/o0o0OoO;)V
    .locals 0
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Since 1.2.0, binary compatibility with versions <= 1.1.x"
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/Vk$OooO00o;->OooO00o(Lcom/ninja/engine/Vk;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO0O0(Lcom/ninja/engine/o0o0OoO;)Lcom/ninja/engine/Kp;
    .locals 0
    .param p0    # Lcom/ninja/engine/o0o0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/o0o0OoO<",
            "TE;>;)",
            "Lcom/ninja/engine/Kp<",
            "TE;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/Vk$OooO00o;->OooO0Oo(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/Kp;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static OooO0OO(Lcom/ninja/engine/o0o0OoO;Ljava/lang/Object;)Z
    .locals 0
    .param p0    # Lcom/ninja/engine/o0o0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Deprecated in the favour of \'trySend\' method"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "trySend(element).isSuccess"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/o0o0OoO<",
            "TE;>;TE;)Z"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/Wp$OooO00o;->OooO0OO(Lcom/ninja/engine/Wp;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static OooO0Oo(Lcom/ninja/engine/o0o0OoO;)Ljava/lang/Object;
    .locals 0
    .param p0    # Lcom/ninja/engine/o0o0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Deprecated in the favour of \'tryReceive\'. Please note that the provided replacement does not rethrow channel\'s close cause as \'poll\' did, for the precise replacement please refer to the \'poll\' documentation"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "tryReceive().getOrNull()"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/o0o0OoO<",
            "TE;>;)TE;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/Vk$OooO00o;->OooO0oo(Lcom/ninja/engine/Vk;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static OooO0o0(Lcom/ninja/engine/o0o0OoO;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p0    # Lcom/ninja/engine/o0o0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/G;
    .end annotation

    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Deprecated in favor of \'receiveCatching\'. Please note that the provided replacement does not rethrow channel\'s close cause as \'receiveOrNull\' did, for the detailed replacement please refer to the \'receiveOrNull\' documentation"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "receiveCatching().getOrNull()"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/o0o0OoO<",
            "TE;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TE;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/Vk$OooO00o;->OooO(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
