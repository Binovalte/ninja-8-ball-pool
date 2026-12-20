.class public abstract Landroidx/lifecycle/LiveData;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/LiveData$OooO0OO;,
        Landroidx/lifecycle/LiveData$LifecycleBoundObserver;,
        Landroidx/lifecycle/LiveData$OooO0O0;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final OooOO0O:I = -0x1

.field public static final OooOO0o:Ljava/lang/Object;


# instance fields
.field public OooO:Z

.field public final OooO00o:Ljava/lang/Object;

.field public OooO0O0:Lcom/ninja/engine/bo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/bo<",
            "Lcom/ninja/engine/xb<",
            "-TT;>;",
            "Landroidx/lifecycle/LiveData<",
            "TT;>.OooO0OO;>;"
        }
    .end annotation
.end field

.field public OooO0OO:I

.field public OooO0Oo:Z

.field public volatile OooO0o:Ljava/lang/Object;

.field public volatile OooO0o0:Ljava/lang/Object;

.field public OooO0oO:I

.field public OooO0oo:Z

.field public final OooOO0:Ljava/lang/Runnable;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroidx/lifecycle/LiveData;->OooOO0o:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Landroidx/lifecycle/LiveData;->OooO00o:Ljava/lang/Object;

    new-instance v0, Lcom/ninja/engine/bo;

    invoke-direct {v0}, Lcom/ninja/engine/bo;-><init>()V

    iput-object v0, p0, Landroidx/lifecycle/LiveData;->OooO0O0:Lcom/ninja/engine/bo;

    const/4 v0, 0x0

    iput v0, p0, Landroidx/lifecycle/LiveData;->OooO0OO:I

    sget-object v0, Landroidx/lifecycle/LiveData;->OooOO0o:Ljava/lang/Object;

    iput-object v0, p0, Landroidx/lifecycle/LiveData;->OooO0o:Ljava/lang/Object;

    new-instance v1, Landroidx/lifecycle/LiveData$OooO00o;

    invoke-direct {v1, p0}, Landroidx/lifecycle/LiveData$OooO00o;-><init>(Landroidx/lifecycle/LiveData;)V

    iput-object v1, p0, Landroidx/lifecycle/LiveData;->OooOO0:Ljava/lang/Runnable;

    iput-object v0, p0, Landroidx/lifecycle/LiveData;->OooO0o0:Ljava/lang/Object;

    const/4 v0, -0x1

    iput v0, p0, Landroidx/lifecycle/LiveData;->OooO0oO:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Landroidx/lifecycle/LiveData;->OooO00o:Ljava/lang/Object;

    new-instance v0, Lcom/ninja/engine/bo;

    invoke-direct {v0}, Lcom/ninja/engine/bo;-><init>()V

    iput-object v0, p0, Landroidx/lifecycle/LiveData;->OooO0O0:Lcom/ninja/engine/bo;

    const/4 v0, 0x0

    iput v0, p0, Landroidx/lifecycle/LiveData;->OooO0OO:I

    sget-object v1, Landroidx/lifecycle/LiveData;->OooOO0o:Ljava/lang/Object;

    iput-object v1, p0, Landroidx/lifecycle/LiveData;->OooO0o:Ljava/lang/Object;

    new-instance v1, Landroidx/lifecycle/LiveData$OooO00o;

    invoke-direct {v1, p0}, Landroidx/lifecycle/LiveData$OooO00o;-><init>(Landroidx/lifecycle/LiveData;)V

    iput-object v1, p0, Landroidx/lifecycle/LiveData;->OooOO0:Ljava/lang/Runnable;

    iput-object p1, p0, Landroidx/lifecycle/LiveData;->OooO0o0:Ljava/lang/Object;

    iput v0, p0, Landroidx/lifecycle/LiveData;->OooO0oO:I

    return-void
.end method

.method public static OooO0O0(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/ninja/engine/o00oo0Oo;->OooO0oo()Lcom/ninja/engine/o00oo0Oo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/o00oo0Oo;->OooO0OO()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Cannot invoke "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " on a background thread"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public OooO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/LiveData;->OooO0O0:Lcom/ninja/engine/bo;

    invoke-virtual {v0}, Lcom/ninja/engine/bo;->size()I

    move-result v0

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooO0OO(I)V
    .locals 4
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget v0, p0, Landroidx/lifecycle/LiveData;->OooO0OO:I

    add-int/2addr p1, v0

    iput p1, p0, Landroidx/lifecycle/LiveData;->OooO0OO:I

    iget-boolean p1, p0, Landroidx/lifecycle/LiveData;->OooO0Oo:Z

    if-eqz p1, :cond_0

    return-void

    :cond_0
    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/lifecycle/LiveData;->OooO0Oo:Z

    :goto_0
    const/4 v1, 0x0

    :try_start_0
    iget v2, p0, Landroidx/lifecycle/LiveData;->OooO0OO:I

    if-eq v0, v2, :cond_5

    if-nez v0, :cond_1

    if-lez v2, :cond_1

    const/4 v3, 0x1

    goto :goto_1

    :cond_1
    const/4 v3, 0x0

    :goto_1
    if-lez v0, :cond_2

    if-nez v2, :cond_2

    const/4 v0, 0x1

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    if-eqz v3, :cond_3

    invoke-virtual {p0}, Landroidx/lifecycle/LiveData;->OooOOO0()V

    goto :goto_3

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_3
    if-eqz v0, :cond_4

    invoke-virtual {p0}, Landroidx/lifecycle/LiveData;->OooOOO()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_4
    :goto_3
    move v0, v2

    goto :goto_0

    :cond_5
    iput-boolean v1, p0, Landroidx/lifecycle/LiveData;->OooO0Oo:Z

    return-void

    :goto_4
    iput-boolean v1, p0, Landroidx/lifecycle/LiveData;->OooO0Oo:Z

    throw p1
.end method

.method public final OooO0Oo(Landroidx/lifecycle/LiveData$OooO0OO;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/LiveData<",
            "TT;>.OooO0OO;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p1, Landroidx/lifecycle/LiveData$OooO0OO;->OooOo00:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p1}, Landroidx/lifecycle/LiveData$OooO0OO;->OooO0oo()Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/lifecycle/LiveData$OooO0OO;->OooO0o0(Z)V

    return-void

    :cond_1
    iget v0, p1, Landroidx/lifecycle/LiveData$OooO0OO;->OooOo0:I

    iget v1, p0, Landroidx/lifecycle/LiveData;->OooO0oO:I

    if-lt v0, v1, :cond_2

    return-void

    :cond_2
    iput v1, p1, Landroidx/lifecycle/LiveData$OooO0OO;->OooOo0:I

    iget-object p1, p1, Landroidx/lifecycle/LiveData$OooO0OO;->OooOOoo:Lcom/ninja/engine/xb;

    iget-object v0, p0, Landroidx/lifecycle/LiveData;->OooO0o0:Ljava/lang/Object;

    invoke-interface {p1, v0}, Lcom/ninja/engine/xb;->OooO0O0(Ljava/lang/Object;)V

    return-void
.end method

.method public OooO0o()Ljava/lang/Object;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/LiveData;->OooO0o0:Ljava/lang/Object;

    sget-object v1, Landroidx/lifecycle/LiveData;->OooOO0o:Ljava/lang/Object;

    if-eq v0, v1, :cond_0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public OooO0o0(Landroidx/lifecycle/LiveData$OooO0OO;)V
    .locals 3
    .param p1    # Landroidx/lifecycle/LiveData$OooO0OO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/LiveData<",
            "TT;>.OooO0OO;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Landroidx/lifecycle/LiveData;->OooO0oo:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iput-boolean v1, p0, Landroidx/lifecycle/LiveData;->OooO:Z

    return-void

    :cond_0
    iput-boolean v1, p0, Landroidx/lifecycle/LiveData;->OooO0oo:Z

    :cond_1
    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/lifecycle/LiveData;->OooO:Z

    if-eqz p1, :cond_2

    invoke-virtual {p0, p1}, Landroidx/lifecycle/LiveData;->OooO0Oo(Landroidx/lifecycle/LiveData$OooO0OO;)V

    const/4 p1, 0x0

    goto :goto_0

    :cond_2
    iget-object v1, p0, Landroidx/lifecycle/LiveData;->OooO0O0:Lcom/ninja/engine/bo;

    invoke-virtual {v1}, Lcom/ninja/engine/bo;->OooO0Oo()Lcom/ninja/engine/bo$OooO0Oo;

    move-result-object v1

    :cond_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/lifecycle/LiveData$OooO0OO;

    invoke-virtual {p0, v2}, Landroidx/lifecycle/LiveData;->OooO0Oo(Landroidx/lifecycle/LiveData$OooO0OO;)V

    iget-boolean v2, p0, Landroidx/lifecycle/LiveData;->OooO:Z

    if-eqz v2, :cond_3

    :cond_4
    :goto_0
    iget-boolean v1, p0, Landroidx/lifecycle/LiveData;->OooO:Z

    if-nez v1, :cond_1

    iput-boolean v0, p0, Landroidx/lifecycle/LiveData;->OooO0oo:Z

    return-void
.end method

.method public OooO0oO()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/lifecycle/LiveData;->OooO0oO:I

    return v0
.end method

.method public OooO0oo()Z
    .locals 1

    .line 1
    iget v0, p0, Landroidx/lifecycle/LiveData;->OooO0OO:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooOO0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/LiveData;->OooO0o0:Ljava/lang/Object;

    sget-object v1, Landroidx/lifecycle/LiveData;->OooOO0o:Ljava/lang/Object;

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooOO0O(Lcom/ninja/engine/O0O000O;Lcom/ninja/engine/xb;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/xb;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/O0O000O;",
            "Lcom/ninja/engine/xb<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "observe"

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/lifecycle/LiveData;->OooO0O0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/ninja/engine/O0O000O;->OooO00o()Landroidx/lifecycle/OooO0oo;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/lifecycle/OooO0oo;->OooO0O0()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOOoo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 15
    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance v0, Landroidx/lifecycle/LiveData$LifecycleBoundObserver;

    .line 20
    .line 21
    invoke-direct {v0, p0, p1, p2}, Landroidx/lifecycle/LiveData$LifecycleBoundObserver;-><init>(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/O0O000O;Lcom/ninja/engine/xb;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Landroidx/lifecycle/LiveData;->OooO0O0:Lcom/ninja/engine/bo;

    .line 25
    .line 26
    invoke-virtual {v1, p2, v0}, Lcom/ninja/engine/bo;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    check-cast p2, Landroidx/lifecycle/LiveData$OooO0OO;

    .line 31
    .line 32
    if-eqz p2, :cond_2

    .line 33
    .line 34
    invoke-virtual {p2, p1}, Landroidx/lifecycle/LiveData$OooO0OO;->OooO0oO(Lcom/ninja/engine/O0O000O;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 42
    .line 43
    const-string p2, "Cannot add the same observer with different lifecycles"

    .line 44
    .line 45
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p1

    .line 49
    :cond_2
    :goto_0
    if-eqz p2, :cond_3

    .line 50
    .line 51
    return-void

    .line 52
    :cond_3
    invoke-interface {p1}, Lcom/ninja/engine/O0O000O;->OooO00o()Landroidx/lifecycle/OooO0oo;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1, v0}, Landroidx/lifecycle/OooO0oo;->OooO00o(Lcom/ninja/engine/o0o0000O;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public OooOO0o(Lcom/ninja/engine/xb;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/xb;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/xb<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "observeForever"

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/lifecycle/LiveData;->OooO0O0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroidx/lifecycle/LiveData$OooO0O0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Landroidx/lifecycle/LiveData$OooO0O0;-><init>(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/xb;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Landroidx/lifecycle/LiveData;->OooO0O0:Lcom/ninja/engine/bo;

    .line 12
    .line 13
    invoke-virtual {v1, p1, v0}, Lcom/ninja/engine/bo;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Landroidx/lifecycle/LiveData$OooO0OO;

    .line 18
    .line 19
    instance-of v1, p1, Landroidx/lifecycle/LiveData$LifecycleBoundObserver;

    .line 20
    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    const/4 p1, 0x1

    .line 27
    invoke-virtual {v0, p1}, Landroidx/lifecycle/LiveData$OooO0OO;->OooO0o0(Z)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 32
    .line 33
    const-string v0, "Cannot add the same observer with different lifecycles"

    .line 34
    .line 35
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p1
.end method

.method public OooOOO()V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOOO0()V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOOOO(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/LiveData;->OooO00o:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Landroidx/lifecycle/LiveData;->OooO0o:Ljava/lang/Object;

    sget-object v2, Landroidx/lifecycle/LiveData;->OooOO0o:Ljava/lang/Object;

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iput-object p1, p0, Landroidx/lifecycle/LiveData;->OooO0o:Ljava/lang/Object;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v1, :cond_1

    return-void

    :cond_1
    invoke-static {}, Lcom/ninja/engine/o00oo0Oo;->OooO0oo()Lcom/ninja/engine/o00oo0Oo;

    move-result-object p1

    iget-object v0, p0, Landroidx/lifecycle/LiveData;->OooOO0:Ljava/lang/Runnable;

    invoke-virtual {p1, v0}, Lcom/ninja/engine/o00oo0Oo;->OooO0Oo(Ljava/lang/Runnable;)V

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public OooOOOo(Lcom/ninja/engine/xb;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/xb;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/xb<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "removeObserver"

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/lifecycle/LiveData;->OooO0O0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/lifecycle/LiveData;->OooO0O0:Lcom/ninja/engine/bo;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/ninja/engine/bo;->OooO0oo(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroidx/lifecycle/LiveData$OooO0OO;

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p1}, Landroidx/lifecycle/LiveData$OooO0OO;->OooO0o()V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0}, Landroidx/lifecycle/LiveData$OooO0OO;->OooO0o0(Z)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public OooOOo(Ljava/lang/Object;)V
    .locals 1
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "setValue"

    invoke-static {v0}, Landroidx/lifecycle/LiveData;->OooO0O0(Ljava/lang/String;)V

    iget v0, p0, Landroidx/lifecycle/LiveData;->OooO0oO:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Landroidx/lifecycle/LiveData;->OooO0oO:I

    iput-object p1, p0, Landroidx/lifecycle/LiveData;->OooO0o0:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroidx/lifecycle/LiveData;->OooO0o0(Landroidx/lifecycle/LiveData$OooO0OO;)V

    return-void
.end method

.method public OooOOo0(Lcom/ninja/engine/O0O000O;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const-string v0, "removeObservers"

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/lifecycle/LiveData;->OooO0O0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/lifecycle/LiveData;->OooO0O0:Lcom/ninja/engine/bo;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/bo;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/util/Map$Entry;

    .line 23
    .line 24
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Landroidx/lifecycle/LiveData$OooO0OO;

    .line 29
    .line 30
    invoke-virtual {v2, p1}, Landroidx/lifecycle/LiveData$OooO0OO;->OooO0oO(Lcom/ninja/engine/O0O000O;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lcom/ninja/engine/xb;

    .line 41
    .line 42
    invoke-virtual {p0, v1}, Landroidx/lifecycle/LiveData;->OooOOOo(Lcom/ninja/engine/xb;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return-void
.end method
