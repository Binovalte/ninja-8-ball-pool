.class public final Lcom/ninja/engine/B6;
.super Lcom/ninja/engine/n0;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOO0O00O;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMainDispatchers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainDispatchers.kt\nkotlinx/coroutines/internal/MissingMainCoroutineDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,137:1\n1#2:138\n*E\n"
.end annotation


# instance fields
.field public final OooOo0:Ljava/lang/Throwable;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooOo0O:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/n0;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/B6;->OooOo0:Ljava/lang/Throwable;

    iput-object p2, p0, Lcom/ninja/engine/B6;->OooOo0O:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Throwable;Ljava/lang/String;ILcom/ninja/engine/oOO000oo;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/B6;-><init>(Ljava/lang/Throwable;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic o0000(JLcom/ninja/engine/o0o00o00;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/B6;->o0000oOO(JLcom/ninja/engine/o0o00o00;)Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic o0000OOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/B6;->o0000o(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public o0000Oo(Lcom/ninja/engine/oO0OoO;)Z
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/B6;->o0000oO0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/ninja/engine/O000000O;

    .line 5
    .line 6
    invoke-direct {p1}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p1
.end method

.method public o0000OoO(I)Lcom/ninja/engine/oO0Ooo;
    .locals 0
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/B6;->o0000oO0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/ninja/engine/O000000O;

    .line 5
    .line 6
    invoke-direct {p1}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p1
.end method

.method public o0000o(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)Ljava/lang/Void;
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/B6;->o0000oO0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/ninja/engine/O000000O;

    .line 5
    .line 6
    invoke-direct {p1}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p1
.end method

.method public o0000o0O()Lcom/ninja/engine/n0;
    .locals 0
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    return-object p0
.end method

.method public final o0000oO0()Ljava/lang/Void;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/B6;->OooOo0:Ljava/lang/Throwable;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "Module with the Main dispatcher had failed to initialize"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/B6;->OooOo0O:Ljava/lang/String;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v3, ". "

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    if-nez v1, :cond_1

    .line 37
    .line 38
    :cond_0
    const-string v1, ""

    .line 39
    .line 40
    :cond_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    iget-object v2, p0, Lcom/ninja/engine/B6;->OooOo0:Ljava/lang/Throwable;

    .line 50
    .line 51
    invoke-direct {v1, v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    throw v1

    .line 55
    :cond_2
    invoke-static {}, Lcom/ninja/engine/r0;->OooO0o0()Ljava/lang/Void;

    .line 56
    .line 57
    .line 58
    new-instance v0, Lcom/ninja/engine/O000000O;

    .line 59
    .line 60
    invoke-direct {v0}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 61
    .line 62
    .line 63
    throw v0
.end method

.method public o0000oOO(JLcom/ninja/engine/o0o00o00;)Ljava/lang/Void;
    .locals 0
    .param p3    # Lcom/ninja/engine/o0o00o00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/ninja/engine/o0o00o00<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Void;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/B6;->o0000oO0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/ninja/engine/O000000O;

    .line 5
    .line 6
    invoke-direct {p1}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p1
.end method

.method public o000oOoO(JLcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p3    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/B6;->o0000oO0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/ninja/engine/O000000O;

    .line 5
    .line 6
    invoke-direct {p1}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p1
.end method

.method public oo0o0Oo(JLjava/lang/Runnable;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oOOO0OO0;
    .locals 0
    .param p3    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/B6;->o0000oO0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/ninja/engine/O000000O;

    .line 5
    .line 6
    invoke-direct {p1}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p1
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
    const-string v1, "Dispatchers.Main[missing"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/B6;->OooOo0:Ljava/lang/Throwable;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v2, ", cause="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, Lcom/ninja/engine/B6;->OooOo0:Ljava/lang/Throwable;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const-string v1, ""

    .line 36
    .line 37
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const/16 v1, 0x5d

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0
.end method
