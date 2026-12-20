.class public Lcom/ninja/engine/oOOOO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static OooO0OO:Lcom/ninja/engine/oOOOO00o;


# instance fields
.field public final OooO00o:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/ninja/engine/oOOOoo00;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/oOOOO00o;->OooO00o:Ljava/util/Map;

    .line 10
    .line 11
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/ninja/engine/oOOOO00o;->OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 17
    .line 18
    return-void
.end method

.method public static OooO0oO()Lcom/ninja/engine/oOOOO00o;
    .locals 2

    .line 1
    sget-object v0, Lcom/ninja/engine/oOOOO00o;->OooO0OO:Lcom/ninja/engine/oOOOO00o;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/ninja/engine/oOOOO00o;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/ninja/engine/oOOOO00o;->OooO0OO:Lcom/ninja/engine/oOOOO00o;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/ninja/engine/oOOOO00o;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/ninja/engine/oOOOO00o;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/ninja/engine/oOOOO00o;->OooO0OO:Lcom/ninja/engine/oOOOO00o;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/ninja/engine/oOOOO00o;->OooO0OO:Lcom/ninja/engine/oOOOO00o;

    .line 27
    .line 28
    return-object v0
.end method

.method public static OooOO0()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/ninja/engine/oOOOO00o;->OooO0oO()Lcom/ninja/engine/oOOOO00o;

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO(I)Lcom/ninja/engine/uv;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOO00o;->OooO00o:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/ninja/engine/oOOOoo00;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/ninja/engine/oOOOoo00;->OooOoo0()Lcom/ninja/engine/uv;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    sget-object p1, Lcom/ninja/engine/uv;->OooOoO0:Lcom/ninja/engine/uv;

    .line 21
    .line 22
    return-object p1
.end method

.method public OooO00o(Lcom/ninja/engine/oOOOoo00;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOO00o;->OooO00o:Ljava/util/Map;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/oOOOoo00;->OooOOo()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    sget-object v0, Lcom/ninja/engine/uv;->OooOOoo:Lcom/ninja/engine/uv;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOOOoo00;->OoooO(Lcom/ninja/engine/uv;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOO00o;->OooO0oo()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOOOoo00;->OoooO0O(I)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/ninja/engine/oO0Oo00;->OooO0O0()Lcom/ninja/engine/oO0Oo00;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/ninja/engine/oO0Oo00;->OooO00o()Lcom/ninja/engine/oOoOOOoo;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v0}, Lcom/ninja/engine/oOoOOOoo;->OooO0O0()Lcom/ninja/engine/oOOOO0OO;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, Lcom/ninja/engine/oOOOO0O0;

    .line 39
    .line 40
    invoke-direct {v1, p1}, Lcom/ninja/engine/oOOOO0O0;-><init>(Lcom/ninja/engine/oOOOoo00;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOO0OO;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOOOoo00;->Oooo0o0(Ljava/util/concurrent/Future;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public OooO0O0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOO00o;->OooO00o:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/ninja/engine/oOOOoo00;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOOO00o;->OooO0o0(Lcom/ninja/engine/oOOOoo00;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public OooO0OO(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOO00o;->OooO00o:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lcom/ninja/engine/oOOOoo00;

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOoo()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    instance-of v2, v2, Ljava/lang/String;

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    instance-of v2, p1, Ljava/lang/String;

    .line 38
    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOoo()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Ljava/lang/String;

    .line 46
    .line 47
    move-object v3, p1

    .line 48
    check-cast v3, Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_0

    .line 55
    .line 56
    :goto_1
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oOOOO00o;->OooO0o0(Lcom/ninja/engine/oOOOoo00;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    invoke-virtual {v1}, Lcom/ninja/engine/oOOOoo00;->OooOoo()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_0

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    return-void
.end method

.method public OooO0Oo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOO00o;->OooO00o:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lcom/ninja/engine/oOOOoo00;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oOOOO00o;->OooO0o0(Lcom/ninja/engine/oOOOoo00;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public OooO0o(Lcom/ninja/engine/oOOOoo00;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOO00o;->OooO00o:Ljava/util/Map;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/oOOOoo00;->OooOOo()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final OooO0o0(Lcom/ninja/engine/oOOOoo00;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/oOOOoo00;->OooO0o()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oOOOO00o;->OooO00o:Ljava/util/Map;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/ninja/engine/oOOOoo00;->OooOOo()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final OooO0oo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOO00o;->OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOO0O(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOO00o;->OooO00o:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/ninja/engine/oOOOoo00;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    sget-object v0, Lcom/ninja/engine/uv;->OooOo0:Lcom/ninja/engine/uv;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOOOoo00;->OoooO(Lcom/ninja/engine/uv;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public OooOO0o(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOO00o;->OooO00o:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/ninja/engine/oOOOoo00;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    sget-object v0, Lcom/ninja/engine/uv;->OooOOoo:Lcom/ninja/engine/uv;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOOOoo00;->OoooO(Lcom/ninja/engine/uv;)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/ninja/engine/oO0Oo00;->OooO0O0()Lcom/ninja/engine/oO0Oo00;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/ninja/engine/oO0Oo00;->OooO00o()Lcom/ninja/engine/oOoOOOoo;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0}, Lcom/ninja/engine/oOoOOOoo;->OooO0O0()Lcom/ninja/engine/oOOOO0OO;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Lcom/ninja/engine/oOOOO0O0;

    .line 33
    .line 34
    invoke-direct {v1, p1}, Lcom/ninja/engine/oOOOO0O0;-><init>(Lcom/ninja/engine/oOOOoo00;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOO0OO;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOOOoo00;->Oooo0o0(Ljava/util/concurrent/Future;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method
