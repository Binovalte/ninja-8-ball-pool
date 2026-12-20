.class public Lcom/ninja/engine/bn;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/bn$OooO00o;
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/bn$OooO00o;

.field public final OooO0O0:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0OO:Ljava/util/Deque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Deque<",
            "Lcom/ninja/engine/oO0OO00O;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/bn$OooO00o;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/ninja/engine/bn$OooO00o;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/bn;->OooO00o:Lcom/ninja/engine/bn$OooO00o;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashSet;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/ninja/engine/bn;->OooO0O0:Ljava/util/Set;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayDeque;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 24
    .line 25
    new-instance v1, Lcom/ninja/engine/oO0OO00O$OooO0O0;

    .line 26
    .line 27
    const-string v2, ""

    .line 28
    .line 29
    invoke-direct {v1, v2}, Lcom/ninja/engine/oO0OO00O$OooO0O0;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v0, v1}, Ljava/util/Deque;->push(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/lang/String;Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicInteger;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Deque;->peek()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/ninja/engine/oO0OO00O;

    .line 8
    .line 9
    instance-of v1, p2, Ljava/util/Map;

    .line 10
    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/bn;->OooO0OO(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p1, p3}, Lcom/ninja/engine/bn;->OooO0Oo(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicInteger;)Lcom/ninja/engine/oO0OO00O;

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x0

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-static {p1, v2}, Lcom/ninja/engine/ooOOOoo;->OooO0O0(Ljava/lang/String;Lcom/ninja/engine/oO0O0Oo0;)Lcom/ninja/engine/ooOOOoo;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    :goto_0
    invoke-virtual {p0, p1, p3}, Lcom/ninja/engine/bn;->OooO0oO(Lcom/ninja/engine/ooOOOoo;Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    invoke-static {v0, v2}, Lcom/ninja/engine/ooOOOoo;->OooO0O0(Ljava/lang/String;Lcom/ninja/engine/oO0O0Oo0;)Lcom/ninja/engine/ooOOOoo;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    goto :goto_0

    .line 43
    :goto_1
    check-cast p2, Ljava/util/Map;

    .line 44
    .line 45
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    if-eqz p2, :cond_2

    .line 58
    .line 59
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    check-cast p2, Ljava/util/Map$Entry;

    .line 64
    .line 65
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Ljava/lang/String;

    .line 70
    .line 71
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p0, v0, p2, p3}, Lcom/ninja/engine/bn;->OooO00o(Ljava/lang/String;Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 76
    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 80
    .line 81
    invoke-interface {p1}, Ljava/util/Deque;->pop()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO0OO00O;->OooO00o(Ljava/lang/String;)Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-eqz v1, :cond_4

    .line 90
    .line 91
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/oO0OO00O;->OooO0Oo(Ljava/lang/String;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_4
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO0OO00O;->OooO0O0(Ljava/lang/String;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    instance-of p2, p2, Lcom/ninja/engine/oO0OO00O;

    .line 100
    .line 101
    if-eqz p2, :cond_5

    .line 102
    .line 103
    iget-object p2, p0, Lcom/ninja/engine/bn;->OooO00o:Lcom/ninja/engine/bn$OooO00o;

    .line 104
    .line 105
    invoke-virtual {p2, p1, p3}, Lcom/ninja/engine/bn$OooO00o;->OooOO0o(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 106
    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_5
    iget-object p2, p0, Lcom/ninja/engine/bn;->OooO00o:Lcom/ninja/engine/bn$OooO00o;

    .line 110
    .line 111
    if-eqz p3, :cond_6

    .line 112
    .line 113
    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 114
    .line 115
    .line 116
    move-result p3

    .line 117
    goto :goto_3

    .line 118
    :cond_6
    const/4 p3, -0x1

    .line 119
    :goto_3
    invoke-virtual {p2, p1, p3}, Lcom/ninja/engine/bn$OooO00o;->OooO0O0(Ljava/lang/String;I)V

    .line 120
    .line 121
    .line 122
    :goto_4
    return-void
.end method

.method public OooO0O0()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Deque;->getLast()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/ninja/engine/oO0OO00O;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/Collection;->clear()V

    .line 12
    .line 13
    .line 14
    check-cast v0, Lcom/ninja/engine/oO0OO00O$OooO0O0;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/ninja/engine/oO0OO00O$OooO0O0;->OooO0o0()Ljava/util/Map;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public final OooO0OO(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Deque;->descendingIterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/16 v3, 0x2e

    .line 17
    .line 18
    if-eqz v2, :cond_3

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lcom/ninja/engine/oO0OO00O;

    .line 25
    .line 26
    instance-of v4, v2, Lcom/ninja/engine/oO0OO00O$OooO0OO;

    .line 27
    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    return-object p1

    .line 32
    :cond_0
    check-cast v2, Lcom/ninja/engine/oO0OO00O$OooO0O0;

    .line 33
    .line 34
    iget-object v4, v2, Lcom/ninja/engine/oO0OO00O$OooO0O0;->OooO0O0:Ljava/lang/String;

    .line 35
    .line 36
    if-nez v4, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-lez v4, :cond_2

    .line 44
    .line 45
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    :cond_2
    iget-object v2, v2, Lcom/ninja/engine/oO0OO00O$OooO0O0;->OooO0O0:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    :goto_1
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-lez v0, :cond_4

    .line 59
    .line 60
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    :cond_4
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const/4 p1, 0x0

    .line 67
    const/16 v0, 0x5b

    .line 68
    .line 69
    invoke-virtual {v1, p1, v0}, Ljava/lang/StringBuilder;->insert(IC)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    const/16 v0, 0x5d

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    return-object p1
.end method

.method public final OooO0Oo(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicInteger;)Lcom/ninja/engine/oO0OO00O;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oO0OO00O$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/oO0OO00O$OooO0O0;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0, p2}, Lcom/ninja/engine/bn;->OooO00o(Ljava/lang/String;Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 10
    .line 11
    invoke-interface {p1, v0}, Ljava/util/Deque;->push(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public OooO0o(Lcom/ninja/engine/ooOOOoo;Ljava/util/concurrent/atomic/AtomicInteger;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/ooOOOoo;->OooO0OO()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/Deque;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-le v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Deque;->pop()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {p1}, Lcom/ninja/engine/O00000;->OooO0O0(Ljava/lang/String;)[Lcom/ninja/engine/O00000$OooO00o;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v2, 0x0

    .line 25
    :goto_1
    array-length v3, v0

    .line 26
    if-ge v2, v3, :cond_7

    .line 27
    .line 28
    aget-object v3, v0, v2

    .line 29
    .line 30
    iget-object v3, v3, Lcom/ninja/engine/O00000$OooO00o;->OooO00o:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v4, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 33
    .line 34
    invoke-interface {v4}, Ljava/util/Deque;->peek()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    check-cast v4, Lcom/ninja/engine/oO0OO00O;

    .line 39
    .line 40
    invoke-virtual {v4, v3}, Lcom/ninja/engine/oO0OO00O;->OooO0O0(Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    instance-of v5, v5, Lcom/ninja/engine/oO0OO00O$OooO0OO;

    .line 45
    .line 46
    if-eqz v5, :cond_2

    .line 47
    .line 48
    invoke-virtual {v4, v3}, Lcom/ninja/engine/oO0OO00O;->OooO0O0(Ljava/lang/String;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Lcom/ninja/engine/oO0OO00O$OooO0OO;

    .line 53
    .line 54
    iget-object v5, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 55
    .line 56
    invoke-interface {v5, v4}, Ljava/util/Deque;->push(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    array-length v5, v0

    .line 60
    sub-int/2addr v5, v1

    .line 61
    if-ne v2, v5, :cond_1

    .line 62
    .line 63
    new-instance v5, Lcom/ninja/engine/oO0OO00O$OooO0O0;

    .line 64
    .line 65
    invoke-direct {v5}, Lcom/ninja/engine/oO0OO00O$OooO0O0;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v4, v3, v5}, Lcom/ninja/engine/oO0OO00O$OooO0OO;->OooO0Oo(Ljava/lang/String;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    iget-object v3, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 72
    .line 73
    invoke-virtual {v4}, Lcom/ninja/engine/oO0OO00O$OooO0OO;->OooO0o0()Lcom/ninja/engine/oO0OO00O$OooO0O0;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-interface {v3, v4}, Ljava/util/Deque;->push(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    iget-object v3, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 81
    .line 82
    invoke-interface {v3}, Ljava/util/Deque;->peek()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    check-cast v3, Lcom/ninja/engine/oO0OO00O;

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_2
    invoke-virtual {v4, v3}, Lcom/ninja/engine/oO0OO00O;->OooO0O0(Ljava/lang/String;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    instance-of v5, v5, Lcom/ninja/engine/oO0OO00O$OooO0O0;

    .line 94
    .line 95
    if-eqz v5, :cond_3

    .line 96
    .line 97
    array-length v5, v0

    .line 98
    sub-int/2addr v5, v1

    .line 99
    if-ge v2, v5, :cond_3

    .line 100
    .line 101
    invoke-virtual {v4, v3}, Lcom/ninja/engine/oO0OO00O;->OooO0O0(Ljava/lang/String;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    check-cast v3, Lcom/ninja/engine/oO0OO00O;

    .line 106
    .line 107
    iget-object v4, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 108
    .line 109
    invoke-interface {v4, v3}, Ljava/util/Deque;->push(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_3
    invoke-virtual {v4, v3}, Lcom/ninja/engine/oO0OO00O;->OooO00o(Ljava/lang/String;)Z

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    if-eqz v4, :cond_6

    .line 118
    .line 119
    array-length v4, v0

    .line 120
    sub-int/2addr v4, v1

    .line 121
    if-ne v2, v4, :cond_4

    .line 122
    .line 123
    new-instance v4, Lcom/ninja/engine/oO0OO00O$OooO0OO;

    .line 124
    .line 125
    invoke-direct {v4}, Lcom/ninja/engine/oO0OO00O$OooO0OO;-><init>()V

    .line 126
    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_4
    new-instance v4, Lcom/ninja/engine/oO0OO00O$OooO0O0;

    .line 130
    .line 131
    invoke-direct {v4}, Lcom/ninja/engine/oO0OO00O$OooO0O0;-><init>()V

    .line 132
    .line 133
    .line 134
    :goto_2
    invoke-virtual {p0, v3, v4, p2}, Lcom/ninja/engine/bn;->OooO00o(Ljava/lang/String;Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 135
    .line 136
    .line 137
    iget-object v3, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 138
    .line 139
    invoke-interface {v3, v4}, Ljava/util/Deque;->push(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    instance-of v3, v4, Lcom/ninja/engine/oO0OO00O$OooO0OO;

    .line 143
    .line 144
    if-eqz v3, :cond_5

    .line 145
    .line 146
    iget-object v3, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 147
    .line 148
    check-cast v4, Lcom/ninja/engine/oO0OO00O$OooO0OO;

    .line 149
    .line 150
    invoke-virtual {v4}, Lcom/ninja/engine/oO0OO00O$OooO0OO;->OooO0o0()Lcom/ninja/engine/oO0OO00O$OooO0O0;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    invoke-interface {v3, v4}, Ljava/util/Deque;->push(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    :cond_5
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 158
    .line 159
    goto/16 :goto_1

    .line 160
    .line 161
    :cond_6
    iget-object v0, p0, Lcom/ninja/engine/bn;->OooO00o:Lcom/ninja/engine/bn$OooO00o;

    .line 162
    .line 163
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 164
    .line 165
    .line 166
    move-result p2

    .line 167
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/bn$OooO00o;->OooO0OO(Ljava/lang/String;I)V

    .line 168
    .line 169
    .line 170
    :cond_7
    return-void
.end method

.method public final OooO0o0(Ljava/lang/String;ZLjava/util/concurrent/atomic/AtomicInteger;)Lcom/ninja/engine/oO0OO00O;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oO0OO00O$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/oO0OO00O$OooO0O0;-><init>(Ljava/lang/String;Z)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0, p3}, Lcom/ninja/engine/bn;->OooO00o(Ljava/lang/String;Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 10
    .line 11
    invoke-interface {p1, v0}, Ljava/util/Deque;->push(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public OooO0oO(Lcom/ninja/engine/ooOOOoo;Ljava/util/concurrent/atomic/AtomicInteger;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/ooOOOoo;->OooO0OO()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/Deque;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-le v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Deque;->pop()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {p1}, Lcom/ninja/engine/O00000;->OooO0O0(Ljava/lang/String;)[Lcom/ninja/engine/O00000$OooO00o;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x0

    .line 26
    :goto_1
    array-length v4, v0

    .line 27
    if-ge v3, v4, :cond_6

    .line 28
    .line 29
    aget-object v4, v0, v3

    .line 30
    .line 31
    iget-object v4, v4, Lcom/ninja/engine/O00000$OooO00o;->OooO00o:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v5, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 34
    .line 35
    invoke-interface {v5}, Ljava/util/Deque;->peek()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    check-cast v5, Lcom/ninja/engine/oO0OO00O;

    .line 40
    .line 41
    invoke-virtual {v5, v4}, Lcom/ninja/engine/oO0OO00O;->OooO0O0(Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    instance-of v6, v6, Lcom/ninja/engine/oO0OO00O;

    .line 46
    .line 47
    if-eqz v6, :cond_2

    .line 48
    .line 49
    invoke-virtual {v5, v4}, Lcom/ninja/engine/oO0OO00O;->OooO0O0(Ljava/lang/String;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    check-cast v4, Lcom/ninja/engine/oO0OO00O;

    .line 54
    .line 55
    array-length v5, v0

    .line 56
    sub-int/2addr v5, v1

    .line 57
    if-ne v3, v5, :cond_1

    .line 58
    .line 59
    invoke-virtual {v4}, Lcom/ninja/engine/oO0OO00O;->OooO0OO()Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-nez v5, :cond_1

    .line 64
    .line 65
    iget-object v0, p0, Lcom/ninja/engine/bn;->OooO00o:Lcom/ninja/engine/bn$OooO00o;

    .line 66
    .line 67
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/bn$OooO00o;->OooO0OO(Ljava/lang/String;I)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_1
    iget-object v5, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 76
    .line 77
    invoke-interface {v5, v4}, Ljava/util/Deque;->push(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    iget-object v4, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 81
    .line 82
    invoke-interface {v4}, Ljava/util/Deque;->peek()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    instance-of v4, v4, Lcom/ninja/engine/oO0OO00O$OooO0OO;

    .line 87
    .line 88
    if-eqz v4, :cond_4

    .line 89
    .line 90
    iget-object v4, p0, Lcom/ninja/engine/bn;->OooO0OO:Ljava/util/Deque;

    .line 91
    .line 92
    invoke-interface {v4}, Ljava/util/Deque;->peek()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    check-cast v5, Lcom/ninja/engine/oO0OO00O$OooO0OO;

    .line 97
    .line 98
    invoke-virtual {v5}, Lcom/ninja/engine/oO0OO00O$OooO0OO;->OooO0o0()Lcom/ninja/engine/oO0OO00O$OooO0O0;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    invoke-interface {v4, v5}, Ljava/util/Deque;->push(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_2
    invoke-virtual {v5, v4}, Lcom/ninja/engine/oO0OO00O;->OooO00o(Ljava/lang/String;)Z

    .line 107
    .line 108
    .line 109
    move-result v5

    .line 110
    if-eqz v5, :cond_5

    .line 111
    .line 112
    array-length v5, v0

    .line 113
    sub-int/2addr v5, v1

    .line 114
    if-ge v3, v5, :cond_3

    .line 115
    .line 116
    const/4 v5, 0x1

    .line 117
    goto :goto_2

    .line 118
    :cond_3
    const/4 v5, 0x0

    .line 119
    :goto_2
    invoke-virtual {p0, v4, v5, p2}, Lcom/ninja/engine/bn;->OooO0o0(Ljava/lang/String;ZLjava/util/concurrent/atomic/AtomicInteger;)Lcom/ninja/engine/oO0OO00O;

    .line 120
    .line 121
    .line 122
    :cond_4
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_5
    iget-object p1, p0, Lcom/ninja/engine/bn;->OooO00o:Lcom/ninja/engine/bn$OooO00o;

    .line 126
    .line 127
    invoke-virtual {p1, v4, p2}, Lcom/ninja/engine/bn$OooO00o;->OooOOO0(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 128
    .line 129
    .line 130
    :cond_6
    return-void
.end method
