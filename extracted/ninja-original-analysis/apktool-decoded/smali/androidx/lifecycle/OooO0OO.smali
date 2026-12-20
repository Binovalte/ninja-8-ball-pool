.class public abstract Landroidx/lifecycle/OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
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


# instance fields
.field public final OooO00o:Ljava/util/concurrent/Executor;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooO0O0:Landroidx/lifecycle/LiveData;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/LiveData<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooO0OO:Landroidx/lifecycle/LiveData;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/LiveData<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooO0Oo:Ljava/util/concurrent/atomic/AtomicBoolean;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooO0o:Ljava/lang/Runnable;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public final OooO0o0:Ljava/util/concurrent/atomic/AtomicBoolean;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooO0oO:Ljava/lang/Runnable;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2
    .annotation build Lcom/ninja/engine/oooOooOo;
    .end annotation

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Landroidx/lifecycle/OooO0OO;-><init>(Ljava/util/concurrent/Executor;ILcom/ninja/engine/oOO000oo;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Executor;)V
    .locals 1
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oooOooOo;
    .end annotation

    .line 2
    const-string v0, "executor"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/lifecycle/OooO0OO;->OooO00o:Ljava/util/concurrent/Executor;

    new-instance p1, Landroidx/lifecycle/OooO0OO$OooO00o;

    invoke-direct {p1, p0}, Landroidx/lifecycle/OooO0OO$OooO00o;-><init>(Landroidx/lifecycle/OooO0OO;)V

    iput-object p1, p0, Landroidx/lifecycle/OooO0OO;->OooO0O0:Landroidx/lifecycle/LiveData;

    iput-object p1, p0, Landroidx/lifecycle/OooO0OO;->OooO0OO:Landroidx/lifecycle/LiveData;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Landroidx/lifecycle/OooO0OO;->OooO0Oo:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Landroidx/lifecycle/OooO0OO;->OooO0o0:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance p1, Lcom/ninja/engine/oO0OooOO;

    invoke-direct {p1, p0}, Lcom/ninja/engine/oO0OooOO;-><init>(Landroidx/lifecycle/OooO0OO;)V

    iput-object p1, p0, Landroidx/lifecycle/OooO0OO;->OooO0o:Ljava/lang/Runnable;

    new-instance p1, Lcom/ninja/engine/oO0OoOo0;

    invoke-direct {p1, p0}, Lcom/ninja/engine/oO0OoOo0;-><init>(Landroidx/lifecycle/OooO0OO;)V

    iput-object p1, p0, Landroidx/lifecycle/OooO0OO;->OooO0oO:Ljava/lang/Runnable;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/concurrent/Executor;ILcom/ninja/engine/oOO000oo;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 3
    invoke-static {}, Lcom/ninja/engine/o00oo0Oo;->OooO0oO()Ljava/util/concurrent/Executor;

    move-result-object p1

    const-string p2, "getIOThreadExecutor()"

    invoke-static {p1, p2}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    invoke-direct {p0, p1}, Landroidx/lifecycle/OooO0OO;-><init>(Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public static synthetic OooO()V
    .locals 0
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic OooO00o(Landroidx/lifecycle/OooO0OO;)V
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/OooO0OO;->OooOO0o(Landroidx/lifecycle/OooO0OO;)V

    return-void
.end method

.method public static synthetic OooO0O0(Landroidx/lifecycle/OooO0OO;)V
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/OooO0OO;->OooOO0O(Landroidx/lifecycle/OooO0OO;)V

    return-void
.end method

.method public static synthetic OooO0oO()V
    .locals 0
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    return-void
.end method

.method public static final OooOO0O(Landroidx/lifecycle/OooO0OO;)V
    .locals 4

    .line 1
    const-string v0, "this$0"

    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroidx/lifecycle/OooO0OO;->OooO0oo()Landroidx/lifecycle/LiveData;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/lifecycle/LiveData;->OooO0oo()Z

    move-result v0

    iget-object v1, p0, Landroidx/lifecycle/OooO0OO;->OooO0Oo:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v1

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/lifecycle/OooO0OO;->OooO00o:Ljava/util/concurrent/Executor;

    iget-object p0, p0, Landroidx/lifecycle/OooO0OO;->OooO0o:Ljava/lang/Runnable;

    invoke-interface {v0, p0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method

.method public static final OooOO0o(Landroidx/lifecycle/OooO0OO;)V
    .locals 5

    .line 1
    const-string v0, "this$0"

    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Landroidx/lifecycle/OooO0OO;->OooO0o0:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_3

    const/4 v0, 0x0

    const/4 v3, 0x0

    :goto_0
    :try_start_0
    iget-object v4, p0, Landroidx/lifecycle/OooO0OO;->OooO0Oo:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v4, v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual {p0}, Landroidx/lifecycle/OooO0OO;->OooO0OO()Ljava/lang/Object;

    move-result-object v0

    const/4 v3, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    if-eqz v3, :cond_2

    invoke-virtual {p0}, Landroidx/lifecycle/OooO0OO;->OooO0oo()Landroidx/lifecycle/LiveData;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroidx/lifecycle/LiveData;->OooOOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    iget-object v0, p0, Landroidx/lifecycle/OooO0OO;->OooO0o0:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    move v1, v3

    goto :goto_2

    :goto_1
    iget-object p0, p0, Landroidx/lifecycle/OooO0OO;->OooO0o0:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    throw v0

    :cond_3
    :goto_2
    if-eqz v1, :cond_4

    iget-object v0, p0, Landroidx/lifecycle/OooO0OO;->OooO0Oo:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    :cond_4
    return-void
.end method


# virtual methods
.method public abstract OooO0OO()Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/fK;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation
.end method

.method public final OooO0Oo()Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooO0OO;->OooO0o0:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-object v0
.end method

.method public final OooO0o()Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooO0OO;->OooO0Oo:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-object v0
.end method

.method public final OooO0o0()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooO0OO;->OooO00o:Ljava/util/concurrent/Executor;

    return-object v0
.end method

.method public OooO0oo()Landroidx/lifecycle/LiveData;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/LiveData<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooO0OO;->OooO0OO:Landroidx/lifecycle/LiveData;

    return-object v0
.end method

.method public OooOO0()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/ninja/engine/o00oo0Oo;->OooO0oo()Lcom/ninja/engine/o00oo0Oo;

    move-result-object v0

    iget-object v1, p0, Landroidx/lifecycle/OooO0OO;->OooO0oO:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/Yx;->OooO0O0(Ljava/lang/Runnable;)V

    return-void
.end method
