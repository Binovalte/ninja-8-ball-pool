.class public final Landroidx/recyclerview/widget/OooO0OO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooO0OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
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
.field public static final OooO0Oo:Ljava/lang/Object;

.field public static OooO0o0:Ljava/util/concurrent/Executor;


# instance fields
.field public OooO00o:Ljava/util/concurrent/Executor;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0O0:Ljava/util/concurrent/Executor;

.field public final OooO0OO:Landroidx/recyclerview/widget/OooO$OooO0o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/recyclerview/widget/OooO$OooO0o<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroidx/recyclerview/widget/OooO0OO$OooO00o;->OooO0Oo:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroidx/recyclerview/widget/OooO$OooO0o;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/OooO$OooO0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/OooO$OooO0o<",
            "TT;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/recyclerview/widget/OooO0OO$OooO00o;->OooO0OO:Landroidx/recyclerview/widget/OooO$OooO0o;

    return-void
.end method


# virtual methods
.method public OooO00o()Landroidx/recyclerview/widget/OooO0OO;
    .locals 4
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/recyclerview/widget/OooO0OO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0OO$OooO00o;->OooO0O0:Ljava/util/concurrent/Executor;

    if-nez v0, :cond_1

    sget-object v0, Landroidx/recyclerview/widget/OooO0OO$OooO00o;->OooO0Oo:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v1, Landroidx/recyclerview/widget/OooO0OO$OooO00o;->OooO0o0:Ljava/util/concurrent/Executor;

    if-nez v1, :cond_0

    const/4 v1, 0x2

    invoke-static {v1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    move-result-object v1

    sput-object v1, Landroidx/recyclerview/widget/OooO0OO$OooO00o;->OooO0o0:Ljava/util/concurrent/Executor;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v0, Landroidx/recyclerview/widget/OooO0OO$OooO00o;->OooO0o0:Ljava/util/concurrent/Executor;

    iput-object v0, p0, Landroidx/recyclerview/widget/OooO0OO$OooO00o;->OooO0O0:Ljava/util/concurrent/Executor;

    goto :goto_2

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1

    :cond_1
    :goto_2
    new-instance v0, Landroidx/recyclerview/widget/OooO0OO;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooO0OO$OooO00o;->OooO00o:Ljava/util/concurrent/Executor;

    iget-object v2, p0, Landroidx/recyclerview/widget/OooO0OO$OooO00o;->OooO0O0:Ljava/util/concurrent/Executor;

    iget-object v3, p0, Landroidx/recyclerview/widget/OooO0OO$OooO00o;->OooO0OO:Landroidx/recyclerview/widget/OooO$OooO0o;

    invoke-direct {v0, v1, v2, v3}, Landroidx/recyclerview/widget/OooO0OO;-><init>(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroidx/recyclerview/widget/OooO$OooO0o;)V

    return-object v0
.end method

.method public OooO0O0(Ljava/util/concurrent/Executor;)Landroidx/recyclerview/widget/OooO0OO$OooO00o;
    .locals 0
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Landroidx/recyclerview/widget/OooO0OO$OooO00o<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/recyclerview/widget/OooO0OO$OooO00o;->OooO0O0:Ljava/util/concurrent/Executor;

    return-object p0
.end method

.method public OooO0OO(Ljava/util/concurrent/Executor;)Landroidx/recyclerview/widget/OooO0OO$OooO00o;
    .locals 0
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Landroidx/recyclerview/widget/OooO0OO$OooO00o<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/recyclerview/widget/OooO0OO$OooO00o;->OooO00o:Ljava/util/concurrent/Executor;

    return-object p0
.end method
