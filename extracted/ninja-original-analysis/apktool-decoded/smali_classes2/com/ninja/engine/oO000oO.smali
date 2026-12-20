.class public final Lcom/ninja/engine/oO000oO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO0OoO;
.implements Ljava/io/Serializable;


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nCoroutineContextImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineContextImpl.kt\nkotlin/coroutines/CombinedContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"
    }
.end annotation

.annotation build Lcom/ninja/engine/qt;
    version = "1.3"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oO000oO$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCoroutineContextImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineContextImpl.kt\nkotlin/coroutines/CombinedContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oO0OoO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooOo00:Lcom/ninja/engine/oO0OoO$OooO0O0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO$OooO0O0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0OoO$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "left"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "element"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/ninja/engine/oO000oO;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/ninja/engine/oO000oO;->OooOo00:Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 17
    .line 18
    return-void
.end method

.method private final OooO()Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oO000oO;->OooO0oo()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-array v1, v0, [Lcom/ninja/engine/oO0OoO;

    .line 6
    .line 7
    new-instance v2, Lcom/ninja/engine/gl$OooO0o;

    .line 8
    .line 9
    invoke-direct {v2}, Lcom/ninja/engine/gl$OooO0o;-><init>()V

    .line 10
    .line 11
    .line 12
    sget-object v3, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 13
    .line 14
    new-instance v4, Lcom/ninja/engine/oO000oO$OooO0OO;

    .line 15
    .line 16
    invoke-direct {v4, v1, v2}, Lcom/ninja/engine/oO000oO$OooO0OO;-><init>([Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/gl$OooO0o;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v3, v4}, Lcom/ninja/engine/oO000oO;->OooOO0o(Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    iget v2, v2, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    .line 23
    .line 24
    if-ne v2, v0, :cond_0

    .line 25
    .line 26
    new-instance v0, Lcom/ninja/engine/oO000oO$OooO00o;

    .line 27
    .line 28
    invoke-direct {v0, v1}, Lcom/ninja/engine/oO000oO$OooO00o;-><init>([Lcom/ninja/engine/oO0OoO;)V

    .line 29
    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    const-string v1, "Check failed."

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw v0
.end method

.method private final OooO0oo()I
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    move-object v1, p0

    .line 3
    :goto_0
    iget-object v1, v1, Lcom/ninja/engine/oO000oO;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 4
    .line 5
    instance-of v2, v1, Lcom/ninja/engine/oO000oO;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    check-cast v1, Lcom/ninja/engine/oO000oO;

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_1
    if-nez v1, :cond_1

    .line 14
    .line 15
    return v0

    .line 16
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 17
    .line 18
    goto :goto_0
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO;
    .locals 2
    .param p1    # Lcom/ninja/engine/oO0OoO$OooO0OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO$OooO0OO<",
            "*>;)",
            "Lcom/ninja/engine/oO0OoO;"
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
    iget-object v0, p0, Lcom/ninja/engine/oO000oO;->OooOo00:Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/ninja/engine/oO0OoO$OooO0O0;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/ninja/engine/oO000oO;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oO000oO;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Lcom/ninja/engine/oO0OoO;->OooO00o(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object v0, p0, Lcom/ninja/engine/oO000oO;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 24
    .line 25
    if-ne p1, v0, :cond_1

    .line 26
    .line 27
    move-object p1, p0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    sget-object v0, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    .line 30
    .line 31
    if-ne p1, v0, :cond_2

    .line 32
    .line 33
    iget-object p1, p0, Lcom/ninja/engine/oO000oO;->OooOo00:Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    new-instance v0, Lcom/ninja/engine/oO000oO;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/ninja/engine/oO000oO;->OooOo00:Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 39
    .line 40
    invoke-direct {v0, p1, v1}, Lcom/ninja/engine/oO000oO;-><init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO$OooO0O0;)V

    .line 41
    .line 42
    .line 43
    move-object p1, v0

    .line 44
    :goto_0
    return-object p1
.end method

.method public OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;
    .locals 2
    .param p1    # Lcom/ninja/engine/oO0OoO$OooO0OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lcom/ninja/engine/oO0OoO$OooO0O0;",
            ">(",
            "Lcom/ninja/engine/oO0OoO$OooO0OO<",
            "TE;>;)TE;"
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
    move-object v0, p0

    .line 7
    :goto_0
    iget-object v1, v0, Lcom/ninja/engine/oO000oO;->OooOo00:Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 8
    .line 9
    invoke-interface {v1, p1}, Lcom/ninja/engine/oO0OoO$OooO0O0;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    return-object v1

    .line 16
    :cond_0
    iget-object v0, v0, Lcom/ninja/engine/oO000oO;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 17
    .line 18
    instance-of v1, v0, Lcom/ninja/engine/oO000oO;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    check-cast v0, Lcom/ninja/engine/oO000oO;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-interface {v0, p1}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public final OooO0o(Lcom/ninja/engine/oO0OoO$OooO0O0;)Z
    .locals 1

    .line 1
    invoke-interface {p1}, Lcom/ninja/engine/oO0OoO$OooO0O0;->getKey()Lcom/ninja/engine/oO0OoO$OooO0OO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oO000oO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0, p1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final OooO0oO(Lcom/ninja/engine/oO000oO;)Z
    .locals 1

    .line 1
    :goto_0
    iget-object v0, p1, Lcom/ninja/engine/oO000oO;->OooOo00:Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oO000oO;->OooO0o(Lcom/ninja/engine/oO0OoO$OooO0O0;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    iget-object p1, p1, Lcom/ninja/engine/oO000oO;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 12
    .line 13
    instance-of v0, p1, Lcom/ninja/engine/oO000oO;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    check-cast p1, Lcom/ninja/engine/oO000oO;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const-string v0, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element"

    .line 21
    .line 22
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    check-cast p1, Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO000oO;->OooO0o(Lcom/ninja/engine/oO0OoO$OooO0O0;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    return p1
.end method

.method public OooOO0o(Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)Ljava/lang/Object;
    .locals 1
    .param p2    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TR;-",
            "Lcom/ninja/engine/oO0OoO$OooO0O0;",
            "+TR;>;)TR;"
        }
    .end annotation

    .line 1
    const-string v0, "operation"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oO000oO;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/oO0OoO;->OooOO0o(Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Lcom/ninja/engine/oO000oO;->OooOo00:Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 13
    .line 14
    invoke-interface {p2, p1, v0}, Lcom/ninja/engine/oo0OO0oo;->Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public OoooOO0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/oO0OoO$OooO00o;->OooO00o(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    if-eq p0, p1, :cond_1

    .line 2
    .line 3
    instance-of v0, p1, Lcom/ninja/engine/oO000oO;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Lcom/ninja/engine/oO000oO;

    .line 8
    .line 9
    invoke-direct {p1}, Lcom/ninja/engine/oO000oO;->OooO0oo()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-direct {p0}, Lcom/ninja/engine/oO000oO;->OooO0oo()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1, p0}, Lcom/ninja/engine/oO000oO;->OooO0oO(Lcom/ninja/engine/oO000oO;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 29
    :goto_1
    return p1
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO000oO;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/oO000oO;->OooOo00:Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/2addr v0, v1

    .line 14
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x5b

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, ""

    .line 12
    .line 13
    sget-object v2, Lcom/ninja/engine/oO000oO$OooO0O0;->OooOo00:Lcom/ninja/engine/oO000oO$OooO0O0;

    .line 14
    .line 15
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/oO000oO;->OooOO0o(Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const/16 v1, 0x5d

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method
