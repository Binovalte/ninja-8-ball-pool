.class public final Lcom/ninja/engine/OooOo00$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0oOOooo;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OooOo00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/o0oOOooo<",
        "TE;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAbstractChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractChannel.kt\nkotlinx/coroutines/channels/AbstractChannel$Itr\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,1132:1\n332#2,5:1133\n*S KotlinDebug\n*F\n+ 1 AbstractChannel.kt\nkotlinx/coroutines/channels/AbstractChannel$Itr\n*L\n853#1:1133,5\n*E\n"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/OooOo00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/OooOo00<",
            "TE;>;"
        }
    .end annotation
.end field

.field public OooO0O0:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/OooOo00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/OooOo00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/OooOo00<",
            "TE;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/OooOo00$OooO00o;->OooO00o:Lcom/ninja/engine/OooOo00;

    .line 5
    .line 6
    sget-object p1, Lcom/ninja/engine/OooOo0;->OooO0o:Lcom/ninja/engine/dx;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/ninja/engine/OooOo00$OooO00o;->OooO0O0:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method

.method public static final synthetic OooO0OO(Lcom/ninja/engine/OooOo00$OooO00o;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OooOo00$OooO00o;->OooO0o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 2
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO00o;->OooO0O0:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/OooOo0;->OooO0o:Lcom/ninja/engine/dx;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    :goto_0
    invoke-virtual {p0, v0}, Lcom/ninja/engine/OooOo00$OooO00o;->OooO0o0(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Lcom/ninja/engine/o0oOo000;->OooO00o(Z)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO00o;->OooO00o:Lcom/ninja/engine/OooOo00;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/ninja/engine/OooOo00;->o00Ooo()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lcom/ninja/engine/OooOo00$OooO00o;->OooO0O0:Ljava/lang/Object;

    .line 23
    .line 24
    if-eq v0, v1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OooOo00$OooO00o;->OooO0o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public synthetic OooO0O0(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Since 1.3.0, binary compatibility with versions <= 1.2.x"
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "next"
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/o0oOOooo$OooO00o;->OooO00o(Lcom/ninja/engine/o0oOOooo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final OooO0Oo()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO00o;->OooO0O0:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/ooooOo;->OooO0o0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/o0o00o;->OooO0O0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/o0o00o0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/ninja/engine/OooOo00$OooO0Oo;

    .line 10
    .line 11
    invoke-direct {v1, p0, v0}, Lcom/ninja/engine/OooOo00$OooO0Oo;-><init>(Lcom/ninja/engine/OooOo00$OooO00o;Lcom/ninja/engine/o0o00o00;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v2, p0, Lcom/ninja/engine/OooOo00$OooO00o;->OooO00o:Lcom/ninja/engine/OooOo00;

    .line 15
    .line 16
    invoke-static {v2, v1}, Lcom/ninja/engine/OooOo00;->OoooOOO(Lcom/ninja/engine/OooOo00;Lcom/ninja/engine/Uk;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    iget-object v2, p0, Lcom/ninja/engine/OooOo00$OooO00o;->OooO00o:Lcom/ninja/engine/OooOo00;

    .line 23
    .line 24
    invoke-static {v2, v0, v1}, Lcom/ninja/engine/OooOo00;->OoooOoo(Lcom/ninja/engine/OooOo00;Lcom/ninja/engine/o0o00o00;Lcom/ninja/engine/Uk;)V

    .line 25
    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_1
    iget-object v2, p0, Lcom/ninja/engine/OooOo00$OooO00o;->OooO00o:Lcom/ninja/engine/OooOo00;

    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/ninja/engine/OooOo00;->o00Ooo()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {p0, v2}, Lcom/ninja/engine/OooOo00$OooO00o;->OooO0oO(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    instance-of v3, v2, Lcom/ninja/engine/o0ooOO0O;

    .line 38
    .line 39
    if-eqz v3, :cond_3

    .line 40
    .line 41
    check-cast v2, Lcom/ninja/engine/o0ooOO0O;

    .line 42
    .line 43
    iget-object v1, v2, Lcom/ninja/engine/o0ooOO0O;->OooOo0O:Ljava/lang/Throwable;

    .line 44
    .line 45
    if-nez v1, :cond_2

    .line 46
    .line 47
    sget-object v1, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-static {v1}, Lcom/ninja/engine/o0oOo000;->OooO00o(Z)Ljava/lang/Boolean;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    :goto_0
    invoke-static {v1}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-interface {v0, v1}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    sget-object v1, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 63
    .line 64
    invoke-virtual {v2}, Lcom/ninja/engine/o0ooOO0O;->o0000OoO()Ljava/lang/Throwable;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-static {v1}, Lcom/ninja/engine/an;->OooO00o(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    sget-object v3, Lcom/ninja/engine/OooOo0;->OooO0o:Lcom/ninja/engine/dx;

    .line 74
    .line 75
    if-eq v2, v3, :cond_0

    .line 76
    .line 77
    const/4 v1, 0x1

    .line 78
    invoke-static {v1}, Lcom/ninja/engine/o0oOo000;->OooO00o(Z)Ljava/lang/Boolean;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iget-object v3, p0, Lcom/ninja/engine/OooOo00$OooO00o;->OooO00o:Lcom/ninja/engine/OooOo00;

    .line 83
    .line 84
    iget-object v3, v3, Lcom/ninja/engine/Oooo0oO;->OooOOoo:Lcom/ninja/engine/oo0OO00;

    .line 85
    .line 86
    if-eqz v3, :cond_4

    .line 87
    .line 88
    invoke-interface {v0}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    invoke-static {v3, v2, v4}, Lcom/ninja/engine/ec;->OooO00o(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oo0OO00;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    goto :goto_1

    .line 97
    :cond_4
    const/4 v2, 0x0

    .line 98
    :goto_1
    invoke-interface {v0, v1, v2}, Lcom/ninja/engine/o0o00o00;->OoooO0(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)V

    .line 99
    .line 100
    .line 101
    :goto_2
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00o0;->OooOoO()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    if-ne v0, v1, :cond_5

    .line 110
    .line 111
    invoke-static {p1}, Lcom/ninja/engine/oOo000OO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)V

    .line 112
    .line 113
    .line 114
    :cond_5
    return-object v0
.end method

.method public final OooO0o0(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o0ooOO0O;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/o0ooOO0O;

    .line 6
    .line 7
    iget-object v0, p1, Lcom/ninja/engine/o0ooOO0O;->OooOo0O:Ljava/lang/Throwable;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/o0ooOO0O;->o0000OoO()Ljava/lang/Throwable;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Lcom/ninja/engine/Qu;->OooOOOo(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    throw p1

    .line 22
    :cond_1
    const/4 p1, 0x1

    .line 23
    return p1
.end method

.method public final OooO0oO(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/OooOo00$OooO00o;->OooO0O0:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public next()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO00o;->OooO0O0:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/o0ooOO0O;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    sget-object v1, Lcom/ninja/engine/OooOo0;->OooO0o:Lcom/ninja/engine/dx;

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    iput-object v1, p0, Lcom/ninja/engine/OooOo00$OooO00o;->OooO0O0:Ljava/lang/Object;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v1, "\'hasNext\' should be called prior to \'next\' invocation"

    .line 17
    .line 18
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw v0

    .line 22
    :cond_1
    check-cast v0, Lcom/ninja/engine/o0ooOO0O;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/ninja/engine/o0ooOO0O;->o0000OoO()Ljava/lang/Throwable;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Lcom/ninja/engine/Qu;->OooOOOo(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    throw v0
.end method
