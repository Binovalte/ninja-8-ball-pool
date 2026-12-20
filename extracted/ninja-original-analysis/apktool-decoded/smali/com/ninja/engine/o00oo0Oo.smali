.class public Lcom/ninja/engine/o00oo0Oo;
.super Lcom/ninja/engine/Yx;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# static fields
.field public static volatile OooO0OO:Lcom/ninja/engine/o00oo0Oo;

.field public static final OooO0Oo:Ljava/util/concurrent/Executor;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public static final OooO0o0:Ljava/util/concurrent/Executor;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# instance fields
.field public OooO00o:Lcom/ninja/engine/Yx;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/Yx;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o00oo0O0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/o00oo0O0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/o00oo0Oo;->OooO0Oo:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    new-instance v0, Lcom/ninja/engine/o00oo0O;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/ninja/engine/o00oo0O;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/ninja/engine/o00oo0Oo;->OooO0o0:Ljava/util/concurrent/Executor;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Yx;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/oOO00ooO;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/ninja/engine/oOO00ooO;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/o00oo0Oo;->OooO0O0:Lcom/ninja/engine/Yx;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/ninja/engine/o00oo0Oo;->OooO00o:Lcom/ninja/engine/Yx;

    .line 12
    .line 13
    return-void
.end method

.method public static OooO()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/o00oo0Oo;->OooO0Oo:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic OooO0o(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o00oo0Oo;->OooOO0O(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static synthetic OooO0o0(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o00oo0Oo;->OooOO0(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static OooO0oO()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/o00oo0Oo;->OooO0o0:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-object v0
.end method

.method public static OooO0oo()Lcom/ninja/engine/o00oo0Oo;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/o00oo0Oo;->OooO0OO:Lcom/ninja/engine/o00oo0Oo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/ninja/engine/o00oo0Oo;->OooO0OO:Lcom/ninja/engine/o00oo0Oo;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    const-class v0, Lcom/ninja/engine/o00oo0Oo;

    .line 9
    .line 10
    monitor-enter v0

    .line 11
    :try_start_0
    sget-object v1, Lcom/ninja/engine/o00oo0Oo;->OooO0OO:Lcom/ninja/engine/o00oo0Oo;

    .line 12
    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    new-instance v1, Lcom/ninja/engine/o00oo0Oo;

    .line 16
    .line 17
    invoke-direct {v1}, Lcom/ninja/engine/o00oo0Oo;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v1, Lcom/ninja/engine/o00oo0Oo;->OooO0OO:Lcom/ninja/engine/o00oo0Oo;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    sget-object v0, Lcom/ninja/engine/o00oo0Oo;->OooO0OO:Lcom/ninja/engine/o00oo0Oo;

    .line 27
    .line 28
    return-object v0

    .line 29
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    throw v1
.end method

.method public static synthetic OooOO0(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/ninja/engine/o00oo0Oo;->OooO0oo()Lcom/ninja/engine/o00oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o00oo0Oo;->OooO0Oo(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic OooOO0O(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/ninja/engine/o00oo0Oo;->OooO0oo()Lcom/ninja/engine/o00oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o00oo0Oo;->OooO00o(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00oo0Oo;->OooO00o:Lcom/ninja/engine/Yx;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Yx;->OooO00o(Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00oo0Oo;->OooO00o:Lcom/ninja/engine/Yx;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Yx;->OooO0OO()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0Oo(Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00oo0Oo;->OooO00o:Lcom/ninja/engine/Yx;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Yx;->OooO0Oo(Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOO0o(Lcom/ninja/engine/Yx;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Yx;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/o00oo0Oo;->OooO0O0:Lcom/ninja/engine/Yx;

    .line 4
    .line 5
    :cond_0
    iput-object p1, p0, Lcom/ninja/engine/o00oo0Oo;->OooO00o:Lcom/ninja/engine/Yx;

    .line 6
    .line 7
    return-void
.end method
