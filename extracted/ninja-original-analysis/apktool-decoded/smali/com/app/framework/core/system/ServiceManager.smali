.class public Lcom/app/framework/core/system/ServiceManager;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final ACCOUNT_MANAGER:Ljava/lang/String; = "account_manager"

.field public static final ACTIVITY_MANAGER:Ljava/lang/String; = "activity_manager"

.field public static final JOB_MANAGER:Ljava/lang/String; = "job_manager"

.field public static final LOCATION_MANAGER:Ljava/lang/String; = "location_manager"

.field public static final NOTIFICATION_MANAGER:Ljava/lang/String; = "notification_manager"

.field public static final PACKAGE_MANAGER:Ljava/lang/String; = "package_manager"

.field public static final STORAGE_MANAGER:Ljava/lang/String; = "storage_manager"

.field public static final USER_MANAGER:Ljava/lang/String; = "user_manager"

.field public static final XPOSED_MANAGER:Ljava/lang/String; = "xposed_manager"

.field private static sServiceManager:Lcom/app/framework/core/system/ServiceManager;


# instance fields
.field private final mCaches:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroid/os/IBinder;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/app/framework/core/system/ServiceManager;->mCaches:Ljava/util/Map;

    invoke-static {}, Lcom/app/framework/core/system/am/BActivityManagerService;->get()Lcom/app/framework/core/system/am/BActivityManagerService;

    move-result-object v1

    const-string v2, "activity_manager"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lcom/app/framework/core/system/am/BJobManagerService;->get()Lcom/app/framework/core/system/am/BJobManagerService;

    move-result-object v1

    const-string v2, "job_manager"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lcom/app/framework/core/system/pm/BPackageManagerService;->get()Lcom/app/framework/core/system/pm/BPackageManagerService;

    move-result-object v1

    const-string v2, "package_manager"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lcom/app/framework/core/system/os/BStorageManagerService;->get()Lcom/app/framework/core/system/os/BStorageManagerService;

    move-result-object v1

    const-string v2, "storage_manager"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lcom/app/framework/core/system/user/BUserManagerService;->get()Lcom/app/framework/core/system/user/BUserManagerService;

    move-result-object v1

    const-string v2, "user_manager"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lcom/app/framework/core/system/pm/BXposedManagerService;->get()Lcom/app/framework/core/system/pm/BXposedManagerService;

    move-result-object v1

    const-string v2, "xposed_manager"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lcom/app/framework/core/system/accounts/BAccountManagerService;->get()Lcom/app/framework/core/system/accounts/BAccountManagerService;

    move-result-object v1

    const-string v2, "account_manager"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lcom/app/framework/core/system/location/BLocationManagerService;->get()Lcom/app/framework/core/system/location/BLocationManagerService;

    move-result-object v1

    const-string v2, "location_manager"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->get()Lcom/app/framework/core/system/notification/BNotificationManagerService;

    move-result-object v1

    const-string v2, "notification_manager"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public static get()Lcom/app/framework/core/system/ServiceManager;
    .locals 2

    sget-object v0, Lcom/app/framework/core/system/ServiceManager;->sServiceManager:Lcom/app/framework/core/system/ServiceManager;

    if-nez v0, :cond_1

    const-class v0, Lcom/app/framework/core/system/ServiceManager;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lcom/app/framework/core/system/ServiceManager;->sServiceManager:Lcom/app/framework/core/system/ServiceManager;

    if-nez v1, :cond_0

    new-instance v1, Lcom/app/framework/core/system/ServiceManager;

    invoke-direct {v1}, Lcom/app/framework/core/system/ServiceManager;-><init>()V

    sput-object v1, Lcom/app/framework/core/system/ServiceManager;->sServiceManager:Lcom/app/framework/core/system/ServiceManager;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_1
    :goto_2
    sget-object v0, Lcom/app/framework/core/system/ServiceManager;->sServiceManager:Lcom/app/framework/core/system/ServiceManager;

    return-object v0
.end method

.method public static getService(Ljava/lang/String;)Landroid/os/IBinder;
    .locals 1

    invoke-static {}, Lcom/app/framework/core/system/ServiceManager;->get()Lcom/app/framework/core/system/ServiceManager;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/app/framework/core/system/ServiceManager;->getServiceInternal(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object p0

    return-object p0
.end method

.method public static initVirtualManagers()V
    .locals 2

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    const-string v1, "activity_manager"

    invoke-virtual {v0, v1}, Lcom/app/framework/BlackBoxCore;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    const-string v1, "job_manager"

    invoke-virtual {v0, v1}, Lcom/app/framework/BlackBoxCore;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    const-string v1, "package_manager"

    invoke-virtual {v0, v1}, Lcom/app/framework/BlackBoxCore;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    const-string v1, "storage_manager"

    invoke-virtual {v0, v1}, Lcom/app/framework/BlackBoxCore;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    const-string v1, "user_manager"

    invoke-virtual {v0, v1}, Lcom/app/framework/BlackBoxCore;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    const-string v1, "xposed_manager"

    invoke-virtual {v0, v1}, Lcom/app/framework/BlackBoxCore;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    const-string v1, "account_manager"

    invoke-virtual {v0, v1}, Lcom/app/framework/BlackBoxCore;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    const-string v1, "location_manager"

    invoke-virtual {v0, v1}, Lcom/app/framework/BlackBoxCore;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    const-string v1, "notification_manager"

    invoke-virtual {v0, v1}, Lcom/app/framework/BlackBoxCore;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    return-void
.end method


# virtual methods
.method public getServiceInternal(Ljava/lang/String;)Landroid/os/IBinder;
    .locals 1

    iget-object v0, p0, Lcom/app/framework/core/system/ServiceManager;->mCaches:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/IBinder;

    return-object p1
.end method
