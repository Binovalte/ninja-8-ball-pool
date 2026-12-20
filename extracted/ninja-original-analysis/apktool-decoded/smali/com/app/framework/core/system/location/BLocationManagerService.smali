.class public Lcom/app/framework/core/system/location/BLocationManagerService;
.super Lcom/app/framework/core/system/location/IBLocationManagerService$Stub;
.source "SourceFile"

# interfaces
.implements Lcom/app/framework/core/system/ISystemService;


# static fields
.field public static final TAG:Ljava/lang/String; = "BLocationManagerService"

.field private static final sService:Lcom/app/framework/core/system/location/BLocationManagerService;


# instance fields
.field private final mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

.field private final mLocationConfigs:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/app/framework/entity/location/BLocationConfig;",
            ">;>;"
        }
    .end annotation
.end field

.field private final mLocationListeners:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroid/os/IBinder;",
            "Lcom/app/framework/core/system/location/LocationRecord;",
            ">;"
        }
    .end annotation
.end field

.field private final mThreadPool:Ljava/util/concurrent/Executor;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/app/framework/core/system/location/BLocationManagerService;

    invoke-direct {v0}, Lcom/app/framework/core/system/location/BLocationManagerService;-><init>()V

    sput-object v0, Lcom/app/framework/core/system/location/BLocationManagerService;->sService:Lcom/app/framework/core/system/location/BLocationManagerService;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/app/framework/core/system/location/IBLocationManagerService$Stub;-><init>()V

    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    new-instance v0, Lcom/app/framework/entity/location/BLocationConfig;

    invoke-direct {v0}, Lcom/app/framework/entity/location/BLocationConfig;-><init>()V

    iput-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationListeners:Ljava/util/Map;

    invoke-static {}, Ljava/util/concurrent/Executors;->newCachedThreadPool()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    iput-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mThreadPool:Ljava/util/concurrent/Executor;

    return-void
.end method

.method public static synthetic OooO0OO(Landroid/os/IInterface;Lcom/app/framework/entity/location/BLocation;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/app/framework/core/system/location/BLocationManagerService;->lambda$addTask$0(Landroid/os/IInterface;Lcom/app/framework/entity/location/BLocation;)V

    return-void
.end method

.method public static synthetic OooO0Oo(Lcom/app/framework/core/system/location/BLocationManagerService;Landroid/os/IBinder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/app/framework/core/system/location/BLocationManagerService;->lambda$addTask$1(Landroid/os/IBinder;)V

    return-void
.end method

.method public static bridge synthetic OooO0o0(Lcom/app/framework/core/system/location/BLocationManagerService;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationListeners:Ljava/util/Map;

    return-object p0
.end method

.method private addTask(Landroid/os/IBinder;)V
    .locals 2

    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mThreadPool:Ljava/util/concurrent/Executor;

    new-instance v1, Lcom/ninja/engine/o0O0o00;

    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/o0O0o00;-><init>(Lcom/app/framework/core/system/location/BLocationManagerService;Landroid/os/IBinder;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static get()Lcom/app/framework/core/system/location/BLocationManagerService;
    .locals 1

    sget-object v0, Lcom/app/framework/core/system/location/BLocationManagerService;->sService:Lcom/app/framework/core/system/location/BLocationManagerService;

    return-object v0
.end method

.method private getOrCreateConfig(ILjava/lang/String;)Lcom/app/framework/entity/location/BLocationConfig;
    .locals 3

    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/HashMap;

    if-nez v1, :cond_0

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iget-object v2, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    invoke-virtual {v2, p1, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {v1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/app/framework/entity/location/BLocationConfig;

    if-nez p1, :cond_1

    new-instance p1, Lcom/app/framework/entity/location/BLocationConfig;

    invoke-direct {p1}, Lcom/app/framework/entity/location/BLocationConfig;-><init>()V

    const/4 v2, 0x0

    iput v2, p1, Lcom/app/framework/entity/location/BLocationConfig;->pattern:I

    invoke-virtual {v1, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    monitor-exit v0

    return-object p1

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method private static lambda$addTask$0(Landroid/os/IInterface;Lcom/app/framework/entity/location/BLocation;)V
    .locals 2

    const-class v0, Lcom/ninja/engine/o0OoooO0;

    const/4 v1, 0x0

    invoke-static {v0, p0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/o0OoooO0;

    invoke-virtual {p1}, Lcom/app/framework/entity/location/BLocation;->convert2SystemLocation()Landroid/location/Location;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/ninja/engine/o0OoooO0;->onLocationChanged(Landroid/location/Location;)Ljava/lang/Void;

    return-void
.end method

.method private lambda$addTask$1(Landroid/os/IBinder;)V
    .locals 11

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const/4 v2, 0x0

    move-object v3, v2

    :goto_0
    invoke-interface {p1}, Landroid/os/IBinder;->pingBinder()Z

    move-result v4

    if-eqz v4, :cond_3

    const-class v4, Lcom/ninja/engine/oOooo0O0;

    const/4 v5, 0x0

    invoke-static {v4, v2, v5}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ninja/engine/oOooo0O0;

    invoke-interface {v4, p1}, Lcom/ninja/engine/oOooo0O0;->asInterface(Landroid/os/IBinder;)Landroid/os/IInterface;

    move-result-object v4

    iget-object v5, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationListeners:Ljava/util/Map;

    invoke-interface {v5, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/app/framework/core/system/location/LocationRecord;

    if-nez v5, :cond_0

    goto :goto_0

    :cond_0
    iget v6, v5, Lcom/app/framework/core/system/location/LocationRecord;->userId:I

    iget-object v5, v5, Lcom/app/framework/core/system/location/LocationRecord;->packageName:Ljava/lang/String;

    invoke-virtual {p0, v6, v5}, Lcom/app/framework/core/system/location/BLocationManagerService;->getLocation(ILjava/lang/String;)Lcom/app/framework/entity/location/BLocation;

    move-result-object v5

    if-nez v5, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v5, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    sub-long/2addr v6, v0

    const-wide/16 v8, 0xbb8

    cmp-long v10, v6, v8

    if-gez v10, :cond_2

    const-wide/16 v4, 0x3e8

    :try_start_0
    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    nop

    goto :goto_0

    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v3

    invoke-virtual {v3}, Lcom/app/framework/BlackBoxCore;->getHandler()Landroid/os/Handler;

    move-result-object v3

    new-instance v6, Lcom/ninja/engine/o0O0o000;

    invoke-direct {v6, v4, v5}, Lcom/ninja/engine/o0O0o000;-><init>(Landroid/os/IInterface;Lcom/app/framework/entity/location/BLocation;)V

    invoke-virtual {v3, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    move-object v3, v5

    goto :goto_0

    :cond_3
    return-void
.end method


# virtual methods
.method public getAllCell(ILjava/lang/String;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/app/framework/entity/location/BCell;",
            ">;"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/location/BLocationManagerService;->getOrCreateConfig(ILjava/lang/String;)Lcom/app/framework/entity/location/BLocationConfig;

    move-result-object p1

    iget p2, p1, Lcom/app/framework/entity/location/BLocationConfig;->pattern:I

    const/4 v0, 0x1

    if-eq p2, v0, :cond_1

    const/4 v0, 0x2

    if-eq p2, v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object p1, p1, Lcom/app/framework/entity/location/BLocationConfig;->allCell:Ljava/util/List;

    return-object p1

    :cond_1
    iget-object p1, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    iget-object p1, p1, Lcom/app/framework/entity/location/BLocationConfig;->allCell:Ljava/util/List;

    return-object p1
.end method

.method public getCell(ILjava/lang/String;)Lcom/app/framework/entity/location/BCell;
    .locals 1

    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/location/BLocationManagerService;->getOrCreateConfig(ILjava/lang/String;)Lcom/app/framework/entity/location/BLocationConfig;

    move-result-object p1

    iget p2, p1, Lcom/app/framework/entity/location/BLocationConfig;->pattern:I

    const/4 v0, 0x1

    if-eq p2, v0, :cond_1

    const/4 v0, 0x2

    if-eq p2, v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object p1, p1, Lcom/app/framework/entity/location/BLocationConfig;->cell:Lcom/app/framework/entity/location/BCell;

    return-object p1

    :cond_1
    iget-object p1, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    iget-object p1, p1, Lcom/app/framework/entity/location/BLocationConfig;->cell:Lcom/app/framework/entity/location/BCell;

    return-object p1
.end method

.method public getGlobalLocation()Lcom/app/framework/entity/location/BLocation;
    .locals 2

    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    iget-object v1, v1, Lcom/app/framework/entity/location/BLocationConfig;->location:Lcom/app/framework/entity/location/BLocation;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public getGlobalNeighboringCell()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/app/framework/entity/location/BCell;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    iget-object v1, v1, Lcom/app/framework/entity/location/BLocationConfig;->neighboringCellInfo:Ljava/util/List;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public getLocation(ILjava/lang/String;)Lcom/app/framework/entity/location/BLocation;
    .locals 1

    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/location/BLocationManagerService;->getOrCreateConfig(ILjava/lang/String;)Lcom/app/framework/entity/location/BLocationConfig;

    move-result-object p1

    iget p2, p1, Lcom/app/framework/entity/location/BLocationConfig;->pattern:I

    const/4 v0, 0x1

    if-eq p2, v0, :cond_1

    const/4 v0, 0x2

    if-eq p2, v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object p1, p1, Lcom/app/framework/entity/location/BLocationConfig;->location:Lcom/app/framework/entity/location/BLocation;

    return-object p1

    :cond_1
    iget-object p1, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    iget-object p1, p1, Lcom/app/framework/entity/location/BLocationConfig;->location:Lcom/app/framework/entity/location/BLocation;

    return-object p1
.end method

.method public getNeighboringCell(ILjava/lang/String;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/app/framework/entity/location/BCell;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/location/BLocationManagerService;->getOrCreateConfig(ILjava/lang/String;)Lcom/app/framework/entity/location/BLocationConfig;

    move-result-object p1

    iget-object p1, p1, Lcom/app/framework/entity/location/BLocationConfig;->allCell:Ljava/util/List;

    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public getPattern(ILjava/lang/String;)I
    .locals 1

    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/location/BLocationManagerService;->getOrCreateConfig(ILjava/lang/String;)Lcom/app/framework/entity/location/BLocationConfig;

    move-result-object p1

    iget p1, p1, Lcom/app/framework/entity/location/BLocationConfig;->pattern:I

    monitor-exit v0

    return p1

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public loadConfig()V
    .locals 11

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v2

    const/4 v3, 0x0

    :try_start_0
    invoke-static {}, Lcom/app/framework/core/env/BEnvironment;->getFakeLocationConf()Ljava/io/File;

    move-result-object v4

    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    move-result v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    if-nez v4, :cond_0

    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    new-array v1, v1, [Ljava/io/Closeable;

    aput-object v3, v1, v0

    invoke-static {v1}, Lcom/app/framework/utils/CloseUtils;->close([Ljava/io/Closeable;)V

    return-void

    :cond_0
    :try_start_1
    new-instance v4, Ljava/io/FileInputStream;

    invoke-static {}, Lcom/app/framework/core/env/BEnvironment;->getFakeLocationConf()Ljava/io/File;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    :try_start_2
    invoke-static {v4}, Lcom/app/framework/utils/FileUtils;->toByteArray(Ljava/io/InputStream;)[B

    move-result-object v3

    array-length v5, v3

    invoke-virtual {v2, v3, v0, v5}, Landroid/os/Parcel;->unmarshall([BII)V

    invoke-virtual {v2, v0}, Landroid/os/Parcel;->setDataPosition(I)V

    iget-object v3, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    monitor-enter v3
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    iget-object v5, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    invoke-virtual {v5, v2}, Lcom/app/framework/entity/location/BLocationConfig;->refresh(Landroid/os/Parcel;)V

    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    iget-object v3, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    monitor-enter v3
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    iget-object v5, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    invoke-virtual {v5}, Landroid/util/SparseArray;->clear()V

    invoke-virtual {v2}, Landroid/os/Parcel;->readInt()I

    move-result v5

    const/4 v6, 0x0

    :goto_0
    if-ge v6, v5, :cond_1

    invoke-virtual {v2}, Landroid/os/Parcel;->readInt()I

    move-result v7

    const-class v8, Lcom/app/framework/entity/location/BLocationConfig;

    invoke-virtual {v8}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v8

    invoke-virtual {v2, v8}, Landroid/os/Parcel;->readHashMap(Ljava/lang/ClassLoader;)Ljava/util/HashMap;

    move-result-object v8

    iget-object v9, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    invoke-virtual {v9, v7, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    add-int/2addr v6, v1

    goto :goto_0

    :catchall_0
    move-exception v5

    goto :goto_1

    :cond_1
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    new-array v1, v1, [Ljava/io/Closeable;

    aput-object v4, v1, v0

    invoke-static {v1}, Lcom/app/framework/utils/CloseUtils;->close([Ljava/io/Closeable;)V

    goto :goto_3

    :goto_1
    :try_start_6
    monitor-exit v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :try_start_7
    throw v5
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :catchall_1
    move-exception v3

    goto :goto_4

    :catch_0
    move-exception v3

    goto :goto_2

    :catchall_2
    move-exception v5

    :try_start_8
    monitor-exit v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    :try_start_9
    throw v5
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    :catchall_3
    move-exception v4

    move-object v10, v4

    move-object v4, v3

    move-object v3, v10

    goto :goto_4

    :catch_1
    move-exception v4

    move-object v10, v4

    move-object v4, v3

    move-object v3, v10

    :goto_2
    :try_start_a
    invoke-virtual {v3}, Ljava/lang/Throwable;->printStackTrace()V

    invoke-static {}, Lcom/app/framework/core/env/BEnvironment;->getFakeLocationConf()Ljava/io/File;

    move-result-object v3

    invoke-static {v3}, Lcom/app/framework/utils/FileUtils;->deleteDir(Ljava/io/File;)I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    new-array v1, v1, [Ljava/io/Closeable;

    aput-object v4, v1, v0

    invoke-static {v1}, Lcom/app/framework/utils/CloseUtils;->close([Ljava/io/Closeable;)V

    :goto_3
    return-void

    :goto_4
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    new-array v1, v1, [Ljava/io/Closeable;

    aput-object v4, v1, v0

    invoke-static {v1}, Lcom/app/framework/utils/CloseUtils;->close([Ljava/io/Closeable;)V

    throw v3
.end method

.method public removeUpdates(Landroid/os/IBinder;)V
    .locals 1

    if-eqz p1, :cond_1

    invoke-interface {p1}, Landroid/os/IBinder;->pingBinder()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationListeners:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    :goto_0
    return-void
.end method

.method public requestLocationUpdates(Landroid/os/IBinder;Ljava/lang/String;I)V
    .locals 2

    if-eqz p1, :cond_2

    invoke-interface {p1}, Landroid/os/IBinder;->pingBinder()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationListeners:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    new-instance v0, Lcom/app/framework/core/system/location/BLocationManagerService$1;

    invoke-direct {v0, p0, p1}, Lcom/app/framework/core/system/location/BLocationManagerService$1;-><init>(Lcom/app/framework/core/system/location/BLocationManagerService;Landroid/os/IBinder;)V

    const/4 v1, 0x0

    invoke-interface {p1, v0, v1}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V

    new-instance v0, Lcom/app/framework/core/system/location/LocationRecord;

    invoke-direct {v0, p2, p3}, Lcom/app/framework/core/system/location/LocationRecord;-><init>(Ljava/lang/String;I)V

    iget-object p2, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationListeners:Ljava/util/Map;

    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-direct {p0, p1}, Lcom/app/framework/core/system/location/BLocationManagerService;->addTask(Landroid/os/IBinder;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public save()V
    .locals 10

    const/4 v0, 0x1

    const/4 v1, 0x0

    iget-object v2, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    monitor-enter v2

    :try_start_0
    iget-object v3, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    monitor-enter v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v4

    new-instance v5, Landroid/util/AtomicFile;

    invoke-static {}, Lcom/app/framework/core/env/BEnvironment;->getFakeLocationConf()Ljava/io/File;

    move-result-object v6

    invoke-direct {v5, v6}, Landroid/util/AtomicFile;-><init>(Ljava/io/File;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const/4 v6, 0x0

    :try_start_2
    iget-object v7, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    invoke-virtual {v7, v4, v1}, Lcom/app/framework/entity/location/BLocationConfig;->writeToParcel(Landroid/os/Parcel;I)V

    iget-object v7, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    invoke-virtual {v7}, Landroid/util/SparseArray;->size()I

    move-result v7

    invoke-virtual {v4, v7}, Landroid/os/Parcel;->writeInt(I)V

    const/4 v7, 0x0

    :goto_0
    iget-object v8, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    invoke-virtual {v8}, Landroid/util/SparseArray;->size()I

    move-result v8

    if-ge v7, v8, :cond_0

    iget-object v8, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    invoke-virtual {v8, v7}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v8

    iget-object v9, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    invoke-virtual {v9, v7}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/HashMap;

    invoke-virtual {v4, v8}, Landroid/os/Parcel;->writeInt(I)V

    invoke-virtual {v4, v9}, Landroid/os/Parcel;->writeMap(Ljava/util/Map;)V

    add-int/2addr v7, v0

    goto :goto_0

    :catchall_0
    move-exception v7

    goto :goto_1

    :cond_0
    invoke-virtual {v4, v1}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual {v5}, Landroid/util/AtomicFile;->startWrite()Ljava/io/FileOutputStream;

    move-result-object v6

    invoke-static {v4, v6}, Lcom/app/framework/utils/FileUtils;->writeParcelToOutput(Landroid/os/Parcel;Ljava/io/FileOutputStream;)V

    invoke-virtual {v5, v6}, Landroid/util/AtomicFile;->finishWrite(Ljava/io/FileOutputStream;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    new-array v0, v0, [Ljava/io/Closeable;

    aput-object v6, v0, v1

    invoke-static {v0}, Lcom/app/framework/utils/CloseUtils;->close([Ljava/io/Closeable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    goto :goto_3

    :goto_1
    :try_start_4
    invoke-virtual {v7}, Ljava/lang/Throwable;->printStackTrace()V

    invoke-virtual {v5, v6}, Landroid/util/AtomicFile;->failWrite(Ljava/io/FileOutputStream;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :try_start_5
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    new-array v0, v0, [Ljava/io/Closeable;

    aput-object v6, v0, v1

    invoke-static {v0}, Lcom/app/framework/utils/CloseUtils;->close([Ljava/io/Closeable;)V

    :goto_2
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    return-void

    :catchall_2
    move-exception v0

    goto :goto_4

    :catchall_3
    move-exception v5

    :try_start_7
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    new-array v0, v0, [Ljava/io/Closeable;

    aput-object v6, v0, v1

    invoke-static {v0}, Lcom/app/framework/utils/CloseUtils;->close([Ljava/io/Closeable;)V

    throw v5

    :goto_3
    monitor-exit v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :try_start_8
    throw v0

    :goto_4
    monitor-exit v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    throw v0
.end method

.method public setAllCell(ILjava/lang/String;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/app/framework/entity/location/BCell;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/location/BLocationManagerService;->getOrCreateConfig(ILjava/lang/String;)Lcom/app/framework/entity/location/BLocationConfig;

    move-result-object p1

    iput-object p3, p1, Lcom/app/framework/entity/location/BLocationConfig;->allCell:Ljava/util/List;

    invoke-virtual {p0}, Lcom/app/framework/core/system/location/BLocationManagerService;->save()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public setCell(ILjava/lang/String;Lcom/app/framework/entity/location/BCell;)V
    .locals 1

    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/location/BLocationManagerService;->getOrCreateConfig(ILjava/lang/String;)Lcom/app/framework/entity/location/BLocationConfig;

    move-result-object p1

    iput-object p3, p1, Lcom/app/framework/entity/location/BLocationConfig;->cell:Lcom/app/framework/entity/location/BCell;

    invoke-virtual {p0}, Lcom/app/framework/core/system/location/BLocationManagerService;->save()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public setGlobalAllCell(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/app/framework/entity/location/BCell;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    iput-object p1, v1, Lcom/app/framework/entity/location/BLocationConfig;->allCell:Ljava/util/List;

    invoke-virtual {p0}, Lcom/app/framework/core/system/location/BLocationManagerService;->save()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public setGlobalCell(Lcom/app/framework/entity/location/BCell;)V
    .locals 2

    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    iput-object p1, v1, Lcom/app/framework/entity/location/BLocationConfig;->cell:Lcom/app/framework/entity/location/BCell;

    invoke-virtual {p0}, Lcom/app/framework/core/system/location/BLocationManagerService;->save()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public setGlobalLocation(Lcom/app/framework/entity/location/BLocation;)V
    .locals 2

    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    iput-object p1, v1, Lcom/app/framework/entity/location/BLocationConfig;->location:Lcom/app/framework/entity/location/BLocation;

    invoke-virtual {p0}, Lcom/app/framework/core/system/location/BLocationManagerService;->save()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public setGlobalNeighboringCell(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/app/framework/entity/location/BCell;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mGlobalConfig:Lcom/app/framework/entity/location/BLocationConfig;

    iput-object p1, v1, Lcom/app/framework/entity/location/BLocationConfig;->neighboringCellInfo:Ljava/util/List;

    invoke-virtual {p0}, Lcom/app/framework/core/system/location/BLocationManagerService;->save()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public setLocation(ILjava/lang/String;Lcom/app/framework/entity/location/BLocation;)V
    .locals 1

    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/location/BLocationManagerService;->getOrCreateConfig(ILjava/lang/String;)Lcom/app/framework/entity/location/BLocationConfig;

    move-result-object p1

    iput-object p3, p1, Lcom/app/framework/entity/location/BLocationConfig;->location:Lcom/app/framework/entity/location/BLocation;

    invoke-virtual {p0}, Lcom/app/framework/core/system/location/BLocationManagerService;->save()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public setNeighboringCell(ILjava/lang/String;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/app/framework/entity/location/BCell;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/location/BLocationManagerService;->getOrCreateConfig(ILjava/lang/String;)Lcom/app/framework/entity/location/BLocationConfig;

    move-result-object p1

    iput-object p3, p1, Lcom/app/framework/entity/location/BLocationConfig;->allCell:Ljava/util/List;

    invoke-virtual {p0}, Lcom/app/framework/core/system/location/BLocationManagerService;->save()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public setPattern(ILjava/lang/String;I)V
    .locals 1

    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationConfigs:Landroid/util/SparseArray;

    monitor-enter v0

    :try_start_0
    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/location/BLocationManagerService;->getOrCreateConfig(ILjava/lang/String;)Lcom/app/framework/entity/location/BLocationConfig;

    move-result-object p1

    iput p3, p1, Lcom/app/framework/entity/location/BLocationConfig;->pattern:I

    invoke-virtual {p0}, Lcom/app/framework/core/system/location/BLocationManagerService;->save()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public systemReady()V
    .locals 2

    invoke-virtual {p0}, Lcom/app/framework/core/system/location/BLocationManagerService;->loadConfig()V

    iget-object v0, p0, Lcom/app/framework/core/system/location/BLocationManagerService;->mLocationListeners:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/os/IBinder;

    invoke-direct {p0, v1}, Lcom/app/framework/core/system/location/BLocationManagerService;->addTask(Landroid/os/IBinder;)V

    goto :goto_0

    :cond_0
    return-void
.end method
