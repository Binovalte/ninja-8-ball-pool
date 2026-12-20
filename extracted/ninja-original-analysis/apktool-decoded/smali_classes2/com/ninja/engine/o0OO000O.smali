.class public Lcom/ninja/engine/o0OO000O;
.super Lcom/ninja/engine/OooOo00;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/OooOo00<",
        "TE;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLinkedListChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkedListChannel.kt\nkotlinx/coroutines/channels/LinkedListChannel\n+ 2 InlineList.kt\nkotlinx/coroutines/internal/InlineList\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n37#2,11:78\n1#3:89\n*S KotlinDebug\n*F\n+ 1 LinkedListChannel.kt\nkotlinx/coroutines/channels/LinkedListChannel\n*L\n64#1:78,11\n*E\n"
.end annotation


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0OO00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-TE;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/OooOo00;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final OooOooo()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final Oooo000()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public Oooo0O0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/Oooo0oO;->Oooo0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/ninja/engine/OooOo0;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 6
    .line 7
    if-ne v0, v1, :cond_1

    .line 8
    .line 9
    return-object v1

    .line 10
    :cond_1
    sget-object v2, Lcom/ninja/engine/OooOo0;->OooO0o0:Lcom/ninja/engine/dx;

    .line 11
    .line 12
    if-ne v0, v2, :cond_3

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Oooo0oO;->OoooO0O(Ljava/lang/Object;)Lcom/ninja/engine/Wk;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    return-object v1

    .line 21
    :cond_2
    instance-of v1, v0, Lcom/ninja/engine/o0ooOO0O;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_3
    instance-of p1, v0, Lcom/ninja/engine/o0ooOO0O;

    .line 27
    .line 28
    if-eqz p1, :cond_4

    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 32
    .line 33
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v2, "Invalid offerInternal result "

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p1
.end method

.method public Oooo0OO(Ljava/lang/Object;Lcom/ninja/engine/Mp;)Ljava/lang/Object;
    .locals 2
    .param p2    # Lcom/ninja/engine/Mp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Lcom/ninja/engine/Mp<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/OooOo00;->Oooooo0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/Oooo0oO;->Oooo0OO(Ljava/lang/Object;Lcom/ninja/engine/Mp;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Oooo0oO;->OooOO0O(Ljava/lang/Object;)Lcom/ninja/engine/OoO00$OooO0O0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {p2, v0}, Lcom/ninja/engine/Mp;->OooOO0o(Lcom/ninja/engine/o0O00OO;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    sget-object v0, Lcom/ninja/engine/OooOo0;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 23
    .line 24
    :cond_2
    :goto_0
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0Oo()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-ne v0, v1, :cond_3

    .line 29
    .line 30
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0Oo()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :cond_3
    sget-object v1, Lcom/ninja/engine/OooOo0;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 36
    .line 37
    if-ne v0, v1, :cond_4

    .line 38
    .line 39
    return-object v1

    .line 40
    :cond_4
    sget-object v1, Lcom/ninja/engine/OooOo0;->OooO0o0:Lcom/ninja/engine/dx;

    .line 41
    .line 42
    if-eq v0, v1, :cond_0

    .line 43
    .line 44
    sget-object v1, Lcom/ninja/engine/o0oO0Ooo;->OooO0O0:Ljava/lang/Object;

    .line 45
    .line 46
    if-eq v0, v1, :cond_0

    .line 47
    .line 48
    instance-of p1, v0, Lcom/ninja/engine/o0ooOO0O;

    .line 49
    .line 50
    if-eqz p1, :cond_5

    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    new-instance p2, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v1, "Invalid result "

    .line 61
    .line 62
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p1
.end method

.method public final Oooooo()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final OoooooO()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public ooOO(Ljava/lang/Object;Lcom/ninja/engine/o0ooOO0O;)V
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0ooOO0O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/o0ooOO0O<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_5

    .line 3
    .line 4
    instance-of v1, p1, Ljava/util/ArrayList;

    .line 5
    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    check-cast p1, Lcom/ninja/engine/Vp;

    .line 9
    .line 10
    instance-of v1, p1, Lcom/ninja/engine/Oooo0oO$OooO00o;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object p2, p0, Lcom/ninja/engine/Oooo0oO;->OooOOoo:Lcom/ninja/engine/oo0OO00;

    .line 15
    .line 16
    if-eqz p2, :cond_5

    .line 17
    .line 18
    check-cast p1, Lcom/ninja/engine/Oooo0oO$OooO00o;

    .line 19
    .line 20
    iget-object p1, p1, Lcom/ninja/engine/Oooo0oO$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 21
    .line 22
    invoke-static {p2, p1, v0}, Lcom/ninja/engine/ec;->OooO0OO(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/aE;)Lcom/ninja/engine/aE;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_2

    .line 27
    :cond_0
    invoke-virtual {p1, p2}, Lcom/ninja/engine/Vp;->o0000OO(Lcom/ninja/engine/o0ooOO0O;)V

    .line 28
    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_1
    check-cast p1, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    add-int/lit8 v1, v1, -0x1

    .line 38
    .line 39
    move-object v2, v0

    .line 40
    :goto_0
    const/4 v3, -0x1

    .line 41
    if-ge v3, v1, :cond_4

    .line 42
    .line 43
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Lcom/ninja/engine/Vp;

    .line 48
    .line 49
    instance-of v4, v3, Lcom/ninja/engine/Oooo0oO$OooO00o;

    .line 50
    .line 51
    if-eqz v4, :cond_3

    .line 52
    .line 53
    iget-object v4, p0, Lcom/ninja/engine/Oooo0oO;->OooOOoo:Lcom/ninja/engine/oo0OO00;

    .line 54
    .line 55
    if-eqz v4, :cond_2

    .line 56
    .line 57
    check-cast v3, Lcom/ninja/engine/Oooo0oO$OooO00o;

    .line 58
    .line 59
    iget-object v3, v3, Lcom/ninja/engine/Oooo0oO$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 60
    .line 61
    invoke-static {v4, v3, v2}, Lcom/ninja/engine/ec;->OooO0OO(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/aE;)Lcom/ninja/engine/aE;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    move-object v2, v0

    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-virtual {v3, p2}, Lcom/ninja/engine/Vp;->o0000OO(Lcom/ninja/engine/o0ooOO0O;)V

    .line 69
    .line 70
    .line 71
    :goto_1
    add-int/lit8 v1, v1, -0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_4
    move-object v0, v2

    .line 75
    :cond_5
    :goto_2
    if-nez v0, :cond_6

    .line 76
    .line 77
    return-void

    .line 78
    :cond_6
    throw v0
.end method
