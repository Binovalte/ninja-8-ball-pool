.class public Lcom/ninja/engine/oOO00OOO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOoOOOoo;


# static fields
.field public static final OooO0Oo:I


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oOOOO0OO;

.field public final OooO0O0:Ljava/util/concurrent/Executor;

.field public final OooO0OO:Ljava/util/concurrent/Executor;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    mul-int/lit8 v0, v0, 0x2

    .line 10
    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    sput v0, Lcom/ninja/engine/oOO00OOO;->OooO0Oo:I

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/Ih;

    .line 5
    .line 6
    const/16 v1, 0xa

    .line 7
    .line 8
    invoke-direct {v0, v1}, Lcom/ninja/engine/Ih;-><init>(I)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/ninja/engine/oOOOO0OO;

    .line 12
    .line 13
    sget v2, Lcom/ninja/engine/oOO00OOO;->OooO0Oo:I

    .line 14
    .line 15
    invoke-direct {v1, v2, v0}, Lcom/ninja/engine/oOOOO0OO;-><init>(ILjava/util/concurrent/ThreadFactory;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lcom/ninja/engine/oOO00OOO;->OooO00o:Lcom/ninja/engine/oOOOO0OO;

    .line 19
    .line 20
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/ninja/engine/oOO00OOO;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 25
    .line 26
    new-instance v0, Lcom/ninja/engine/u0;

    .line 27
    .line 28
    invoke-direct {v0}, Lcom/ninja/engine/u0;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/ninja/engine/oOO00OOO;->OooO0OO:Ljava/util/concurrent/Executor;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public OooO00o()Ljava/util/concurrent/Executor;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO00OOO;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0()Lcom/ninja/engine/oOOOO0OO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO00OOO;->OooO00o:Lcom/ninja/engine/oOOOO0OO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO()Ljava/util/concurrent/Executor;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO00OOO;->OooO0OO:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-object v0
.end method
