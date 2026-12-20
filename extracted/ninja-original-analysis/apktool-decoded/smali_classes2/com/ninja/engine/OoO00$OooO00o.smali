.class public abstract Lcom/ninja/engine/OoO00$OooO00o;
.super Lcom/ninja/engine/o0O00OO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OoO00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLockFreeLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,671:1\n1#2:672\n*E\n"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0O00OO;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract OooO()Lcom/ninja/engine/OoO00;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end method

.method public final OooO00o(Lcom/ninja/engine/o0O00OoO;Ljava/lang/Object;)V
    .locals 4
    .param p1    # Lcom/ninja/engine/o0O00OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0O00OoO<",
            "*>;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p2, 0x0

    .line 6
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00$OooO00o;->OooO0oo()Lcom/ninja/engine/OoO00;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00$OooO00o;->OooO()Lcom/ninja/engine/OoO00;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-nez v1, :cond_2

    .line 18
    .line 19
    return-void

    .line 20
    :cond_2
    if-eqz p2, :cond_3

    .line 21
    .line 22
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/OoO00$OooO00o;->OooOOO(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    goto :goto_1

    .line 27
    :cond_3
    move-object v2, v1

    .line 28
    :goto_1
    sget-object v3, Lcom/ninja/engine/OoO00;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 29
    .line 30
    invoke-static {v3, v0, p1, v2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_4

    .line 35
    .line 36
    if-eqz p2, :cond_4

    .line 37
    .line 38
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/OoO00$OooO00o;->OooO0o(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)V

    .line 39
    .line 40
    .line 41
    :cond_4
    return-void
.end method

.method public final OooO0OO(Lcom/ninja/engine/o0O00OoO;)Ljava/lang/Object;
    .locals 5
    .param p1    # Lcom/ninja/engine/o0O00OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0O00OoO<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    :cond_0
    :goto_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OoO00$OooO00o;->OooOOO0(Lcom/ninja/engine/kc;)Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    sget-object p1, Lcom/ninja/engine/o0oO0Ooo;->OooO0O0:Ljava/lang/Object;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_1
    iget-object v1, v0, Lcom/ninja/engine/OoO00;->_next:Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-ne v1, p1, :cond_2

    .line 14
    .line 15
    return-object v2

    .line 16
    :cond_2
    invoke-virtual {p1}, Lcom/ninja/engine/o0O00OoO;->OooO0oo()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_3

    .line 21
    .line 22
    return-object v2

    .line 23
    :cond_3
    instance-of v3, v1, Lcom/ninja/engine/kc;

    .line 24
    .line 25
    if-eqz v3, :cond_5

    .line 26
    .line 27
    check-cast v1, Lcom/ninja/engine/kc;

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Lcom/ninja/engine/kc;->OooO0O0(Lcom/ninja/engine/kc;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_4

    .line 34
    .line 35
    sget-object p1, Lcom/ninja/engine/o0oO0Ooo;->OooO0O0:Ljava/lang/Object;

    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_4
    invoke-virtual {v1, v0}, Lcom/ninja/engine/kc;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_5
    invoke-virtual {p0, v0}, Lcom/ninja/engine/OoO00$OooO00o;->OooO0o0(Lcom/ninja/engine/OoO00;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    if-eqz v3, :cond_6

    .line 47
    .line 48
    return-object v3

    .line 49
    :cond_6
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/OoO00$OooO00o;->OooOO0o(Lcom/ninja/engine/OoO00;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-nez v3, :cond_0

    .line 54
    .line 55
    new-instance v3, Lcom/ninja/engine/OoO00$OooO0Oo;

    .line 56
    .line 57
    move-object v4, v1

    .line 58
    check-cast v4, Lcom/ninja/engine/OoO00;

    .line 59
    .line 60
    invoke-direct {v3, v0, v4, p0}, Lcom/ninja/engine/OoO00$OooO0Oo;-><init>(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00$OooO00o;)V

    .line 61
    .line 62
    .line 63
    sget-object v4, Lcom/ninja/engine/OoO00;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 64
    .line 65
    invoke-static {v4, v0, v1, v3}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_0

    .line 70
    .line 71
    :try_start_0
    invoke-virtual {v3, v0}, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    sget-object v0, Lcom/ninja/engine/OOO000;->OooO00o:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    .line 77
    if-eq v4, v0, :cond_0

    .line 78
    .line 79
    return-object v2

    .line 80
    :catchall_0
    move-exception p1

    .line 81
    sget-object v2, Lcom/ninja/engine/OoO00;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 82
    .line 83
    invoke-static {v2, v0, v3, v1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    throw p1
.end method

.method public abstract OooO0o(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)V
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
.end method

.method public OooO0o0(Lcom/ninja/engine/OoO00;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public abstract OooO0oO(Lcom/ninja/engine/OoO00$OooO0Oo;)V
    .param p1    # Lcom/ninja/engine/OoO00$OooO0Oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
.end method

.method public abstract OooO0oo()Lcom/ninja/engine/OoO00;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end method

.method public OooOO0(Lcom/ninja/engine/OoO00$OooO0Oo;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00$OooO0Oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OoO00$OooO00o;->OooO0oO(Lcom/ninja/engine/OoO00$OooO0Oo;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    return-object p1
.end method

.method public OooOO0O(Lcom/ninja/engine/OoO00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooOO0o(Lcom/ninja/engine/OoO00;Ljava/lang/Object;)Z
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public abstract OooOOO(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)Ljava/lang/Object;
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end method

.method public OooOOO0(Lcom/ninja/engine/kc;)Lcom/ninja/engine/OoO00;
    .locals 0
    .param p1    # Lcom/ninja/engine/kc;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00$OooO00o;->OooO0oo()Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method
