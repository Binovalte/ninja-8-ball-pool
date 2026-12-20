.class public final Lcom/ninja/engine/oO0ooOO0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDebugCoroutineInfoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugCoroutineInfoImpl.kt\nkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n1#2:102\n*E\n"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/Pu;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooO0O0:J
    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public final OooO0OO:Ljava/lang/ref/WeakReference;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/ninja/engine/oO0OoO;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0Oo:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public OooO0o:Ljava/lang/ref/WeakReference;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/ninja/engine/oO0o0O;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0o0:Ljava/lang/Thread;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/Pu;J)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Pu;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/ninja/engine/oO0ooOO0;->OooO00o:Lcom/ninja/engine/Pu;

    .line 5
    .line 6
    iput-wide p3, p0, Lcom/ninja/engine/oO0ooOO0;->OooO0O0:J

    .line 7
    .line 8
    new-instance p2, Ljava/lang/ref/WeakReference;

    .line 9
    .line 10
    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object p2, p0, Lcom/ninja/engine/oO0ooOO0;->OooO0OO:Ljava/lang/ref/WeakReference;

    .line 14
    .line 15
    const-string p1, "CREATED"

    .line 16
    .line 17
    iput-object p1, p0, Lcom/ninja/engine/oO0ooOO0;->OooO0Oo:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public static final synthetic OooO00o(Lcom/ninja/engine/oO0ooOO0;Lcom/ninja/engine/dq;Lcom/ninja/engine/oO0o0O;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/oO0ooOO0;->OooOO0O(Lcom/ninja/engine/dq;Lcom/ninja/engine/oO0o0O;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final OooO(Lcom/ninja/engine/oO0o0O;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0o0O;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/oO0ooOO0;->OooO0o:Ljava/lang/ref/WeakReference;

    .line 11
    .line 12
    return-void
.end method

.method public final OooO0O0()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/StackTraceElement;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0ooOO0;->OooO00o:Lcom/ninja/engine/Pu;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/o0oooOo0;->Oooo00o()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v1, Lcom/ninja/engine/oO0ooOO0$OooO00o;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, v0, v2}, Lcom/ninja/engine/oO0ooOO0$OooO00o;-><init>(Lcom/ninja/engine/oO0ooOO0;Lcom/ninja/engine/Pu;Lcom/ninja/engine/oOo00OOO;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1}, Lcom/ninja/engine/eq;->OooO0O0(Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/bq;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lcom/ninja/engine/eq;->o00O0o(Lcom/ninja/engine/bq;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method public final OooO0OO()Lcom/ninja/engine/oO0OoO;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0ooOO0;->OooO0OO:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/ninja/engine/oO0OoO;

    .line 8
    .line 9
    return-object v0
.end method

.method public final OooO0Oo()Lcom/ninja/engine/Pu;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0ooOO0;->OooO00o:Lcom/ninja/engine/Pu;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0o()Lcom/ninja/engine/oO0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0ooOO0;->OooO0o:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/ninja/engine/oO0o0O;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return-object v0
.end method

.method public final OooO0o0()Ljava/util/List;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/StackTraceElement;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0ooOO0;->OooO0O0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final OooO0oO()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0ooOO0;->OooO0Oo:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0oo()Ljava/util/List;
    .locals 3
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/StackTraceElement;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0ooOO0;->OooO0o()Lcom/ninja/engine/oO0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/ninja/engine/o0oooOo0;->Oooo00o()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    :goto_0
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/ninja/engine/oO0o0O;->Oooo0OO()Ljava/lang/StackTraceElement;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-interface {v0}, Lcom/ninja/engine/oO0o0O;->OooOo00()Lcom/ninja/engine/oO0o0O;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    return-object v1
.end method

.method public final OooOO0(Ljava/lang/String;Lcom/ninja/engine/oOo00OOO;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0ooOO0;->OooO0Oo:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-string v0, "SUSPENDED"

    .line 10
    .line 11
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/ninja/engine/oO0ooOO0;->OooO0o()Lcom/ninja/engine/oO0o0O;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iput-object p1, p0, Lcom/ninja/engine/oO0ooOO0;->OooO0Oo:Ljava/lang/String;

    .line 25
    .line 26
    instance-of v0, p2, Lcom/ninja/engine/oO0o0O;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    check-cast p2, Lcom/ninja/engine/oO0o0O;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move-object p2, v1

    .line 35
    :goto_0
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oO0ooOO0;->OooO(Lcom/ninja/engine/oO0o0O;)V

    .line 36
    .line 37
    .line 38
    const-string p2, "RUNNING"

    .line 39
    .line 40
    invoke-static {p1, p2}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    :cond_2
    iput-object v1, p0, Lcom/ninja/engine/oO0ooOO0;->OooO0o0:Ljava/lang/Thread;

    .line 51
    .line 52
    return-void
.end method

.method public final OooOO0O(Lcom/ninja/engine/dq;Lcom/ninja/engine/oO0o0O;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/dq<",
            "-",
            "Ljava/lang/StackTraceElement;",
            ">;",
            "Lcom/ninja/engine/oO0o0O;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/ninja/engine/oO0ooOO0$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/ninja/engine/oO0ooOO0$OooO0O0;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/oO0ooOO0$OooO0O0;->OooOoOO:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/ninja/engine/oO0ooOO0$OooO0O0;->OooOoOO:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/oO0ooOO0$OooO0O0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/ninja/engine/oO0ooOO0$OooO0O0;-><init>(Lcom/ninja/engine/oO0ooOO0;Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/ninja/engine/oO0ooOO0$OooO0O0;->OooOoO0:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/oO0ooOO0$OooO0O0;->OooOoOO:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p1, v0, Lcom/ninja/engine/oO0ooOO0$OooO0O0;->OooOo:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, Lcom/ninja/engine/oO0o0O;

    .line 41
    .line 42
    iget-object p2, v0, Lcom/ninja/engine/oO0ooOO0$OooO0O0;->OooOo0o:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p2, Lcom/ninja/engine/dq;

    .line 45
    .line 46
    iget-object v2, v0, Lcom/ninja/engine/oO0ooOO0$OooO0O0;->OooOo0O:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v2, Lcom/ninja/engine/oO0ooOO0;

    .line 49
    .line 50
    invoke-static {p3}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p1

    .line 62
    :cond_2
    invoke-static {p3}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object v2, p0

    .line 66
    :goto_1
    if-nez p2, :cond_3

    .line 67
    .line 68
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 69
    .line 70
    return-object p1

    .line 71
    :cond_3
    invoke-interface {p2}, Lcom/ninja/engine/oO0o0O;->Oooo0OO()Ljava/lang/StackTraceElement;

    .line 72
    .line 73
    .line 74
    move-result-object p3

    .line 75
    if-eqz p3, :cond_5

    .line 76
    .line 77
    iput-object v2, v0, Lcom/ninja/engine/oO0ooOO0$OooO0O0;->OooOo0O:Ljava/lang/Object;

    .line 78
    .line 79
    iput-object p1, v0, Lcom/ninja/engine/oO0ooOO0$OooO0O0;->OooOo0o:Ljava/lang/Object;

    .line 80
    .line 81
    iput-object p2, v0, Lcom/ninja/engine/oO0ooOO0$OooO0O0;->OooOo:Ljava/lang/Object;

    .line 82
    .line 83
    iput v3, v0, Lcom/ninja/engine/oO0ooOO0$OooO0O0;->OooOoOO:I

    .line 84
    .line 85
    invoke-virtual {p1, p3, v0}, Lcom/ninja/engine/dq;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    if-ne p3, v1, :cond_4

    .line 90
    .line 91
    return-object v1

    .line 92
    :cond_4
    move-object v4, p2

    .line 93
    move-object p2, p1

    .line 94
    move-object p1, v4

    .line 95
    :goto_2
    move-object v4, p2

    .line 96
    move-object p2, p1

    .line 97
    move-object p1, v4

    .line 98
    :cond_5
    invoke-interface {p2}, Lcom/ninja/engine/oO0o0O;->OooOo00()Lcom/ninja/engine/oO0o0O;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    if-eqz p2, :cond_6

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_6
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 106
    .line 107
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2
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
    const-string v1, "DebugCoroutineInfo(state="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/oO0ooOO0;->OooO0oO()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, ",context="

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/ninja/engine/oO0ooOO0;->OooO0OO()Lcom/ninja/engine/oO0OoO;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const/16 v1, 0x29

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0
.end method
