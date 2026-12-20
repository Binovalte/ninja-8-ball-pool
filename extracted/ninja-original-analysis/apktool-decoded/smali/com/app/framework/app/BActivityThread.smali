.class public Lcom/app/framework/app/BActivityThread;
.super Lcom/app/framework/core/IBActivityThread$Stub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/app/BActivityThread$AppBindData;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field public static final TAG:Ljava/lang/String; = "BActivityThread"

.field private static final mConfigLock:Ljava/lang/Object;

.field private static sBActivityThread:Lcom/app/framework/app/BActivityThread;


# instance fields
.field private mAppConfig:Lcom/app/framework/entity/AppConfig;

.field private mBoundApplication:Lcom/app/framework/app/BActivityThread$AppBindData;

.field private final mH:Landroid/os/Handler;

.field private mInitialApplication:Landroid/app/Application;

.field private final mProviders:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/content/pm/ProviderInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/app/framework/app/BActivityThread;->mConfigLock:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/app/framework/core/IBActivityThread$Stub;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/app/framework/app/BActivityThread;->mProviders:Ljava/util/List;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/BlackBoxCore;->getHandler()Landroid/os/Handler;

    move-result-object v0

    iput-object v0, p0, Lcom/app/framework/app/BActivityThread;->mH:Landroid/os/Handler;

    return-void
.end method

.method public static synthetic OooO0OO(Landroid/content/Intent;Landroid/os/IBinder;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/app/framework/app/BActivityThread;->lambda$handleNewIntent$2(Landroid/content/Intent;Landroid/os/IBinder;)V

    return-void
.end method

.method public static synthetic OooO0Oo(Lcom/app/framework/app/BActivityThread;Lcom/app/framework/entity/am/ReceiverData;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/app/framework/app/BActivityThread;->lambda$scheduleReceiver$3(Lcom/app/framework/entity/am/ReceiverData;)V

    return-void
.end method

.method public static synthetic OooO0o(Landroid/os/IBinder;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/app/framework/app/BActivityThread;->lambda$finishActivity$1(Landroid/os/IBinder;)V

    return-void
.end method

.method public static synthetic OooO0o0(Lcom/app/framework/app/BActivityThread;Ljava/lang/String;Ljava/lang/String;Landroid/os/ConditionVariable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/app/framework/app/BActivityThread;->lambda$bindApplication$0(Ljava/lang/String;Ljava/lang/String;Landroid/os/ConditionVariable;)V

    return-void
.end method

.method public static bridge synthetic OooO0oO(Lcom/app/framework/app/BActivityThread;Lcom/app/framework/entity/AppConfig;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/app/framework/app/BActivityThread;->mAppConfig:Lcom/app/framework/entity/AppConfig;

    return-void
.end method

.method public static bridge synthetic OooO0oo()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lcom/app/framework/app/BActivityThread;->mConfigLock:Ljava/lang/Object;

    return-object v0
.end method

.method private createApplication(Landroid/content/pm/ApplicationInfo;)Landroid/app/Application;
    .locals 2

    :try_start_0
    invoke-direct {p0, p1}, Lcom/app/framework/app/BActivityThread;->getClassLoader(Landroid/content/pm/ApplicationInfo;)Ljava/lang/ClassLoader;

    move-result-object v0

    iget-object v1, p1, Landroid/content/pm/ApplicationInfo;->className:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Application;

    invoke-direct {p0, v0, p1}, Lcom/app/framework/app/BActivityThread;->ensureApplicationBaseContext(Landroid/app/Application;Landroid/content/pm/ApplicationInfo;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    const/4 p1, 0x0

    return-object p1
.end method

.method private createApplicationWithFallback(Landroid/content/pm/ApplicationInfo;)Landroid/app/Application;
    .locals 2

    :try_start_0
    invoke-direct {p0, p1}, Lcom/app/framework/app/BActivityThread;->createApplication(Landroid/content/pm/ApplicationInfo;)Landroid/app/Application;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object p1, p1, Landroid/content/pm/ApplicationInfo;->className:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_0
    :try_start_1
    invoke-direct {p0, p1}, Lcom/app/framework/app/BActivityThread;->getClassLoader(Landroid/content/pm/ApplicationInfo;)Ljava/lang/ClassLoader;

    move-result-object v0

    if-nez v0, :cond_1

    invoke-static {}, Ljava/lang/ClassLoader;->getSystemClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v1, p1, Landroid/content/pm/ApplicationInfo;->className:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Application;

    invoke-direct {p0, v0, p1}, Lcom/app/framework/app/BActivityThread;->ensureApplicationBaseContext(Landroid/app/Application;Landroid/content/pm/ApplicationInfo;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    return-object v0

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :try_start_2
    new-instance v0, Lcom/app/framework/app/BActivityThread$4;

    invoke-direct {v0, p0}, Lcom/app/framework/app/BActivityThread$4;-><init>(Lcom/app/framework/app/BActivityThread;)V

    invoke-direct {p0, v0, p1}, Lcom/app/framework/app/BActivityThread;->ensureApplicationBaseContext(Landroid/app/Application;Landroid/content/pm/ApplicationInfo;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    return-object v0

    :catch_2
    const/4 p1, 0x0

    return-object p1
.end method

.method private createBindApplicationData(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .locals 2

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object p2

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getUserId()I

    move-result v0

    const/16 v1, 0x8

    invoke-virtual {p2, p1, v1, v0}, Lcom/app/framework/fake/frameworks/BPackageManager;->getPackageInfo(Ljava/lang/String;II)Landroid/content/pm/PackageInfo;

    move-result-object p1

    iget-object p2, p1, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    new-instance v0, Lcom/app/framework/app/BActivityThread$2;

    invoke-direct {v0, p0, p2, p1}, Lcom/app/framework/app/BActivityThread$2;-><init>(Lcom/app/framework/app/BActivityThread;Landroid/content/pm/ApplicationInfo;Landroid/content/pm/PackageInfo;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    new-instance p1, Lcom/app/framework/app/BActivityThread$3;

    invoke-direct {p1, p0}, Lcom/app/framework/app/BActivityThread$3;-><init>(Lcom/app/framework/app/BActivityThread;)V

    return-object p1
.end method

.method private createFallbackContext(Ljava/lang/String;)Landroid/content/Context;
    .locals 3

    const/4 v0, 0x0

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v1

    if-nez v1, :cond_0

    return-object v0

    :cond_0
    new-instance v2, Lcom/app/framework/app/BActivityThread$5;

    invoke-direct {v2, p0, v1, p1, v1}, Lcom/app/framework/app/BActivityThread$5;-><init>(Lcom/app/framework/app/BActivityThread;Landroid/content/Context;Ljava/lang/String;Landroid/content/Context;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v2

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    return-object v0
.end method

.method private createMinimalApplication(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Application;
    .locals 6

    const/4 v0, 0x0

    const/4 v1, 0x1

    :try_start_0
    new-instance v2, Lcom/app/framework/app/BActivityThread$7;

    invoke-direct {v2, p0, p2}, Lcom/app/framework/app/BActivityThread$7;-><init>(Lcom/app/framework/app/BActivityThread;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    if-eqz p1, :cond_0

    :try_start_1
    const-class p2, Landroid/app/Application;

    const-string v3, "attachBaseContext"

    new-array v4, v1, [Ljava/lang/Class;

    const-class v5, Landroid/content/Context;

    aput-object v5, v4, v0

    invoke-virtual {p2, v3, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p2

    invoke-virtual {p2, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    new-array v1, v1, [Ljava/lang/Object;

    aput-object p1, v1, v0

    invoke-virtual {p2, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    :cond_0
    :goto_0
    return-object v2

    :catch_1
    const/4 p1, 0x0

    return-object p1
.end method

.method private static createMinimalPackageContext(Landroid/content/pm/ApplicationInfo;)Landroid/content/Context;
    .locals 3

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3

    :try_start_1
    iget-object v1, p0, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->createPackageContext(Ljava/lang/String;I)Landroid/content/Context;

    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-eqz v1, :cond_0

    return-object v1

    :catch_0
    move-exception v1

    :try_start_2
    iget-object v2, p0, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    :cond_0
    :try_start_3
    iget-object v1, p0, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    const/4 v2, 0x2

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->createPackageContext(Ljava/lang/String;I)Landroid/content/Context;

    move-result-object v1
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    if-eqz v1, :cond_1

    return-object v1

    :catch_1
    move-exception v1

    :try_start_4
    iget-object v2, p0, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    :cond_1
    :try_start_5
    iget-object v1, p0, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->createPackageContext(Ljava/lang/String;I)Landroid/content/Context;

    move-result-object v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    if-eqz v0, :cond_2

    return-object v0

    :catch_2
    move-exception v0

    :try_start_6
    iget-object v1, p0, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3

    goto :goto_0

    :catch_3
    move-exception v0

    iget-object v1, p0, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_2
    :goto_0
    iget-object p0, p0, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    invoke-static {p0}, Lcom/app/framework/app/BActivityThread;->createWrappedBaseContext(Ljava/lang/String;)Landroid/content/Context;

    move-result-object p0

    return-object p0
.end method

.method public static createPackageContext(Landroid/content/pm/ApplicationInfo;)Landroid/content/Context;
    .locals 2

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    iget-object p0, p0, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    const/4 v1, 0x3

    invoke-virtual {v0, p0, v1}, Landroid/content/Context;->createPackageContext(Ljava/lang/String;I)Landroid/content/Context;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    const/4 p0, 0x0

    return-object p0
.end method

.method private static createWrappedBaseContext(Ljava/lang/String;)Landroid/content/Context;
    .locals 2

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    new-instance v1, Lcom/app/framework/app/BActivityThread$6;

    invoke-direct {v1, v0, p0, v0}, Lcom/app/framework/app/BActivityThread$6;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/Context;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v1

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object p0

    return-object p0
.end method

.method public static currentActivityThread()Lcom/app/framework/app/BActivityThread;
    .locals 2

    sget-object v0, Lcom/app/framework/app/BActivityThread;->sBActivityThread:Lcom/app/framework/app/BActivityThread;

    if-nez v0, :cond_1

    const-class v0, Lcom/app/framework/app/BActivityThread;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lcom/app/framework/app/BActivityThread;->sBActivityThread:Lcom/app/framework/app/BActivityThread;

    if-nez v1, :cond_0

    new-instance v1, Lcom/app/framework/app/BActivityThread;

    invoke-direct {v1}, Lcom/app/framework/app/BActivityThread;-><init>()V

    sput-object v1, Lcom/app/framework/app/BActivityThread;->sBActivityThread:Lcom/app/framework/app/BActivityThread;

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
    sget-object v0, Lcom/app/framework/app/BActivityThread;->sBActivityThread:Lcom/app/framework/app/BActivityThread;

    return-object v0
.end method

.method public static ensureActivityContext(Landroid/app/Activity;)V
    .locals 7

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-nez p0, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    if-eqz v2, :cond_1

    return-void

    :cond_1
    :try_start_1
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getApplication()Landroid/app/Application;

    move-result-object v2

    if-nez v2, :cond_2

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    :try_start_2
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    :cond_2
    :goto_0
    if-eqz v2, :cond_3

    :try_start_3
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x3

    invoke-virtual {v2, v3, v4}, Landroid/content/Context;->createPackageContext(Ljava/lang/String;I)Landroid/content/Context;

    move-result-object v2

    const-class v3, Landroid/app/Activity;

    const-string v4, "attachBaseContext"

    new-array v5, v1, [Ljava/lang/Class;

    const-class v6, Landroid/content/Context;

    aput-object v6, v5, v0

    invoke-virtual {v3, v4, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    new-array v1, v1, [Ljava/lang/Object;

    aput-object v2, v1, v0

    invoke-virtual {v3, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_1

    :catch_1
    move-exception p0

    :try_start_4
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_1

    :catch_2
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_3
    :goto_1
    return-void
.end method

.method private ensureApplicationBaseContext(Landroid/app/Application;Landroid/content/pm/ApplicationInfo;)V
    .locals 7

    const/4 v0, 0x0

    const/4 v1, 0x1

    :try_start_0
    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v2

    if-eqz v2, :cond_0

    iget-object p1, p2, Landroid/content/pm/ApplicationInfo;->className:Ljava/lang/String;

    return-void

    :catch_0
    move-exception p1

    goto :goto_0

    :cond_0
    invoke-static {p2}, Lcom/app/framework/app/BActivityThread;->createPackageContext(Landroid/content/pm/ApplicationInfo;)Landroid/content/Context;

    move-result-object v2

    if-nez v2, :cond_1

    iget-object v2, p2, Landroid/content/pm/ApplicationInfo;->className:Ljava/lang/String;

    iget-object v2, p2, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    invoke-direct {p0, v2}, Lcom/app/framework/app/BActivityThread;->createFallbackContext(Ljava/lang/String;)Landroid/content/Context;

    move-result-object v2

    :cond_1
    if-nez v2, :cond_2

    iget-object p1, p2, Landroid/content/pm/ApplicationInfo;->className:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :cond_2
    :try_start_1
    const-class v3, Landroid/app/Application;

    const-string v4, "attachBaseContext"

    new-array v5, v1, [Ljava/lang/Class;

    const-class v6, Landroid/content/Context;

    aput-object v6, v5, v0

    invoke-virtual {v3, v4, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    new-array v1, v1, [Ljava/lang/Object;

    aput-object v2, v1, v0

    invoke-virtual {v3, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p2, Landroid/content/pm/ApplicationInfo;->className:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception p1

    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_1

    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_1
    return-void
.end method

.method public static getActivityByToken(Landroid/os/IBinder;)Landroid/app/Activity;
    .locals 3

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/oOoOoooo;

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOoOoooo;

    invoke-interface {v0}, Lcom/ninja/engine/oOoOoooo;->mActivities()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    const-class v0, Lcom/ninja/engine/o0O0OOo;

    invoke-static {v0, p0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/o0O0OOo;

    invoke-interface {p0}, Lcom/ninja/engine/o0O0OOo;->activity()Landroid/app/Activity;

    move-result-object p0

    return-object p0
.end method

.method public static getAppConfig()Lcom/app/framework/entity/AppConfig;
    .locals 2

    sget-object v0, Lcom/app/framework/app/BActivityThread;->mConfigLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object v1

    iget-object v1, v1, Lcom/app/framework/app/BActivityThread;->mAppConfig:Lcom/app/framework/entity/AppConfig;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public static getAppPackageName()Ljava/lang/String;
    .locals 1

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0

    iget-object v0, v0, Lcom/app/framework/entity/AppConfig;->packageName:Ljava/lang/String;

    return-object v0

    :cond_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object v0

    iget-object v0, v0, Lcom/app/framework/app/BActivityThread;->mInitialApplication:Landroid/app/Application;

    if-eqz v0, :cond_1

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object v0

    iget-object v0, v0, Lcom/app/framework/app/BActivityThread;->mInitialApplication:Landroid/app/Application;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public static getAppPid()I
    .locals 1

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, -0x1

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0

    iget v0, v0, Lcom/app/framework/entity/AppConfig;->bpid:I

    :goto_0
    return v0
.end method

.method public static getAppProcessName()Ljava/lang/String;
    .locals 1

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0

    iget-object v0, v0, Lcom/app/framework/entity/AppConfig;->processName:Ljava/lang/String;

    return-object v0

    :cond_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object v0

    iget-object v0, v0, Lcom/app/framework/app/BActivityThread;->mBoundApplication:Lcom/app/framework/app/BActivityThread$AppBindData;

    if-eqz v0, :cond_1

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object v0

    iget-object v0, v0, Lcom/app/framework/app/BActivityThread;->mBoundApplication:Lcom/app/framework/app/BActivityThread$AppBindData;

    iget-object v0, v0, Lcom/app/framework/app/BActivityThread$AppBindData;->processName:Ljava/lang/String;

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public static getApplication()Landroid/app/Application;
    .locals 1

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object v0

    iget-object v0, v0, Lcom/app/framework/app/BActivityThread;->mInitialApplication:Landroid/app/Application;

    return-object v0
.end method

.method private getApplicationInfo(Ljava/lang/Object;)Landroid/content/pm/ApplicationInfo;
    .locals 4

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const-string v2, "getInfo"

    invoke-virtual {v1, v2, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-virtual {v1, p1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/pm/ApplicationInfo;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz p1, :cond_0

    return-object p1

    :catch_0
    move-exception p1

    :try_start_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getAppPackageName()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v1

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getUserId()I

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {v1, p1, v3, v2}, Lcom/app/framework/fake/frameworks/BPackageManager;->getPackageInfo(Ljava/lang/String;II)Landroid/content/pm/PackageInfo;

    move-result-object p1

    iget-object p1, p1, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    return-object p1

    :catch_1
    :cond_1
    return-object v0
.end method

.method public static getBAppId()I
    .locals 1

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getBUid()I

    move-result v0

    invoke-static {v0}, Lcom/app/framework/core/system/user/BUserHandle;->getAppId(I)I

    move-result v0

    return v0
.end method

.method public static getBUid()I
    .locals 1

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0

    if-nez v0, :cond_0

    const/16 v0, 0x2710

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0

    iget v0, v0, Lcom/app/framework/entity/AppConfig;->buid:I

    :goto_0
    return v0
.end method

.method public static getCallingBUid()I
    .locals 1

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostUid()I

    move-result v0

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0

    iget v0, v0, Lcom/app/framework/entity/AppConfig;->callingBUid:I

    :goto_0
    return v0
.end method

.method private getClassLoader(Landroid/content/pm/ApplicationInfo;)Ljava/lang/ClassLoader;
    .locals 2

    :try_start_0
    iget-object p1, p1, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    if-eqz p1, :cond_0

    new-instance v0, Ldalvik/system/PathClassLoader;

    invoke-static {}, Ljava/lang/ClassLoader;->getSystemClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    invoke-direct {v0, p1, v1}, Ldalvik/system/PathClassLoader;-><init>(Ljava/lang/String;Ljava/lang/ClassLoader;)V

    return-object v0

    :catch_0
    move-exception p1

    goto :goto_0

    :cond_0
    invoke-static {}, Ljava/lang/ClassLoader;->getSystemClassLoader()Ljava/lang/ClassLoader;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    invoke-static {}, Ljava/lang/ClassLoader;->getSystemClassLoader()Ljava/lang/ClassLoader;

    move-result-object p1

    return-object p1
.end method

.method private getProviderInfoList(Ljava/lang/Object;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/List<",
            "Landroid/content/pm/ProviderInfo;",
            ">;"
        }
    .end annotation

    if-eqz p1, :cond_0

    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-string v1, "getProviders"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz p1, :cond_0

    return-object p1

    :catch_0
    move-exception p1

    :try_start_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    return-object p1

    :catch_1
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    return-object p1
.end method

.method public static getProviders()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/content/pm/ProviderInfo;",
            ">;"
        }
    .end annotation

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object v0

    iget-object v0, v0, Lcom/app/framework/app/BActivityThread;->mProviders:Ljava/util/List;

    return-object v0
.end method

.method public static getUid()I
    .locals 1

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, -0x1

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0

    iget v0, v0, Lcom/app/framework/entity/AppConfig;->uid:I

    :goto_0
    return v0
.end method

.method public static getUserId()I
    .locals 1

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0

    iget v0, v0, Lcom/app/framework/entity/AppConfig;->userId:I

    :goto_0
    return v0
.end method

.method private handleSecurityException(Ljava/lang/SecurityException;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V
    .locals 0

    :try_start_0
    invoke-direct {p0, p4, p2}, Lcom/app/framework/app/BActivityThread;->createMinimalApplication(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Application;

    move-result-object p2

    if-eqz p2, :cond_0

    iput-object p2, p0, Lcom/app/framework/app/BActivityThread;->mInitialApplication:Landroid/app/Application;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object p2

    const-class p3, Lcom/ninja/engine/oOoOoooo;

    const/4 p4, 0x0

    invoke-static {p3, p2, p4}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/ninja/engine/oOoOoooo;

    iget-object p3, p0, Lcom/app/framework/app/BActivityThread;->mInitialApplication:Landroid/app/Application;

    invoke-interface {p2, p3}, Lcom/ninja/engine/oOoOoooo;->_set_mInitialApplication(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/app/framework/app/BActivityThread;->mInitialApplication:Landroid/app/Application;

    invoke-static {p2}, Lcom/app/framework/utils/compat/ContextCompat;->fix(Landroid/content/Context;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p2

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_0
    new-instance p2, Ljava/lang/RuntimeException;

    const-string p3, "Unable to handle SecurityException"

    invoke-direct {p2, p3, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
.end method

.method public static hookActivityThread()V
    .locals 3

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    const-class v1, Lcom/ninja/engine/oOoOoooo;

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOoOoooo;

    invoke-interface {v0}, Lcom/ninja/engine/oOoOoooo;->mInstrumentation()Landroid/app/Instrumentation;

    move-result-object v0

    if-eqz v0, :cond_0

    instance-of v0, v0, Lcom/app/framework/fake/delegate/AppInstrumentation;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    if-nez v0, :cond_0

    :try_start_1
    invoke-static {}, Lcom/app/framework/fake/delegate/AppInstrumentation;->get()Lcom/app/framework/fake/delegate/AppInstrumentation;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/fake/delegate/AppInstrumentation;->injectHook()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_0

    :catch_1
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_0
    :goto_0
    return-void
.end method

.method private initializeJarEnvironment()V
    .locals 3

    :try_start_0
    invoke-static {}, Lcom/app/framework/core/system/JarManager;->getInstance()Lcom/app/framework/core/system/JarManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/core/system/JarManager;->isReady()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lcom/app/framework/core/system/JarManager;->initializeSync()V

    :cond_0
    invoke-virtual {v0}, Lcom/app/framework/core/system/JarManager;->getEmptyJar()Ljava/io/File;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v2

    if-nez v2, :cond_2

    :cond_1
    invoke-virtual {v0}, Lcom/app/framework/core/system/JarManager;->clearCache()V

    invoke-virtual {v0}, Lcom/app/framework/core/system/JarManager;->initializeSync()V

    invoke-virtual {v0}, Lcom/app/framework/core/system/JarManager;->getEmptyJar()Ljava/io/File;

    move-result-object v1

    :cond_2
    if-eqz v1, :cond_3

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_3
    return-void
.end method

.method private installContentProvider(Landroid/app/Application;Landroid/content/pm/ProviderInfo;)V
    .locals 2

    if-nez p1, :cond_0

    :try_start_0
    iget-object p1, p2, Landroid/content/pm/ProviderInfo;->name:Ljava/lang/String;

    return-void

    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    if-nez v0, :cond_1

    iget-object v0, p2, Landroid/content/pm/ProviderInfo;->name:Ljava/lang/String;

    invoke-static {}, Ljava/lang/ClassLoader;->getSystemClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    :cond_1
    iget-object v1, p2, Landroid/content/pm/ProviderInfo;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/ContentProvider;

    invoke-virtual {v0, p1, p2}, Landroid/content/ContentProvider;->attachInfo(Landroid/content/Context;Landroid/content/pm/ProviderInfo;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    iget-object p1, p2, Landroid/content/pm/ProviderInfo;->name:Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private installContentProvidersWithFallback(Landroid/app/Application;Ljava/lang/Object;)V
    .locals 2

    :try_start_0
    invoke-direct {p0, p2}, Lcom/app/framework/app/BActivityThread;->getProviderInfoList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/pm/ProviderInfo;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    invoke-direct {p0, p1, v0}, Lcom/app/framework/app/BActivityThread;->installContentProvider(Landroid/app/Application;Landroid/content/pm/ProviderInfo;)V

    iget-object v0, v0, Landroid/content/pm/ProviderInfo;->name:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    :try_start_2
    iget-object v0, v0, Landroid/content/pm/ProviderInfo;->name:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_0

    :catch_1
    :cond_1
    :goto_1
    return-void
.end method

.method public static installProvider(Ljava/lang/Object;Landroid/content/Context;Landroid/content/pm/ProviderInfo;Ljava/lang/Object;)V
    .locals 4

    const/4 v0, 0x1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const-string v2, "installProvider"

    invoke-static {v1, v2}, Lcom/app/framework/utils/Reflector;->findMethodByFirstName(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    const/4 v2, 0x6

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    aput-object p3, v2, v0

    const/4 p1, 0x2

    aput-object p2, v2, p1

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 p2, 0x3

    aput-object p1, v2, p2

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/4 p2, 0x4

    aput-object p1, v2, p2

    const/4 p2, 0x5

    aput-object p1, v2, p2

    invoke-virtual {v1, p0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method private installProviders(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Landroid/content/pm/ProviderInfo;",
            ">;)V"
        }
    .end annotation

    invoke-static {}, Landroid/os/Binder;->clearCallingIdentity()J

    move-result-wide v0

    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    invoke-interface {p3}, Ljava/util/List;->size()I

    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_0
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/pm/ProviderInfo;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v3, v2, Landroid/content/pm/ProviderInfo;->processName:Ljava/lang/String;

    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    iget-object v3, v2, Landroid/content/pm/ProviderInfo;->processName:Ljava/lang/String;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    iget-boolean v3, v2, Landroid/content/pm/ProviderInfo;->multiprocess:Z

    if-eqz v3, :cond_0

    goto :goto_1

    :catchall_0
    move-exception v3

    goto :goto_2

    :cond_1
    :goto_1
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v3

    const/4 v4, 0x0

    invoke-static {v3, p1, v2, v4}, Lcom/app/framework/app/BActivityThread;->installProvider(Ljava/lang/Object;Landroid/content/Context;Landroid/content/pm/ProviderInfo;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :goto_2
    :try_start_2
    iget-object v2, v2, Landroid/content/pm/ProviderInfo;->name:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception p1

    goto :goto_3

    :cond_2
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    invoke-static {}, Lcom/app/framework/fake/delegate/ContentProviderDelegate;->init()V

    return-void

    :goto_3
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    invoke-static {}, Lcom/app/framework/fake/delegate/ContentProviderDelegate;->init()V

    throw p1
.end method

.method private installProvidersWithErrorHandling(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Landroid/content/pm/ProviderInfo;",
            ">;)V"
        }
    .end annotation

    invoke-static {}, Landroid/os/Binder;->clearCallingIdentity()J

    move-result-wide v0

    :try_start_0
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_0
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/pm/ProviderInfo;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v3, v2, Landroid/content/pm/ProviderInfo;->processName:Ljava/lang/String;

    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    iget-object v3, v2, Landroid/content/pm/ProviderInfo;->processName:Ljava/lang/String;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    iget-boolean v3, v2, Landroid/content/pm/ProviderInfo;->multiprocess:Z

    if-eqz v3, :cond_0

    goto :goto_1

    :catchall_0
    move-exception v3

    goto :goto_2

    :catch_0
    move-exception v3

    goto :goto_4

    :cond_1
    :goto_1
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v3

    const/4 v4, 0x0

    invoke-static {v3, p1, v2, v4}, Lcom/app/framework/app/BActivityThread;->installProvider(Ljava/lang/Object;Landroid/content/Context;Landroid/content/pm/ProviderInfo;Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :goto_2
    :try_start_2
    iget-object v2, v2, Landroid/content/pm/ProviderInfo;->name:Ljava/lang/String;

    :goto_3
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    goto :goto_0

    :catchall_1
    move-exception p1

    goto :goto_6

    :goto_4
    iget-object v2, v2, Landroid/content/pm/ProviderInfo;->name:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_3

    :cond_2
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    :try_start_3
    invoke-static {}, Lcom/app/framework/fake/delegate/ContentProviderDelegate;->init()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_5

    :catch_1
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_5
    return-void

    :goto_6
    invoke-static {v0, v1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    :try_start_4
    invoke-static {}, Lcom/app/framework/fake/delegate/ContentProviderDelegate;->init()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_7

    :catch_2
    move-exception p2

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_7
    throw p1
.end method

.method public static isThreadInit()Z
    .locals 1

    sget-object v0, Lcom/app/framework/app/BActivityThread;->sBActivityThread:Lcom/app/framework/app/BActivityThread;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private synthetic lambda$bindApplication$0(Ljava/lang/String;Ljava/lang/String;Landroid/os/ConditionVariable;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/app/framework/app/BActivityThread;->createBindApplicationData(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    invoke-virtual {p0, p1, p2}, Lcom/app/framework/app/BActivityThread;->handleBindApplication(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p3}, Landroid/os/ConditionVariable;->open()V

    return-void
.end method

.method private static lambda$finishActivity$1(Landroid/os/IBinder;)V
    .locals 5

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/oOoOoooo;

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOoOoooo;

    invoke-interface {v0}, Lcom/ninja/engine/oOoOoooo;->mActivities()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-static {p0}, Lcom/app/framework/app/BActivityThread;->getActivityByToken(Landroid/os/IBinder;)Landroid/app/Activity;

    move-result-object v0

    :goto_0
    invoke-virtual {v0}, Landroid/app/Activity;->getParent()Landroid/app/Activity;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Landroid/app/Activity;->getParent()Landroid/app/Activity;

    move-result-object v0

    goto :goto_0

    :cond_2
    const-class v1, Lcom/ninja/engine/yN;

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ninja/engine/yN;

    invoke-interface {v3}, Lcom/ninja/engine/yN;->mResultCode()Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ninja/engine/yN;

    invoke-interface {v4}, Lcom/ninja/engine/yN;->mResultData()Landroid/content/Intent;

    move-result-object v4

    invoke-static {p0, v3, v4}, Lcom/app/framework/utils/compat/ActivityManagerCompat;->finishActivity(Landroid/os/IBinder;ILandroid/content/Intent;)Z

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/yN;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p0, v0}, Lcom/ninja/engine/yN;->_set_mFinished(Ljava/lang/Object;)V

    return-void
.end method

.method private static lambda$handleNewIntent$2(Landroid/content/Intent;Landroid/os/IBinder;)V
    .locals 5

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x16

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-lt v0, v1, :cond_0

    const-class v0, Lcom/ninja/engine/AK;

    invoke-static {v0, v2, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/AK;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, p0, v1}, Lcom/ninja/engine/AK;->_new(Landroid/content/Intent;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p0

    :cond_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v0

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v1

    const-class v4, Lcom/ninja/engine/oOoOoooo;

    invoke-static {v4, v1, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOoOoooo;

    invoke-interface {v1, v2, v2}, Lcom/ninja/engine/oOoOoooo;->_check_performNewIntents(Landroid/os/IBinder;Ljava/util/List;)Ljava/lang/reflect/Method;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-static {v4, v0, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOoOoooo;

    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    invoke-interface {v0, p1, p0}, Lcom/ninja/engine/oOoOoooo;->performNewIntents(Landroid/os/IBinder;Ljava/util/List;)Ljava/lang/Void;

    goto :goto_0

    :cond_1
    const-class v1, Lcom/ninja/engine/O0000OO;

    invoke-static {v1, v0, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ninja/engine/O0000OO;

    invoke-interface {v4, v2, v2, v3}, Lcom/ninja/engine/O0000OO;->_check_performNewIntents(Landroid/os/IBinder;Ljava/util/List;Z)Ljava/lang/reflect/Method;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-static {v1, v0, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/O0000OO;

    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    const/4 v1, 0x1

    invoke-interface {v0, p1, p0, v1}, Lcom/ninja/engine/O0000OO;->performNewIntents(Landroid/os/IBinder;Ljava/util/List;Z)Ljava/lang/Void;

    goto :goto_0

    :cond_2
    const-class v1, Lcom/ninja/engine/xK;

    invoke-static {v1, v0, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ninja/engine/xK;

    invoke-interface {v4, v2, v2}, Lcom/ninja/engine/xK;->_check_handleNewIntent(Landroid/os/IBinder;Ljava/util/List;)Ljava/lang/reflect/Method;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-static {v1, v0, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/xK;

    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    invoke-interface {v0, p1, p0}, Lcom/ninja/engine/xK;->handleNewIntent(Landroid/os/IBinder;Ljava/util/List;)Ljava/lang/Void;

    :cond_3
    :goto_0
    return-void
.end method

.method private lambda$scheduleReceiver$3(Lcom/app/framework/entity/am/ReceiverData;)V
    .locals 7

    const-class v0, Lcom/ninja/engine/G8;

    iget-object v1, p1, Lcom/app/framework/entity/am/ReceiverData;->intent:Landroid/content/Intent;

    iget-object v2, p1, Lcom/app/framework/entity/am/ReceiverData;->activityInfo:Landroid/content/pm/ActivityInfo;

    iget-object v3, p1, Lcom/app/framework/entity/am/ReceiverData;->data:Lcom/app/framework/entity/am/PendingResultData;

    invoke-virtual {v3}, Lcom/app/framework/entity/am/PendingResultData;->build()Landroid/content/BroadcastReceiver$PendingResult;

    move-result-object v3

    const/4 v4, 0x0

    :try_start_0
    iget-object v5, p0, Lcom/app/framework/app/BActivityThread;->mInitialApplication:Landroid/app/Application;

    invoke-virtual {v5}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v6

    invoke-virtual {v1, v6}, Landroid/content/Intent;->setExtrasClassLoader(Ljava/lang/ClassLoader;)V

    iget-object v2, v2, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    invoke-virtual {v6, v2}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/BroadcastReceiver;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v4, 0x0

    :try_start_1
    invoke-static {v0, v2, v4}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/ninja/engine/G8;

    invoke-interface {v6, v3}, Lcom/ninja/engine/G8;->setPendingResult(Ljava/lang/Object;)Ljava/lang/Void;

    invoke-virtual {v2, v5, v1}, Landroid/content/BroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V

    invoke-static {v0, v2, v4}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/G8;

    invoke-interface {v0}, Lcom/ninja/engine/G8;->getPendingResult()Landroid/content/BroadcastReceiver$PendingResult;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    goto :goto_0

    :catchall_0
    move-exception p1

    move-object v4, v2

    goto :goto_1

    :cond_0
    :goto_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBActivityManager()Lcom/app/framework/fake/frameworks/BActivityManager;

    move-result-object v0

    iget-object p1, p1, Lcom/app/framework/entity/am/ReceiverData;->data:Lcom/app/framework/entity/am/PendingResultData;

    invoke-virtual {v0, p1}, Lcom/app/framework/fake/frameworks/BActivityManager;->finishBroadcast(Lcom/app/framework/entity/am/PendingResultData;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :catchall_1
    move-exception p1

    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    :goto_2
    return-void
.end method

.method private onAfterApplicationOnCreate(Ljava/lang/String;Ljava/lang/String;Landroid/app/Application;)V
    .locals 3

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/BlackBoxCore;->getAppLifecycleCallbacks()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/app/framework/app/configuration/AppLifecycleCallback;

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getUserId()I

    move-result v2

    invoke-virtual {v1, p1, p2, p3, v2}, Lcom/app/framework/app/configuration/AppLifecycleCallback;->afterApplicationOnCreate(Ljava/lang/String;Ljava/lang/String;Landroid/app/Application;I)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method private onBeforeApplicationOnCreate(Ljava/lang/String;Ljava/lang/String;Landroid/app/Application;)V
    .locals 3

    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    if-eqz p3, :cond_0

    invoke-virtual {p3}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    goto :goto_0

    :cond_0
    const-string v0, "null"

    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/BlackBoxCore;->getAppLifecycleCallbacks()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/app/framework/app/configuration/AppLifecycleCallback;

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getUserId()I

    move-result v2

    invoke-virtual {v1, p1, p2, p3, v2}, Lcom/app/framework/app/configuration/AppLifecycleCallback;->beforeApplicationOnCreate(Ljava/lang/String;Ljava/lang/String;Landroid/app/Application;I)V

    goto :goto_1

    :cond_1
    return-void
.end method

.method private onBeforeCreateApplication(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V
    .locals 3

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/BlackBoxCore;->getAppLifecycleCallbacks()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/app/framework/app/configuration/AppLifecycleCallback;

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getUserId()I

    move-result v2

    invoke-virtual {v1, p1, p2, p3, v2}, Lcom/app/framework/app/configuration/AppLifecycleCallback;->beforeCreateApplication(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;I)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method private setApplication(Landroid/app/Application;)V
    .locals 3

    :try_start_0
    iput-object p1, p0, Lcom/app/framework/app/BActivityThread;->mInitialApplication:Landroid/app/Application;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/oOoOoooo;

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOoOoooo;

    invoke-interface {v0, p1}, Lcom/ninja/engine/oOoOoooo;->_set_mInitialApplication(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method


# virtual methods
.method public acquireContentProviderClient(Landroid/content/pm/ProviderInfo;)Landroid/os/IBinder;
    .locals 5

    invoke-virtual {p0}, Lcom/app/framework/app/BActivityThread;->isInit()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0

    iget-object v0, v0, Lcom/app/framework/entity/AppConfig;->packageName:Ljava/lang/String;

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v1

    iget-object v1, v1, Lcom/app/framework/entity/AppConfig;->processName:Ljava/lang/String;

    invoke-virtual {p0, v0, v1}, Lcom/app/framework/app/BActivityThread;->bindApplication(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    iget-object p1, p1, Landroid/content/pm/ProviderInfo;->authority:Ljava/lang/String;

    const-string v0, ";"

    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    array-length v0, p1

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_2

    aget-object v3, p1, v2

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v4

    invoke-virtual {v4, v3}, Landroid/content/ContentResolver;->acquireContentProviderClient(Ljava/lang/String;)Landroid/content/ContentProviderClient;

    move-result-object v3

    const-class v4, Lcom/ninja/engine/Ai;

    invoke-static {v4, v3, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ninja/engine/Ai;

    invoke-interface {v3}, Lcom/ninja/engine/Ai;->mContentProvider()Landroid/os/IInterface;

    move-result-object v3

    if-nez v3, :cond_1

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    invoke-interface {v3}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object p1

    return-object p1

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method

.method public bindApplication()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/app/framework/app/BActivityThread;->isInit()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppProcessName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lcom/app/framework/app/BActivityThread;->bindApplication(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public bindApplication(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 2
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    if-eq v0, v1, :cond_0

    new-instance v0, Landroid/os/ConditionVariable;

    invoke-direct {v0}, Landroid/os/ConditionVariable;-><init>()V

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v1

    invoke-virtual {v1}, Lcom/app/framework/BlackBoxCore;->getHandler()Landroid/os/Handler;

    move-result-object v1

    new-instance v2, Lcom/ninja/engine/o0O0Oo0o;

    invoke-direct {v2, p0, p1, p2, v0}, Lcom/ninja/engine/o0O0Oo0o;-><init>(Lcom/app/framework/app/BActivityThread;Ljava/lang/String;Ljava/lang/String;Landroid/os/ConditionVariable;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    invoke-virtual {v0}, Landroid/os/ConditionVariable;->block()V

    goto :goto_0

    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/app/framework/app/BActivityThread;->createBindApplicationData(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    invoke-virtual {p0, p1, p2}, Lcom/app/framework/app/BActivityThread;->handleBindApplication(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public createJobService(Landroid/content/pm/ServiceInfo;)Landroid/app/job/JobService;
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    const-string v3, "google.android.location"

    const-string v4, "google.android.gms"

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/app/BActivityThread;->isInit()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object v0

    iget-object v5, v2, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    iget-object v6, v2, Landroid/content/pm/ServiceInfo;->processName:Ljava/lang/String;

    invoke-virtual {v0, v5, v6}, Lcom/app/framework/app/BActivityThread;->bindApplication(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    iget-object v0, v1, Lcom/app/framework/app/BActivityThread;->mBoundApplication:Lcom/app/framework/app/BActivityThread$AppBindData;

    iget-object v0, v0, Lcom/app/framework/app/BActivityThread$AppBindData;->info:Ljava/lang/Object;

    const-class v5, Lcom/ninja/engine/gR;

    const/4 v6, 0x0

    invoke-static {v5, v0, v6}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/gR;

    invoke-interface {v0}, Lcom/ninja/engine/gR;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    const/4 v5, 0x0

    :try_start_0
    iget-object v7, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    invoke-virtual {v0, v7}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/job/JobService;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v7

    iget-object v8, v2, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    const/4 v9, 0x3

    invoke-virtual {v7, v8, v9}, Landroid/content/Context;->createPackageContext(Ljava/lang/String;I)Landroid/content/Context;

    move-result-object v7

    const-class v8, Lcom/ninja/engine/ZM;

    invoke-static {v8, v7, v6}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/ninja/engine/ZM;

    invoke-interface {v8, v0}, Lcom/ninja/engine/ZM;->setOuterContext(Landroid/content/Context;)Ljava/lang/Void;

    const-class v8, Lcom/ninja/engine/oQ;

    invoke-static {v8, v0, v6}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v6

    move-object v10, v6

    check-cast v10, Lcom/ninja/engine/oQ;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v12

    iget-object v13, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object v6

    invoke-virtual {v6}, Lcom/app/framework/app/BActivityThread;->getActivityThread()Landroid/os/IBinder;

    move-result-object v14

    iget-object v15, v1, Lcom/app/framework/app/BActivityThread;->mInitialApplication:Landroid/app/Application;

    invoke-static {}, Lcom/ninja/engine/oOOo0o;->OooO00o()Lcom/ninja/engine/hQ;

    move-result-object v6

    invoke-interface {v6}, Lcom/ninja/engine/hQ;->getDefault()Landroid/os/IInterface;

    move-result-object v16

    move-object v11, v7

    invoke-interface/range {v10 .. v16}, Lcom/ninja/engine/oQ;->attach(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/String;Landroid/os/IBinder;Landroid/app/Application;Ljava/lang/Object;)Ljava/lang/Void;

    invoke-static {v7}, Lcom/app/framework/utils/compat/ContextCompat;->fix(Landroid/content/Context;)V

    invoke-virtual {v0}, Landroid/app/Service;->onCreate()V

    invoke-virtual {v0, v5}, Landroid/app/job/JobService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    iget-object v6, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    invoke-virtual {v6, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_2

    iget-object v2, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_2
    :goto_0
    return-object v5

    :catch_1
    move-exception v0

    goto :goto_1

    :catch_2
    move-exception v0

    goto :goto_3

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    iget-object v2, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    :goto_2
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    return-object v5

    :goto_3
    iget-object v6, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    invoke-virtual {v6, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_4

    iget-object v2, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_4

    :cond_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_2

    :cond_4
    :goto_4
    return-object v5
.end method

.method public createService(Landroid/content/pm/ServiceInfo;Landroid/os/IBinder;)Landroid/app/Service;
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    const-string v3, "google.android.location"

    const-string v4, "google.android.gms"

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/app/BActivityThread;->isInit()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object v0

    iget-object v5, v2, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    iget-object v6, v2, Landroid/content/pm/ServiceInfo;->processName:Ljava/lang/String;

    invoke-virtual {v0, v5, v6}, Lcom/app/framework/app/BActivityThread;->bindApplication(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    iget-object v0, v1, Lcom/app/framework/app/BActivityThread;->mBoundApplication:Lcom/app/framework/app/BActivityThread$AppBindData;

    iget-object v0, v0, Lcom/app/framework/app/BActivityThread$AppBindData;->info:Ljava/lang/Object;

    const-class v5, Lcom/ninja/engine/gR;

    const/4 v6, 0x0

    invoke-static {v5, v0, v6}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/gR;

    invoke-interface {v0}, Lcom/ninja/engine/gR;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    const/4 v5, 0x0

    :try_start_0
    iget-object v7, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    invoke-virtual {v0, v7}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Service;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v7

    iget-object v8, v2, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    const/4 v9, 0x3

    invoke-virtual {v7, v8, v9}, Landroid/content/Context;->createPackageContext(Ljava/lang/String;I)Landroid/content/Context;

    move-result-object v7

    const-class v8, Lcom/ninja/engine/ZM;

    invoke-static {v8, v7, v6}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/ninja/engine/ZM;

    invoke-interface {v8, v0}, Lcom/ninja/engine/ZM;->setOuterContext(Landroid/content/Context;)Ljava/lang/Void;

    const-class v8, Lcom/ninja/engine/oQ;

    invoke-static {v8, v0, v6}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v6

    move-object v10, v6

    check-cast v10, Lcom/ninja/engine/oQ;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v12

    iget-object v13, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    iget-object v15, v1, Lcom/app/framework/app/BActivityThread;->mInitialApplication:Landroid/app/Application;

    invoke-static {}, Lcom/ninja/engine/oOOo0o;->OooO00o()Lcom/ninja/engine/hQ;

    move-result-object v6

    invoke-interface {v6}, Lcom/ninja/engine/hQ;->getDefault()Landroid/os/IInterface;

    move-result-object v16

    move-object v11, v7

    move-object/from16 v14, p2

    invoke-interface/range {v10 .. v16}, Lcom/ninja/engine/oQ;->attach(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/String;Landroid/os/IBinder;Landroid/app/Application;Ljava/lang/Object;)Ljava/lang/Void;

    invoke-static {v7}, Lcom/app/framework/utils/compat/ContextCompat;->fix(Landroid/content/Context;)V

    invoke-virtual {v0}, Landroid/app/Service;->onCreate()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    iget-object v6, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    invoke-virtual {v6, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_2

    iget-object v2, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_2
    :goto_0
    return-object v5

    :catch_1
    move-exception v0

    goto :goto_1

    :catch_2
    move-exception v0

    goto :goto_3

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    iget-object v2, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    :goto_2
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    return-object v5

    :goto_3
    iget-object v6, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    invoke-virtual {v6, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_4

    iget-object v2, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_4

    :cond_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_2

    :cond_4
    :goto_4
    return-object v5
.end method

.method public finishActivity(Landroid/os/IBinder;)V
    .locals 2

    iget-object v0, p0, Lcom/app/framework/app/BActivityThread;->mH:Landroid/os/Handler;

    new-instance v1, Lcom/ninja/engine/o0OooO0;

    invoke-direct {v1, p1}, Lcom/ninja/engine/o0OooO0;-><init>(Landroid/os/IBinder;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public getActivityThread()Landroid/os/IBinder;
    .locals 3

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/oOoOoooo;

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOoOoooo;

    invoke-interface {v0}, Lcom/ninja/engine/oOoOoooo;->getApplicationThread()Landroid/os/IBinder;

    move-result-object v0

    return-object v0
.end method

.method public getPackageInfo()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/app/framework/app/BActivityThread;->mBoundApplication:Lcom/app/framework/app/BActivityThread$AppBindData;

    iget-object v0, v0, Lcom/app/framework/app/BActivityThread$AppBindData;->info:Ljava/lang/Object;

    return-object v0
.end method

.method public declared-synchronized handleBindApplication(Ljava/lang/String;Ljava/lang/String;)V
    .locals 9

    monitor-enter p0

    :try_start_0
    invoke-virtual {p0}, Lcom/app/framework/app/BActivityThread;->isInit()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    invoke-static {}, Lcom/app/framework/core/CrashHandler;->create()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    :try_start_2
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getUserId()I

    move-result v1

    const/16 v2, 0x8

    invoke-virtual {v0, p1, v2, v1}, Lcom/app/framework/fake/frameworks/BPackageManager;->getPackageInfo(Ljava/lang/String;II)Landroid/content/pm/PackageInfo;

    move-result-object v0

    iget-object v1, v0, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    iget-object v2, v0, Landroid/content/pm/PackageInfo;->providers:[Landroid/content/pm/ProviderInfo;

    const/4 v3, 0x0

    if-nez v2, :cond_1

    new-array v2, v3, [Landroid/content/pm/ProviderInfo;

    iput-object v2, v0, Landroid/content/pm/PackageInfo;->providers:[Landroid/content/pm/ProviderInfo;

    goto :goto_0

    :catchall_1
    move-exception p1

    goto/16 :goto_5

    :cond_1
    :goto_0
    iget-object v2, p0, Lcom/app/framework/app/BActivityThread;->mProviders:Ljava/util/List;

    iget-object v0, v0, Landroid/content/pm/PackageInfo;->providers:[Landroid/content/pm/ProviderInfo;

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v2, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v0

    const-class v2, Lcom/ninja/engine/oOoOoooo;

    invoke-static {v2, v0, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOoOoooo;

    invoke-interface {v0}, Lcom/ninja/engine/oOoOoooo;->mBoundApplication()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v1}, Lcom/app/framework/app/BActivityThread;->createPackageContext(Landroid/content/pm/ApplicationInfo;)Landroid/content/Context;

    move-result-object v2

    const-class v4, Lcom/ninja/engine/ZM;

    invoke-static {v4, v2, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ninja/engine/ZM;

    invoke-interface {v4}, Lcom/ninja/engine/ZM;->mPackageInfo()Ljava/lang/Object;

    move-result-object v4

    const-class v5, Lcom/ninja/engine/gR;

    invoke-static {v5, v4, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/gR;

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v5, v6}, Lcom/ninja/engine/gR;->_set_mSecurityViolation(Ljava/lang/Object;)V

    const-class v5, Lcom/ninja/engine/gR;

    invoke-static {v5, v4, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/gR;

    invoke-interface {v5, v1}, Lcom/ninja/engine/gR;->_set_mApplicationInfo(Ljava/lang/Object;)V

    iget v5, v1, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    const/16 v6, 0x9

    if-ge v5, v6, :cond_2

    new-instance v6, Landroid/os/StrictMode$ThreadPolicy$Builder;

    invoke-static {}, Landroid/os/StrictMode;->getThreadPolicy()Landroid/os/StrictMode$ThreadPolicy;

    move-result-object v7

    invoke-direct {v6, v7}, Landroid/os/StrictMode$ThreadPolicy$Builder;-><init>(Landroid/os/StrictMode$ThreadPolicy;)V

    invoke-virtual {v6}, Landroid/os/StrictMode$ThreadPolicy$Builder;->permitNetwork()Landroid/os/StrictMode$ThreadPolicy$Builder;

    move-result-object v6

    invoke-virtual {v6}, Landroid/os/StrictMode$ThreadPolicy$Builder;->build()Landroid/os/StrictMode$ThreadPolicy;

    move-result-object v6

    invoke-static {v6}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    :cond_2
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v7, 0x18

    if-lt v6, v7, :cond_3

    if-ge v5, v7, :cond_3

    invoke-static {}, Lcom/app/framework/utils/compat/StrictModeCompat;->disableDeathOnFileUriExposure()Z

    :cond_3
    const/16 v5, 0x1c

    if-lt v6, v5, :cond_4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getUserId()I

    move-result v7

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, ":"

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, ":"

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/ninja/engine/o0O0OOoo;->OooO00o(Ljava/lang/String;)V

    :cond_4
    invoke-static {p2, v1}, Lcom/app/framework/core/env/VirtualRuntime;->setupRuntime(Ljava/lang/String;Landroid/content/pm/ApplicationInfo;)V

    const-class v5, Lcom/ninja/engine/qQ;

    const/4 v7, 0x0

    invoke-static {v5, v7, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/qQ;

    invoke-interface {v5}, Lcom/ninja/engine/qQ;->getRuntime()Ljava/lang/Object;

    move-result-object v5

    const-class v8, Lcom/ninja/engine/VP;

    invoke-static {v8, v5, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/VP;

    iget v8, v1, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    invoke-interface {v5, v8}, Lcom/ninja/engine/VP;->setTargetSdkVersion(I)Ljava/lang/Void;

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isS()Z

    move-result v5

    if-eqz v5, :cond_5

    const-class v5, Lcom/ninja/engine/Ua;

    invoke-static {v5, v7, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/Ua;

    iget v8, v1, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    invoke-interface {v5, v8}, Lcom/ninja/engine/Ua;->setTargetSdkVersion(I)Ljava/lang/Void;

    :cond_5
    invoke-static {v6}, Lcom/app/framework/core/NativeCore;->init(I)V

    invoke-static {}, Lcom/app/framework/core/IOCore;->get()Lcom/app/framework/core/IOCore;

    move-result-object v5

    invoke-virtual {v5, v2}, Lcom/app/framework/core/IOCore;->enableRedirect(Landroid/content/Context;)V

    new-instance v5, Lcom/app/framework/app/BActivityThread$AppBindData;

    invoke-direct {v5}, Lcom/app/framework/app/BActivityThread$AppBindData;-><init>()V

    iput-object v1, v5, Lcom/app/framework/app/BActivityThread$AppBindData;->appInfo:Landroid/content/pm/ApplicationInfo;

    iput-object p2, v5, Lcom/app/framework/app/BActivityThread$AppBindData;->processName:Ljava/lang/String;

    iput-object v4, v5, Lcom/app/framework/app/BActivityThread$AppBindData;->info:Ljava/lang/Object;

    iget-object v1, p0, Lcom/app/framework/app/BActivityThread;->mProviders:Ljava/util/List;

    iput-object v1, v5, Lcom/app/framework/app/BActivityThread$AppBindData;->providers:Ljava/util/List;

    const-class v1, Lcom/ninja/engine/oO0oOO0;

    invoke-static {v1, v0, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oO0oOO0;

    new-instance v1, Landroid/content/ComponentName;

    iget-object v6, v5, Lcom/app/framework/app/BActivityThread$AppBindData;->appInfo:Landroid/content/pm/ApplicationInfo;

    iget-object v6, v6, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    const-class v8, Landroid/app/Instrumentation;

    invoke-virtual {v8}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v8

    invoke-direct {v1, v6, v8}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lcom/ninja/engine/oO0oOO0;->_set_instrumentationName(Ljava/lang/Object;)V

    iget-object v1, v5, Lcom/app/framework/app/BActivityThread$AppBindData;->appInfo:Landroid/content/pm/ApplicationInfo;

    invoke-interface {v0, v1}, Lcom/ninja/engine/oO0oOO0;->_set_appInfo(Ljava/lang/Object;)V

    iget-object v1, v5, Lcom/app/framework/app/BActivityThread$AppBindData;->info:Ljava/lang/Object;

    invoke-interface {v0, v1}, Lcom/ninja/engine/oO0oOO0;->_set_info(Ljava/lang/Object;)V

    iget-object v1, v5, Lcom/app/framework/app/BActivityThread$AppBindData;->processName:Ljava/lang/String;

    invoke-interface {v0, v1}, Lcom/ninja/engine/oO0oOO0;->_set_processName(Ljava/lang/Object;)V

    iget-object v1, v5, Lcom/app/framework/app/BActivityThread$AppBindData;->providers:Ljava/util/List;

    invoke-interface {v0, v1}, Lcom/ninja/engine/oO0oOO0;->_set_providers(Ljava/lang/Object;)V

    iput-object v5, p0, Lcom/app/framework/app/BActivityThread;->mBoundApplication:Lcom/app/framework/app/BActivityThread$AppBindData;

    const-class v0, Lcom/ninja/engine/oOoo0000;

    invoke-static {v0}, Lcom/ninja/engine/o0oo0ooo;->classReady(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object v0

    if-eqz v0, :cond_6

    const-string v0, "AndroidNSSP"

    invoke-static {v0}, Ljava/security/Security;->removeProvider(Ljava/lang/String;)V

    const-class v0, Lcom/ninja/engine/oo0OoO0;

    invoke-static {v0, v7, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oo0OoO0;

    invoke-interface {v0, v2}, Lcom/ninja/engine/oo0OoO0;->install(Landroid/content/Context;)Ljava/lang/Void;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_6
    :try_start_3
    invoke-direct {p0, p1, p2, v2}, Lcom/app/framework/app/BActivityThread;->onBeforeCreateApplication(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    const-class v0, Lcom/ninja/engine/gR;

    invoke-static {v0, v4, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/gR;

    invoke-interface {v0, v3, v7}, Lcom/ninja/engine/gR;->makeApplication(ZLandroid/app/Instrumentation;)Landroid/app/Application;

    move-result-object v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_1

    :catch_0
    nop

    move-object v0, v7

    :goto_1
    if-nez v0, :cond_8

    :try_start_5
    const-class v1, Lcom/ninja/engine/gR;

    invoke-static {v1, v4, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/gR;

    const/4 v4, 0x1

    invoke-interface {v1, v4, v7}, Lcom/ninja/engine/gR;->makeApplication(ZLandroid/app/Instrumentation;)Landroid/app/Application;

    move-result-object v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    goto :goto_2

    :catch_1
    nop

    :goto_2
    if-nez v0, :cond_8

    :try_start_6
    move-object v0, v2

    check-cast v0, Landroid/app/Application;

    if-eqz v0, :cond_7

    goto :goto_3

    :cond_7
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "Unable to create application context"

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :catch_2
    move-exception p1

    :try_start_7
    new-instance p2, Ljava/lang/RuntimeException;

    const-string v0, "Unable to makeApplication - all fallback attempts failed"

    invoke-direct {p2, v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    :catch_3
    move-exception p1

    goto :goto_4

    :cond_8
    :goto_3
    iput-object v0, p0, Lcom/app/framework/app/BActivityThread;->mInitialApplication:Landroid/app/Application;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v1

    const-class v2, Lcom/ninja/engine/oOoOoooo;

    invoke-static {v2, v1, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOoOoooo;

    iget-object v2, p0, Lcom/app/framework/app/BActivityThread;->mInitialApplication:Landroid/app/Application;

    invoke-interface {v1, v2}, Lcom/ninja/engine/oOoOoooo;->_set_mInitialApplication(Ljava/lang/Object;)V

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v1

    const-class v2, Lcom/ninja/engine/oOoOoooo;

    invoke-static {v2, v1, v3}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOoOoooo;

    invoke-interface {v1}, Lcom/ninja/engine/oOoOoooo;->getSystemContext()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-static {v1}, Lcom/app/framework/utils/compat/ContextCompat;->fix(Landroid/content/Context;)V

    iget-object v1, p0, Lcom/app/framework/app/BActivityThread;->mInitialApplication:Landroid/app/Application;

    invoke-static {v1}, Lcom/app/framework/utils/compat/ContextCompat;->fix(Landroid/content/Context;)V

    iget-object v1, v5, Lcom/app/framework/app/BActivityThread$AppBindData;->providers:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    iget-object v1, p0, Lcom/app/framework/app/BActivityThread;->mInitialApplication:Landroid/app/Application;

    iget-object v2, v5, Lcom/app/framework/app/BActivityThread$AppBindData;->processName:Ljava/lang/String;

    iget-object v3, v5, Lcom/app/framework/app/BActivityThread$AppBindData;->providers:Ljava/util/List;

    invoke-direct {p0, v1, v2, v3}, Lcom/app/framework/app/BActivityThread;->installProviders(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)V

    invoke-direct {p0, p1, p2, v0}, Lcom/app/framework/app/BActivityThread;->onBeforeApplicationOnCreate(Ljava/lang/String;Ljava/lang/String;Landroid/app/Application;)V

    invoke-static {}, Lcom/app/framework/fake/delegate/AppInstrumentation;->get()Lcom/app/framework/fake/delegate/AppInstrumentation;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/app/framework/fake/delegate/AppInstrumentation;->callApplicationOnCreate(Landroid/app/Application;)V

    invoke-direct {p0, p1, p2, v0}, Lcom/app/framework/app/BActivityThread;->onAfterApplicationOnCreate(Ljava/lang/String;Ljava/lang/String;Landroid/app/Application;)V

    invoke-static {}, Lcom/app/framework/fake/hook/HookManager;->get()Lcom/app/framework/fake/hook/HookManager;

    move-result-object p1

    const-class p2, Lcom/app/framework/fake/service/HCallbackProxy;

    invoke-virtual {p1, p2}, Lcom/app/framework/fake/hook/HookManager;->checkEnv(Ljava/lang/Class;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_3
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    monitor-exit p0

    return-void

    :goto_4
    :try_start_8
    new-instance p2, Ljava/lang/RuntimeException;

    const-string v0, "Unable to makeApplication"

    invoke-direct {p2, v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    :goto_5
    monitor-exit p0

    throw p1
.end method

.method public handleNewIntent(Landroid/os/IBinder;Landroid/content/Intent;)V
    .locals 2

    iget-object v0, p0, Lcom/app/framework/app/BActivityThread;->mH:Landroid/os/Handler;

    new-instance v1, Lcom/ninja/engine/o0O0Oo0O;

    invoke-direct {v1, p2, p1}, Lcom/ninja/engine/o0O0Oo0O;-><init>(Landroid/content/Intent;Landroid/os/IBinder;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public initProcess(Lcom/app/framework/entity/AppConfig;)V
    .locals 4

    const-string v0, "reject init process: "

    sget-object v1, Lcom/app/framework/app/BActivityThread;->mConfigLock:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, Lcom/app/framework/app/BActivityThread;->mAppConfig:Lcom/app/framework/entity/AppConfig;

    if-eqz v2, :cond_1

    iget-object v2, v2, Lcom/app/framework/entity/AppConfig;->packageName:Ljava/lang/String;

    iget-object v3, p1, Lcom/app/framework/entity/AppConfig;->packageName:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance v2, Ljava/lang/RuntimeException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, Lcom/app/framework/entity/AppConfig;->processName:Ljava/lang/String;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ", this process is : "

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lcom/app/framework/app/BActivityThread;->mAppConfig:Lcom/app/framework/entity/AppConfig;

    iget-object p1, p1, Lcom/app/framework/entity/AppConfig;->processName:Ljava/lang/String;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v2

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_0
    iput-object p1, p0, Lcom/app/framework/app/BActivityThread;->mAppConfig:Lcom/app/framework/entity/AppConfig;

    invoke-virtual {p0}, Lcom/app/framework/core/IBActivityThread$Stub;->asBinder()Landroid/os/IBinder;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    new-instance v0, Lcom/app/framework/app/BActivityThread$1;

    invoke-direct {v0, p0, p1}, Lcom/app/framework/app/BActivityThread$1;-><init>(Lcom/app/framework/app/BActivityThread;Landroid/os/IBinder;)V

    const/4 v2, 0x0

    invoke-interface {p1, v0, v2}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catch_0
    move-exception p1

    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_1
    monitor-exit v1

    return-void

    :goto_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public isInit()Z
    .locals 1

    iget-object v0, p0, Lcom/app/framework/app/BActivityThread;->mBoundApplication:Lcom/app/framework/app/BActivityThread$AppBindData;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public loadXposed(Landroid/content/Context;)V
    .locals 2

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppPackageName()Ljava/lang/String;

    move-result-object p1

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppProcessName()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {}, Lcom/app/framework/fake/frameworks/BXposedManager;->get()Lcom/app/framework/fake/frameworks/BXposedManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/app/framework/fake/frameworks/BXposedManager;->isXPEnable()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    invoke-static {}, Lcom/app/framework/fake/frameworks/BXposedManager;->get()Lcom/app/framework/fake/frameworks/BXposedManager;

    move-result-object p1

    invoke-virtual {p1}, Lcom/app/framework/fake/frameworks/BXposedManager;->getInstalledModules()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/app/framework/entity/pm/InstalledModule;

    iget-boolean v0, v0, Lcom/app/framework/entity/pm/InstalledModule;->enable:Z

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object p1

    invoke-virtual {p1}, Lcom/app/framework/BlackBoxCore;->isHideXposed()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-static {}, Lcom/app/framework/core/NativeCore;->hideXposed()V

    :cond_1
    return-void
.end method

.method public peekService(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1

    invoke-static {}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->get()Lcom/app/framework/app/dispatcher/AppServiceDispatcher;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->peekService(Landroid/content/Intent;)Landroid/os/IBinder;

    move-result-object p1

    return-object p1
.end method

.method public restartJobService(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public scheduleReceiver(Lcom/app/framework/entity/am/ReceiverData;)V
    .locals 2

    invoke-virtual {p0}, Lcom/app/framework/app/BActivityThread;->isInit()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/app/framework/app/BActivityThread;->bindApplication()V

    :cond_0
    iget-object v0, p0, Lcom/app/framework/app/BActivityThread;->mH:Landroid/os/Handler;

    new-instance v1, Lcom/ninja/engine/o0O0Oo0;

    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/o0O0Oo0;-><init>(Lcom/app/framework/app/BActivityThread;Lcom/app/framework/entity/am/ReceiverData;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public stopService(Landroid/content/Intent;)V
    .locals 1

    invoke-static {}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->get()Lcom/app/framework/app/dispatcher/AppServiceDispatcher;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->stopService(Landroid/content/Intent;)V

    return-void
.end method
