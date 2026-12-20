.class public abstract Lcom/app/framework/fake/frameworks/VirtualServiceManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Service::",
        "Landroid/os/IInterface;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field private static final GLOBAL_FAILURE_RESET_INTERVAL_MS:J = 0x7530L

.field private static final MIN_SERVICE_CREATION_INTERVAL_MS:J = 0x32L

.field private static final RETRY_TIMEOUT_MS:J = 0x7d0L

.field public static final TAG:Ljava/lang/String; = "VirtualServiceManager"

.field private static final globalServiceFailureCount:Ljava/util/concurrent/atomic/AtomicInteger;

.field private static lastGlobalFailureReset:J


# instance fields
.field private mLastRetryTime:J

.field private mLastServiceCreationTime:J

.field private mService:Landroid/os/IInterface;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TService;"
        }
    .end annotation
.end field

.field private final mServiceCreationFailed:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    sput-object v0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->globalServiceFailureCount:Ljava/util/concurrent/atomic/AtomicInteger;

    const-wide/16 v0, 0x0

    sput-wide v0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->lastGlobalFailureReset:J

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mServiceCreationFailed:Ljava/util/concurrent/atomic/AtomicBoolean;

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mLastRetryTime:J

    iput-wide v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mLastServiceCreationTime:J

    return-void
.end method

.method public static bridge synthetic OooO00o(Lcom/app/framework/fake/frameworks/VirtualServiceManager;Landroid/os/IInterface;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mService:Landroid/os/IInterface;

    return-void
.end method

.method private getTClass()Ljava/lang/Class;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TService;>;"
        }
    .end annotation

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getGenericSuperclass()Ljava/lang/reflect/Type;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/ParameterizedType;

    invoke-interface {v0}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object v0

    const/4 v1, 0x0

    aget-object v0, v0, v1

    check-cast v0, Ljava/lang/Class;

    return-object v0
.end method

.method private markServiceCreationFailed()V
    .locals 2

    iget-object v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mServiceCreationFailed:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mLastRetryTime:J

    return-void
.end method


# virtual methods
.method public clearServiceCache()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mService:Landroid/os/IInterface;

    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getServiceName()Ljava/lang/String;

    return-void
.end method

.method public getService()Landroid/os/IInterface;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TService;"
        }
    .end annotation

    const/4 v0, 0x1

    const-string v1, "$Stub"

    iget-object v2, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mServiceCreationFailed:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-eqz v2, :cond_1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    iget-wide v7, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mLastRetryTime:J

    sub-long/2addr v5, v7

    const-wide/16 v7, 0x7d0

    cmp-long v2, v5, v7

    if-gez v2, :cond_0

    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getServiceName()Ljava/lang/String;

    return-object v4

    :cond_0
    iget-object v2, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mServiceCreationFailed:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_1
    iget-object v2, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mService:Landroid/os/IInterface;

    if-eqz v2, :cond_2

    invoke-interface {v2}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v2

    invoke-interface {v2}, Landroid/os/IBinder;->pingBinder()Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mService:Landroid/os/IInterface;

    invoke-interface {v2}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v2

    invoke-interface {v2}, Landroid/os/IBinder;->isBinderAlive()Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mService:Landroid/os/IInterface;

    return-object v0

    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    iget-wide v7, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mLastServiceCreationTime:J

    sub-long v7, v5, v7

    const-wide/16 v9, 0x32

    cmp-long v2, v7, v9

    if-gez v2, :cond_3

    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getServiceName()Ljava/lang/String;

    iget-object v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mService:Landroid/os/IInterface;

    return-object v0

    :cond_3
    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v2

    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getServiceName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2, v7}, Lcom/app/framework/BlackBoxCore;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v2

    if-nez v2, :cond_4

    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getServiceName()Ljava/lang/String;

    invoke-direct {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->markServiceCreationFailed()V

    return-object v4

    :cond_4
    invoke-interface {v2}, Landroid/os/IBinder;->isBinderAlive()Z

    move-result v7

    if-nez v7, :cond_5

    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getServiceName()Ljava/lang/String;

    invoke-direct {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->markServiceCreationFailed()V

    return-object v4

    :cond_5
    invoke-direct {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getTClass()Ljava/lang/Class;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/app/framework/utils/Reflector;->on(Ljava/lang/String;)Lcom/app/framework/utils/Reflector;

    move-result-object v1

    const-string v7, "asInterface"

    new-array v8, v0, [Ljava/lang/Class;

    const-class v9, Landroid/os/IBinder;

    aput-object v9, v8, v3

    invoke-virtual {v1, v7, v8}, Lcom/app/framework/utils/Reflector;->method(Ljava/lang/String;[Ljava/lang/Class;)Lcom/app/framework/utils/Reflector;

    move-result-object v1

    new-array v0, v0, [Ljava/lang/Object;

    aput-object v2, v0, v3

    invoke-virtual {v1, v0}, Lcom/app/framework/utils/Reflector;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/IInterface;

    iput-object v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mService:Landroid/os/IInterface;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_7

    :try_start_1
    invoke-interface {v0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-interface {v0}, Landroid/os/IBinder;->isBinderAlive()Z

    move-result v0

    if-nez v0, :cond_6

    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getServiceName()Ljava/lang/String;

    iput-object v4, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mService:Landroid/os/IInterface;

    invoke-direct {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->markServiceCreationFailed()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-object v4

    :cond_6
    :try_start_2
    iget-object v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mService:Landroid/os/IInterface;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-interface {v0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v1

    new-instance v2, Lcom/app/framework/fake/frameworks/VirtualServiceManager$1;

    invoke-direct {v2, p0, v0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager$1;-><init>(Lcom/app/framework/fake/frameworks/VirtualServiceManager;Landroid/os/IInterface;)V

    invoke-interface {v1, v2, v3}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_0

    :catch_0
    :try_start_4
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getServiceName()Ljava/lang/String;

    :goto_0
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getServiceName()Ljava/lang/String;

    iget-object v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mServiceCreationFailed:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iput-wide v5, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mLastServiceCreationTime:J

    goto :goto_1

    :catch_1
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getServiceName()Ljava/lang/String;

    iput-object v4, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mService:Landroid/os/IInterface;

    invoke-direct {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->markServiceCreationFailed()V

    return-object v4

    :cond_7
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getServiceName()Ljava/lang/String;

    invoke-direct {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->markServiceCreationFailed()V

    :goto_1
    iget-object v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mService:Landroid/os/IInterface;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    return-object v0

    :catchall_0
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getServiceName()Ljava/lang/String;

    invoke-direct {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->markServiceCreationFailed()V

    return-object v4
.end method

.method public abstract getServiceName()Ljava/lang/String;
.end method

.method public isServiceHealthy()Z
    .locals 2

    iget-object v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mService:Landroid/os/IInterface;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    :try_start_0
    invoke-interface {v0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-interface {v0}, Landroid/os/IBinder;->pingBinder()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->mService:Landroid/os/IInterface;

    invoke-interface {v0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-interface {v0}, Landroid/os/IBinder;->isBinderAlive()Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    :cond_1
    return v1

    :catch_0
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getServiceName()Ljava/lang/String;

    return v1
.end method
