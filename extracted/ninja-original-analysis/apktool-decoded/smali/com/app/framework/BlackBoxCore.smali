.class public Lcom/app/framework/BlackBoxCore;
.super Lcom/app/framework/app/configuration/ClientConfiguration;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "StaticFieldLeak",
        "NewApi"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/BlackBoxCore$ProcessType;
    }
.end annotation


# static fields
.field private static final ANR_HEARTBEAT_MS:J = 0x3e8L

.field private static final ANR_POLL_MS:J = 0x7d0L

.field private static final ANR_TIMEOUT_MS:J = 0x2710L

.field private static final SERVICE_INIT_TIMEOUT_MS:J = 0x2710L

.field public static final TAG:Ljava/lang/String; = "BlackBoxCore"

.field private static volatile sAnrWatchdogStarted:Z

.field private static final sBlackBoxCore:Lcom/app/framework/BlackBoxCore;

.field private static sContext:Landroid/content/Context;

.field private static volatile sCrashHandlerInstalled:Z

.field private static volatile sLogcatUploadUrl:Ljava/lang/String;

.field private static volatile sStartupLogcatBootstrapDone:Z


# instance fields
.field private volatile mAnrReported:Z

.field private final mAppLifecycleCallbacks:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/app/framework/app/configuration/AppLifecycleCallback;",
            ">;"
        }
    .end annotation
.end field

.field private mClientConfiguration:Lcom/app/framework/app/configuration/ClientConfiguration;

.field private mCurrentAppPackage:Ljava/lang/String;

.field private mCurrentAppUid:I

.field private volatile mCurrentLogcatFile:Ljava/io/File;

.field private mExceptionHandler:Ljava/lang/Thread$UncaughtExceptionHandler;

.field private final mHandler:Landroid/os/Handler;

.field private final mHostUid:I

.field private final mHostUserId:I

.field private mIsSandboxedEnvironment:Z

.field private mLastServiceInitAttempt:J

.field private volatile mLogcatProcess:Ljava/lang/Process;

.field private volatile mMainThreadHeartbeatMs:J

.field private mProcessType:Lcom/app/framework/BlackBoxCore$ProcessType;

.field private final mServiceAvailableCallbacks:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field

.field private final mServiceCallbackLock:Ljava/lang/Object;

.field private final mServices:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroid/os/IBinder;",
            ">;"
        }
    .end annotation
.end field

.field private mServicesInitialized:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/app/framework/BlackBoxCore;

    invoke-direct {v0}, Lcom/app/framework/BlackBoxCore;-><init>()V

    sput-object v0, Lcom/app/framework/BlackBoxCore;->sBlackBoxCore:Lcom/app/framework/BlackBoxCore;

    :try_start_0
    invoke-static {}, Lcom/app/framework/utils/SimpleCrashFix;->installSimpleFix()V

    invoke-static {}, Lcom/app/framework/utils/StackTraceFilter;->install()V

    invoke-static {}, Lcom/app/framework/utils/SocialMediaAppCrashPrevention;->initialize()V

    invoke-static {}, Lcom/app/framework/utils/DexCrashPrevention;->initialize()V

    invoke-static {}, Lcom/app/framework/utils/NativeCrashPrevention;->initialize()V

    invoke-static {}, Lcom/app/framework/utils/CrashMonitor;->initialize()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    invoke-direct {p0}, Lcom/app/framework/app/configuration/ClientConfiguration;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/app/framework/BlackBoxCore;->mServices:Ljava/util/Map;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/app/framework/BlackBoxCore;->mAppLifecycleCallbacks:Ljava/util/List;

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lcom/app/framework/BlackBoxCore;->mHandler:Landroid/os/Handler;

    invoke-static {}, Landroid/os/Process;->myUid()I

    move-result v0

    iput v0, p0, Lcom/app/framework/BlackBoxCore;->mHostUid:I

    const-class v0, Lcom/ninja/engine/FM;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/FM;

    invoke-interface {v0}, Lcom/ninja/engine/FM;->myUserId()Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iput v0, p0, Lcom/app/framework/BlackBoxCore;->mHostUserId:I

    iput-boolean v2, p0, Lcom/app/framework/BlackBoxCore;->mServicesInitialized:Z

    const-wide/16 v3, 0x0

    iput-wide v3, p0, Lcom/app/framework/BlackBoxCore;->mLastServiceInitAttempt:J

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/app/framework/BlackBoxCore;->mServiceAvailableCallbacks:Ljava/util/List;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/app/framework/BlackBoxCore;->mServiceCallbackLock:Ljava/lang/Object;

    const/4 v0, -0x1

    iput v0, p0, Lcom/app/framework/BlackBoxCore;->mCurrentAppUid:I

    iput-object v1, p0, Lcom/app/framework/BlackBoxCore;->mCurrentAppPackage:Ljava/lang/String;

    iput-boolean v2, p0, Lcom/app/framework/BlackBoxCore;->mIsSandboxedEnvironment:Z

    return-void
.end method

.method public static bridge synthetic OooO(Lcom/app/framework/BlackBoxCore;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->isBlackProcessRunning()Z

    move-result p0

    return p0
.end method

.method public static synthetic OooO00o(Lcom/app/framework/BlackBoxCore;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/app/framework/BlackBoxCore;->lambda$startAnrWatchdog$2(Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic OooO0O0(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/app/framework/BlackBoxCore;->lambda$setLogcatUploadUrl$0(Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic OooO0OO(Lcom/app/framework/BlackBoxCore;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->lambda$startLogcat$1()V

    return-void
.end method

.method public static synthetic OooO0Oo(Lcom/app/framework/BlackBoxCore;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/app/framework/BlackBoxCore;->lambda$bootstrapStartupLogcatCapture$3(Landroid/content/Context;)V

    return-void
.end method

.method public static bridge synthetic OooO0o(Lcom/app/framework/BlackBoxCore;)Lcom/app/framework/app/configuration/ClientConfiguration;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/app/framework/BlackBoxCore;->mClientConfiguration:Lcom/app/framework/app/configuration/ClientConfiguration;

    return-object p0
.end method

.method public static synthetic OooO0o0(Lcom/app/framework/BlackBoxCore;Landroid/content/Context;Ljava/lang/Thread$UncaughtExceptionHandler;Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/app/framework/BlackBoxCore;->lambda$installCrashUploadHandler$4(Landroid/content/Context;Ljava/lang/Thread$UncaughtExceptionHandler;Ljava/lang/Thread;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static bridge synthetic OooO0oO(Lcom/app/framework/BlackBoxCore;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/app/framework/BlackBoxCore;->mHandler:Landroid/os/Handler;

    return-object p0
.end method

.method public static bridge synthetic OooO0oo(Lcom/app/framework/BlackBoxCore;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/app/framework/BlackBoxCore;->mMainThreadHeartbeatMs:J

    return-void
.end method

.method public static bridge synthetic OooOO0(Lcom/app/framework/BlackBoxCore;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->refreshProcessContext()V

    return-void
.end method

.method public static bridge synthetic OooOO0O(Lcom/app/framework/BlackBoxCore;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->refreshServerProcessContext()V

    return-void
.end method

.method public static bridge synthetic OooOO0o(Lcom/app/framework/BlackBoxCore;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->startBlackProcess()V

    return-void
.end method

.method public static bridge synthetic OooOOO(Lcom/app/framework/BlackBoxCore;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->tryAlternativeStartupMethods()V

    return-void
.end method

.method public static bridge synthetic OooOOO0(Lcom/app/framework/BlackBoxCore;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->tryAlternativeServerStartupMethods()V

    return-void
.end method

.method private appendAnrInfo(Ljava/io/File;J)V
    .locals 8

    const-string v0, "\n"

    const-string v1, "Main thread state: "

    const-string v2, "Main thread name: "

    const-string v3, "Main thread stalled ms: "

    const-string v4, "Time: "

    :try_start_0
    new-instance v5, Ljava/io/FileWriter;

    const/4 v6, 0x1

    invoke-direct {v5, p1, v6}, Ljava/io/FileWriter;-><init>(Ljava/io/File;Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    const-string p1, "\n\n=== POTENTIAL ANR DETECTED ===\n"

    invoke-virtual {v5, p1}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    new-instance v4, Ljava/text/SimpleDateFormat;

    const-string v6, "yyyy-MM-dd HH:mm:ss"

    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v4, v6, v7}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v6, Ljava/util/Date;

    invoke-direct {v6}, Ljava/util/Date;-><init>()V

    invoke-virtual {v4, v6}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v5, p1}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v5, p1}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v5, p2}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v5, p2}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    const-string p2, "Main thread stack:\n"

    invoke-virtual {v5, p2}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Thread;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object p1

    array-length p2, p1

    const/4 p3, 0x0

    :goto_0
    if-ge p3, p2, :cond_0

    aget-object v1, p1, p3

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "    at "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StackTraceElement;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v5, v1}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    add-int/lit8 p3, p3, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const-string p1, "==============================\n"

    invoke-virtual {v5, p1}, Ljava/io/Writer;->write(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v5}, Ljava/io/Writer;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_4

    :catch_0
    move-exception p1

    goto :goto_3

    :goto_1
    :try_start_3
    invoke-virtual {v5}, Ljava/io/Writer;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p2

    :try_start_4
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_4
    return-void
.end method

.method private appendCrashInfo(Ljava/io/File;Ljava/lang/Throwable;)V
    .locals 4

    const-string v0, "Time: "

    :try_start_0
    new-instance v1, Ljava/io/FileWriter;

    const/4 v2, 0x1

    invoke-direct {v1, p1, v2}, Ljava/io/FileWriter;-><init>(Ljava/io/File;Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    const-string p1, "\n\n=== CRASH DETECTED ===\n"

    invoke-virtual {v1, p1}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v2, "yyyy-MM-dd HH:mm:ss"

    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v0, v2, v3}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v2, Ljava/util/Date;

    invoke-direct {v2}, Ljava/util/Date;-><init>()V

    invoke-virtual {v0, v2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\n"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    new-instance p1, Ljava/io/StringWriter;

    invoke-direct {p1}, Ljava/io/StringWriter;-><init>()V

    new-instance v0, Ljava/io/PrintWriter;

    invoke-direct {v0, p1}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    invoke-virtual {p2, v0}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintWriter;)V

    invoke-virtual {p1}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    const-string p1, "======================\n"

    invoke-virtual {v1, p1}, Ljava/io/Writer;->write(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v1}, Ljava/io/Writer;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_1

    :catchall_0
    move-exception p1

    :try_start_3
    invoke-virtual {v1}, Ljava/io/Writer;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception p2

    :try_start_4
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_2
    return-void
.end method

.method private bootstrapStartupLogcatCapture(Landroid/content/Context;)V
    .locals 2

    if-eqz p1, :cond_1

    sget-boolean v0, Lcom/app/framework/BlackBoxCore;->sStartupLogcatBootstrapDone:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    sput-boolean v0, Lcom/app/framework/BlackBoxCore;->sStartupLogcatBootstrapDone:Z

    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcom/ninja/engine/o0OOo0o;

    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/o0OOo0o;-><init>(Lcom/app/framework/BlackBoxCore;Landroid/content/Context;)V

    const-string p1, "StartupLogcatBootstrap"

    invoke-direct {v0, v1, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :cond_1
    :goto_0
    return-void
.end method

.method private cleanStalePendingLogcats(Landroid/content/Context;)V
    .locals 8

    :try_start_0
    new-instance v0, Ljava/io/File;

    invoke-virtual {p1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object p1

    const-string v1, "logcat_pending"

    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object p1

    if-nez p1, :cond_1

    return-void

    :cond_1
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_3

    aget-object v2, p1, v1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-virtual {v2}, Ljava/io/File;->lastModified()J

    move-result-wide v5

    sub-long/2addr v3, v5

    const-wide/32 v5, 0xa4cb800

    cmp-long v7, v3, v5

    if-lez v7, :cond_2

    invoke-virtual {v2}, Ljava/io/File;->delete()Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_3
    return-void
.end method

.method private createFallbackService(Ljava/lang/String;)Landroid/os/IBinder;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public static currentActivityThread()Lcom/app/framework/app/BActivityThread;
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private dumpLogcatSnapshot(Ljava/io/File;)V
    .locals 4

    if-nez p1, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v0

    const-string v1, "logcat -d"

    invoke-virtual {v0, v1}, Ljava/lang/Runtime;->exec(Ljava/lang/String;)Ljava/lang/Process;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    new-instance v1, Ljava/io/FileOutputStream;

    const/4 v2, 0x1

    invoke-direct {v1, p1, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const/16 p1, 0x1000

    :try_start_2
    new-array p1, p1, [B

    :goto_0
    invoke-virtual {v0, p1}, Ljava/io/InputStream;->read([B)I

    move-result v2

    const/4 v3, -0x1

    if-eq v2, v3, :cond_1

    const/4 v3, 0x0

    invoke-virtual {v1, p1, v3, v2}, Ljava/io/FileOutputStream;->write([BII)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :try_start_3
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    goto :goto_6

    :catch_0
    move-exception p1

    goto :goto_5

    :catchall_1
    move-exception p1

    goto :goto_3

    :goto_1
    :try_start_5
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception v1

    :try_start_6
    invoke-virtual {p1, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :goto_3
    if-eqz v0, :cond_2

    :try_start_7
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    goto :goto_4

    :catchall_3
    move-exception v0

    :try_start_8
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_2
    :goto_4
    throw p1
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0

    :goto_5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_6
    return-void
.end method

.method public static ensureActivityContext(Landroid/app/Activity;)V
    .locals 0

    :try_start_0
    invoke-static {p0}, Lcom/app/framework/app/BActivityThread;->ensureActivityContext(Landroid/app/Activity;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method private static ensureProperInitialization()V
    .locals 1

    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-static {v0}, Lcom/app/framework/core/NativeCore;->init(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3

    :goto_0
    :try_start_2
    invoke-static {}, Lcom/app/framework/core/system/ServiceManager;->initVirtualManagers()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_1

    :catch_1
    move-exception v0

    :try_start_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    :goto_1
    :try_start_4
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->hookActivityThread()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_2

    :catch_2
    move-exception v0

    :try_start_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    :catch_3
    :goto_2
    return-void
.end method

.method public static get()Lcom/app/framework/BlackBoxCore;
    .locals 1

    sget-object v0, Lcom/app/framework/BlackBoxCore;->sBlackBoxCore:Lcom/app/framework/BlackBoxCore;

    return-object v0
.end method

.method private getAlternativeContext()Landroid/content/Context;
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v0, :cond_0

    return-object v0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public static getAppConfig()Lcom/app/framework/entity/AppConfig;
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public static getAppPackageName()Ljava/lang/String;
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppPackageName()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public static getAppPid()I
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppPid()I

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return v0

    :catch_0
    const/4 v0, -0x1

    return v0
.end method

.method public static getAppProcessName()Ljava/lang/String;
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppProcessName()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public static getApplication()Landroid/app/Application;
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getApplication()Landroid/app/Application;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public static getBActivityManager()Lcom/app/framework/fake/frameworks/BActivityManager;
    .locals 1

    invoke-static {}, Lcom/app/framework/fake/frameworks/BActivityManager;->get()Lcom/app/framework/fake/frameworks/BActivityManager;

    move-result-object v0

    return-object v0
.end method

.method public static getBJobManager()Lcom/app/framework/fake/frameworks/BJobManager;
    .locals 1

    invoke-static {}, Lcom/app/framework/fake/frameworks/BJobManager;->get()Lcom/app/framework/fake/frameworks/BJobManager;

    move-result-object v0

    return-object v0
.end method

.method public static getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;
    .locals 1

    invoke-static {}, Lcom/app/framework/fake/frameworks/BPackageManager;->get()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    return-object v0
.end method

.method public static getBStorageManager()Lcom/app/framework/fake/frameworks/BStorageManager;
    .locals 1

    invoke-static {}, Lcom/app/framework/fake/frameworks/BStorageManager;->get()Lcom/app/framework/fake/frameworks/BStorageManager;

    move-result-object v0

    return-object v0
.end method

.method public static getBUid()I
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getBUid()I

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return v0

    :catch_0
    const/4 v0, -0x1

    return v0
.end method

.method public static getCallingBUid()I
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getCallingBUid()I

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return v0

    :catch_0
    const/4 v0, -0x1

    return v0
.end method

.method public static getContext()Landroid/content/Context;
    .locals 1

    sget-object v0, Lcom/app/framework/BlackBoxCore;->sContext:Landroid/content/Context;

    return-object v0
.end method

.method private getDeviceId(Landroid/content/Context;)Ljava/lang/String;
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "HardwareIds"
        }
    .end annotation

    :try_start_0
    const-string v0, "com.ninja.engine.IT"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "getUID"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v0, v2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-nez v1, :cond_0

    return-object v0

    :catch_0
    :cond_0
    :try_start_1
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p1

    const-string v0, "android_id"

    invoke-static {p1, v0}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    if-nez v0, :cond_1

    return-object p1

    :catch_1
    :cond_1
    const-string p1, "unknown_device"

    return-object p1
.end method

.method public static getHostPkg()Ljava/lang/String;
    .locals 1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/BlackBoxCore;->getHostPackageName()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static getHostUid()I
    .locals 1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    iget v0, v0, Lcom/app/framework/BlackBoxCore;->mHostUid:I

    return v0
.end method

.method public static getHostUserId()I
    .locals 1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    iget v0, v0, Lcom/app/framework/BlackBoxCore;->mHostUserId:I

    return v0
.end method

.method public static getPackageManager()Landroid/content/pm/PackageManager;
    .locals 1

    sget-object v0, Lcom/app/framework/BlackBoxCore;->sContext:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    return-object v0
.end method

.method private static getProcessName(Landroid/content/Context;)Ljava/lang/String;
    .locals 5

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v0

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    const-string v3, "activity"

    if-lt v1, v2, :cond_1

    :try_start_0
    invoke-virtual {p0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/ActivityManager;

    invoke-virtual {v1}, Landroid/app/ActivityManager;->getRunningAppProcesses()Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/app/ActivityManager$RunningAppProcessInfo;

    iget v4, v2, Landroid/app/ActivityManager$RunningAppProcessInfo;->pid:I

    if-ne v4, v0, :cond_0

    iget-object v1, v2, Landroid/app/ActivityManager$RunningAppProcessInfo;->processName:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    :cond_1
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_3

    :try_start_1
    invoke-virtual {p0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/app/ActivityManager;

    invoke-virtual {p0}, Landroid/app/ActivityManager;->getRunningAppProcesses()Ljava/util/List;

    move-result-object p0

    if-eqz p0, :cond_3

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/app/ActivityManager$RunningAppProcessInfo;

    iget v3, v2, Landroid/app/ActivityManager$RunningAppProcessInfo;->pid:I

    if-ne v3, v0, :cond_2

    iget-object v1, v2, Landroid/app/ActivityManager$RunningAppProcessInfo;->processName:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    nop

    :cond_3
    :goto_1
    if-eqz v1, :cond_4

    return-object v1

    :cond_4
    new-instance p0, Ljava/lang/RuntimeException;

    const-string v0, "processName = null"

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private getServiceInternal(Ljava/lang/String;)Landroid/os/IBinder;
    .locals 6

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mServices:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/IBinder;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Landroid/os/IBinder;->isBinderAlive()Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lcom/app/framework/BlackBoxCore;->isMainProcess()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->isBlackProcessRunning()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->startBlackProcess()V

    const-wide/16 v0, 0x3e8

    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_1
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    :try_start_1
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    const-string v3, "_B_|_server_name_"

    invoke-virtual {v2, v3, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :try_start_2
    invoke-static {}, Lcom/app/framework/proxy/ProxyManifest;->getBindProvider()Ljava/lang/String;

    move-result-object v3

    const-string v4, "VM"

    const/4 v5, 0x0

    invoke-static {v3, v4, v5, v2}, Lcom/app/framework/utils/provider/ProviderCall;->callSafely(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    if-nez v0, :cond_2

    :try_start_3
    invoke-direct {p0, p1}, Lcom/app/framework/BlackBoxCore;->createFallbackService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object p1

    return-object p1

    :catch_1
    move-exception v0

    goto :goto_1

    :cond_2
    const-string v1, "_B_|_server_"

    invoke-static {v0, v1}, Lcom/app/framework/utils/compat/BundleCompat;->getBinder(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    if-eqz v0, :cond_3

    iget-object v1, p0, Lcom/app/framework/BlackBoxCore;->mServices:Ljava/util/Map;

    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0

    :cond_3
    invoke-direct {p0, p1}, Lcom/app/framework/BlackBoxCore;->createFallbackService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object p1

    return-object p1

    :catch_2
    move-exception v2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    sub-long/2addr v3, v0

    const-wide/16 v0, 0xbb8

    cmp-long v5, v3, v0

    if-lez v5, :cond_4

    invoke-direct {p0, p1}, Lcom/app/framework/BlackBoxCore;->createFallbackService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object p1

    return-object p1

    :cond_4
    throw v2
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    invoke-direct {p0, p1}, Lcom/app/framework/BlackBoxCore;->createFallbackService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object p1

    return-object p1
.end method

.method public static getUid()I
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getUid()I

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return v0

    :catch_0
    const/4 v0, -0x1

    return v0
.end method

.method public static getUserId()I
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getUserId()I

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return v0

    :catch_0
    const/4 v0, -0x1

    return v0
.end method

.method private handlePotentialAnr(Landroid/content/Context;J)V
    .locals 6

    const-string v0, "anr_"

    :try_start_0
    new-instance v1, Ljava/io/File;

    invoke-virtual {p1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v2

    const-string v3, "logcat_pending"

    invoke-direct {v1, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    new-instance v2, Ljava/io/File;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, "_"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ".txt"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-direct {p0, v2, p2, p3}, Lcom/app/framework/BlackBoxCore;->appendAnrInfo(Ljava/io/File;J)V

    invoke-direct {p0, v2}, Lcom/app/framework/BlackBoxCore;->dumpLogcatSnapshot(Ljava/io/File;)V

    invoke-direct {p0, p1, v2}, Lcom/app/framework/BlackBoxCore;->uploadLogcatFile(Landroid/content/Context;Ljava/io/File;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_2
    return-void
.end method

.method private handleProcessBadError(II)V
    .locals 1

    add-int/lit8 v0, p2, -0x1

    if-ge p1, v0, :cond_0

    :try_start_0
    invoke-direct {p0, p1, p2}, Lcom/app/framework/BlackBoxCore;->scheduleProcessRecovery(II)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    goto :goto_0

    :cond_0
    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->tryAlternativeStartupMethods()V

    :goto_0
    return-void
.end method

.method private handleServerProcessBadError(II)V
    .locals 1

    add-int/lit8 v0, p2, -0x1

    if-ge p1, v0, :cond_0

    :try_start_0
    invoke-direct {p0, p1, p2}, Lcom/app/framework/BlackBoxCore;->scheduleServerProcessRecovery(II)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    goto :goto_0

    :cond_0
    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->tryAlternativeServerStartupMethods()V

    :goto_0
    return-void
.end method

.method private handleServerServiceStartFailure(IILjava/lang/Exception;)V
    .locals 0

    add-int/lit8 p2, p2, -0x1

    if-ge p1, p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->tryAlternativeServerStartupMethods()V

    :goto_0
    return-void
.end method

.method private handleServiceStartFailure(IILjava/lang/Exception;)V
    .locals 0

    add-int/lit8 p2, p2, -0x1

    if-ge p1, p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->tryAlternativeStartupMethods()V

    :goto_0
    return-void
.end method

.method private initNotificationManager()V
    .locals 4

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "notification"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ".blackbox_core"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isOreo()Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    const-string v3, "blackbox_core"

    invoke-static {v1, v3, v2}, Lcom/ninja/engine/o0OOo000;->OooO00o(Ljava/lang/String;Ljava/lang/CharSequence;I)Landroid/app/NotificationChannel;

    move-result-object v1

    const/4 v2, 0x1

    invoke-static {v1, v2}, Lcom/ninja/engine/o0OOo0O0;->OooO00o(Landroid/app/NotificationChannel;Z)V

    const/high16 v3, -0x10000

    invoke-static {v1, v3}, Lcom/ninja/engine/o0OooOo;->OooO00o(Landroid/app/NotificationChannel;I)V

    invoke-static {v1, v2}, Lcom/ninja/engine/o0OOo0O;->OooO00o(Landroid/app/NotificationChannel;Z)V

    invoke-static {v1, v2}, Lcom/ninja/engine/o0OOo0OO;->OooO00o(Landroid/app/NotificationChannel;I)V

    invoke-static {v0, v1}, Lcom/ninja/engine/o0OOo0Oo;->OooO00o(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;)V

    :cond_0
    return-void
.end method

.method private initVpnService()V
    .locals 3

    :try_start_0
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcom/app/framework/BlackBoxCore$6;

    invoke-direct {v1, p0}, Lcom/app/framework/BlackBoxCore$6;-><init>(Lcom/app/framework/BlackBoxCore;)V

    const-string v2, "VPNServiceInit"

    invoke-direct {v0, v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private installCrashUploadHandler(Landroid/content/Context;)V
    .locals 3

    if-eqz p1, :cond_3

    sget-boolean v0, Lcom/app/framework/BlackBoxCore;->sCrashHandlerInstalled:Z

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    const-class v0, Lcom/app/framework/BlackBoxCore;

    monitor-enter v0

    :try_start_0
    sget-boolean v1, Lcom/app/framework/BlackBoxCore;->sCrashHandlerInstalled:Z

    if-eqz v1, :cond_1

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    :cond_2
    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    move-result-object v1

    new-instance v2, Lcom/ninja/engine/o0OOoO00;

    invoke-direct {v2, p0, p1, v1}, Lcom/ninja/engine/o0OOoO00;-><init>(Lcom/app/framework/BlackBoxCore;Landroid/content/Context;Ljava/lang/Thread$UncaughtExceptionHandler;)V

    invoke-static {v2}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    const/4 p1, 0x1

    sput-boolean p1, Lcom/app/framework/BlackBoxCore;->sCrashHandlerInstalled:Z

    monitor-exit v0

    return-void

    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_3
    :goto_1
    return-void
.end method

.method public static installSystemHooks()V
    .locals 0

    :try_start_0
    invoke-static {}, Lcom/app/framework/utils/SimpleCrashFix;->installSimpleFix()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method public static is64Bit()Z
    .locals 2

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isM()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/ninja/engine/o0OOo00o;->OooO00o()Z

    move-result v0

    return v0

    :cond_0
    sget-object v0, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    const-string v1, "arm64-v8a"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    return v0
.end method

.method private isBlackProcessRunning()Z
    .locals 6

    const/4 v0, 0x0

    :try_start_0
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    const-string v2, "_B_|_server_name_"

    const-string v3, "test"

    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3

    const/4 v2, 0x1

    :try_start_1
    invoke-static {}, Lcom/app/framework/proxy/ProxyManifest;->getBindProvider()Ljava/lang/String;

    move-result-object v3

    const-string v4, "VM"

    const/4 v5, 0x0

    invoke-static {v3, v4, v5, v1}, Lcom/app/framework/utils/provider/ProviderCall;->callSafely(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-eqz v1, :cond_0

    return v2

    :catch_0
    move-exception v1

    :try_start_2
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    :cond_0
    :try_start_3
    invoke-static {}, Lcom/app/framework/proxy/ProxyManifest;->getBindProvider()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v3

    invoke-virtual {v3, v1, v0}, Landroid/content/pm/PackageManager;->resolveContentProvider(Ljava/lang/String;I)Landroid/content/pm/ProviderInfo;

    move-result-object v1
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    if-eqz v1, :cond_1

    return v0

    :catch_1
    move-exception v1

    :try_start_4
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    :cond_1
    :try_start_5
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v3, "activity"

    invoke-virtual {v1, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/ActivityManager;

    if-eqz v1, :cond_3

    const v3, 0x7fffffff

    invoke-virtual {v1, v3}, Landroid/app/ActivityManager;->getRunningServices(I)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/app/ActivityManager$RunningServiceInfo;

    iget-object v3, v3, Landroid/app/ActivityManager$RunningServiceInfo;->service:Landroid/content/ComponentName;

    invoke-virtual {v3}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    move-result-object v3

    const-string v4, "DaemonService"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    if-eqz v3, :cond_2

    return v2

    :catch_2
    move-exception v1

    :try_start_6
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3

    :cond_3
    return v0

    :catch_3
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    return v0
.end method

.method private isLogcatEnabledOnServer()Z
    .locals 5

    sget-object v0, Lcom/app/framework/BlackBoxCore;->sLogcatUploadUrl:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_6

    sget-object v0, Lcom/app/framework/BlackBoxCore;->sLogcatUploadUrl:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_6

    :cond_0
    :try_start_0
    new-instance v0, Ljava/net/URL;

    sget-object v2, Lcom/app/framework/BlackBoxCore;->sLogcatUploadUrl:Ljava/lang/String;

    invoke-direct {v0, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v0

    check-cast v0, Ljava/net/HttpURLConnection;

    const-string v2, "POST"

    invoke-virtual {v0, v2}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    const/16 v2, 0x1388

    invoke-virtual {v0, v2}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    invoke-virtual {v0, v2}, Ljava/net/URLConnection;->setReadTimeout(I)V

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Ljava/net/URLConnection;->setDoOutput(Z)V

    const-string v3, "Content-Type"

    const-string v4, "application/x-www-form-urlencoded"

    invoke-virtual {v0, v3, v4}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "action=check"

    sget-object v4, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v3, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v3

    array-length v4, v3

    invoke-virtual {v0, v4}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(I)V

    invoke-virtual {v0}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-virtual {v4, v3}, Ljava/io/OutputStream;->write([B)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    invoke-virtual {v4}, Ljava/io/OutputStream;->close()V

    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v3

    const/16 v4, 0xc8

    if-ne v3, v4, :cond_4

    new-instance v3, Ljava/io/BufferedReader;

    new-instance v4, Ljava/io/InputStreamReader;

    invoke-virtual {v0}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    invoke-direct {v4, v0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    invoke-direct {v3, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :try_start_3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    :goto_0
    invoke-virtual {v3}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v4, "\"logcat-enabled\":true"

    invoke-virtual {v0, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_3

    const-string v4, "\"logcat-enabled\": true"

    invoke-virtual {v0, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    const/4 v2, 0x0

    :cond_3
    :goto_1
    :try_start_4
    invoke-virtual {v3}, Ljava/io/BufferedReader;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    return v2

    :catch_0
    move-exception v0

    goto :goto_5

    :goto_2
    :try_start_5
    invoke-virtual {v3}, Ljava/io/BufferedReader;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    goto :goto_4

    :catchall_1
    move-exception v2

    :goto_3
    :try_start_6
    invoke-virtual {v0, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    goto :goto_4

    :cond_4
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    goto :goto_6

    :catchall_2
    move-exception v0

    if-eqz v4, :cond_5

    :try_start_7
    invoke-virtual {v4}, Ljava/io/OutputStream;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    goto :goto_4

    :catchall_3
    move-exception v2

    goto :goto_3

    :cond_5
    :goto_4
    :try_start_8
    throw v0
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0

    :goto_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_6
    :goto_6
    return v1
.end method

.method public static isRunningApplication(Ljava/lang/String;I)Z
    .locals 4

    const/4 v0, 0x0

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "activity"

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/ActivityManager;

    if-nez v1, :cond_0

    return v0

    :cond_0
    invoke-static {}, Lcom/app/framework/core/system/ServiceManager;->get()Lcom/app/framework/core/system/ServiceManager;

    const-string v1, "activity_manager"

    invoke-static {v1}, Lcom/app/framework/core/system/ServiceManager;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v1

    check-cast v1, Lcom/app/framework/core/system/am/ActivityStack;

    if-nez v1, :cond_1

    return v0

    :cond_1
    invoke-static {v1}, Lcom/app/framework/utils/Reflector;->with(Ljava/lang/Object;)Lcom/app/framework/utils/Reflector;

    move-result-object v1

    const-string v2, "mTasks"

    invoke-virtual {v1, v2}, Lcom/app/framework/utils/Reflector;->field(Ljava/lang/String;)Lcom/app/framework/utils/Reflector;

    move-result-object v1

    invoke-virtual {v1}, Lcom/app/framework/utils/Reflector;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    if-nez v1, :cond_2

    return v0

    :cond_2
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/app/framework/core/system/am/TaskRecord;

    iget v3, v2, Lcom/app/framework/core/system/am/TaskRecord;->userId:I

    if-ne v3, p1, :cond_3

    iget-object v3, v2, Lcom/app/framework/core/system/am/TaskRecord;->taskAffinity:Ljava/lang/String;

    if-eqz v3, :cond_3

    invoke-virtual {v3, p0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_3

    iget-object v2, v2, Lcom/app/framework/core/system/am/TaskRecord;->activities:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/app/framework/core/system/am/ActivityRecord;

    iget-boolean v3, v3, Lcom/app/framework/core/system/am/ActivityRecord;->finished:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-nez v3, :cond_4

    const/4 p0, 0x1

    return p0

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_5
    return v0
.end method

.method public static isThreadInit()Z
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->isThreadInit()Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return v0

    :catch_0
    const/4 v0, 0x0

    return v0
.end method

.method private isValidProcessState()Z
    .locals 2

    const/4 v0, 0x0

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v1

    if-nez v1, :cond_0

    return v0

    :cond_0
    invoke-virtual {p0}, Lcom/app/framework/BlackBoxCore;->isMainProcess()Z

    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    if-nez v1, :cond_1

    return v0

    :cond_1
    :try_start_1
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    const/4 v0, 0x1

    return v0

    :catch_0
    move-exception v1

    :try_start_2
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    return v0

    :catch_1
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    return v0
.end method

.method private synthetic lambda$bootstrapStartupLogcatCapture$3(Landroid/content/Context;)V
    .locals 6

    const-string v0, "startup_"

    :try_start_0
    invoke-direct {p0, p1}, Lcom/app/framework/BlackBoxCore;->safeGetProcessName(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    invoke-virtual {p0}, Lcom/app/framework/BlackBoxCore;->getHostPackageName()Ljava/lang/String;

    move-result-object v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_0

    :try_start_2
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_1

    :catch_1
    move-exception p1

    goto/16 :goto_8

    :cond_0
    :goto_1
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    :cond_1
    if-eqz v1, :cond_2

    if-eqz v2, :cond_2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return-void

    :cond_2
    new-instance v1, Ljava/io/File;

    invoke-virtual {p1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v2

    const-string v3, "logcat_pending"

    invoke-direct {v1, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v2

    if-nez v2, :cond_3

    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    :cond_3
    invoke-direct {p0, p1}, Lcom/app/framework/BlackBoxCore;->uploadPendingLogcats(Landroid/content/Context;)V

    new-instance v2, Ljava/io/File;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, "_"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ".txt"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    iput-object v2, p0, Lcom/app/framework/BlackBoxCore;->mCurrentLogcatFile:Ljava/io/File;

    invoke-direct {p0, p1}, Lcom/app/framework/BlackBoxCore;->installCrashUploadHandler(Landroid/content/Context;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    :try_start_3
    const-string p1, "logcat -c"

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lcom/app/framework/utils/ShellUtils;->execCommand(Ljava/lang/String;Z)Lcom/app/framework/utils/ShellUtils$CommandResult;

    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object p1

    const-string v1, "logcat"

    invoke-virtual {p1, v1}, Ljava/lang/Runtime;->exec(Ljava/lang/String;)Ljava/lang/Process;

    move-result-object p1

    iput-object p1, p0, Lcom/app/framework/BlackBoxCore;->mLogcatProcess:Ljava/lang/Process;

    iget-object p1, p0, Lcom/app/framework/BlackBoxCore;->mLogcatProcess:Ljava/lang/Process;

    invoke-virtual {p1}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    move-result-object p1
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    :try_start_4
    new-instance v1, Ljava/io/FileOutputStream;

    invoke-direct {v1, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    const/16 v2, 0x1000

    :try_start_5
    new-array v2, v2, [B

    :goto_2
    invoke-virtual {p1, v2}, Ljava/io/InputStream;->read([B)I

    move-result v3

    const/4 v4, -0x1

    if-eq v3, v4, :cond_4

    invoke-virtual {v1, v2, v0, v3}, Ljava/io/FileOutputStream;->write([BII)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_4
    :try_start_6
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :try_start_7
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2

    goto :goto_9

    :catch_2
    move-exception p1

    goto :goto_7

    :catchall_1
    move-exception v0

    goto :goto_5

    :goto_3
    :try_start_8
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    goto :goto_4

    :catchall_2
    move-exception v1

    :try_start_9
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_4
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    :goto_5
    if-eqz p1, :cond_5

    :try_start_a
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    goto :goto_6

    :catchall_3
    move-exception p1

    :try_start_b
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_5
    :goto_6
    throw v0
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_2

    :goto_7
    :try_start_c
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_1

    goto :goto_9

    :goto_8
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_9
    return-void
.end method

.method private synthetic lambda$installCrashUploadHandler$4(Landroid/content/Context;Ljava/lang/Thread$UncaughtExceptionHandler;Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 6

    const-string v0, "crash_"

    :try_start_0
    iget-object v1, p0, Lcom/app/framework/BlackBoxCore;->mLogcatProcess:Ljava/lang/Process;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/app/framework/BlackBoxCore;->mLogcatProcess:Ljava/lang/Process;

    invoke-virtual {v1}, Ljava/lang/Process;->destroy()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v1, p0, Lcom/app/framework/BlackBoxCore;->mCurrentLogcatFile:Ljava/io/File;

    if-nez v1, :cond_2

    new-instance v1, Ljava/io/File;

    invoke-virtual {p1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v2

    const-string v3, "logcat_pending"

    invoke-direct {v1, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v2

    if-nez v2, :cond_1

    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    :cond_1
    new-instance v2, Ljava/io/File;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, "_"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ".txt"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    iput-object v2, p0, Lcom/app/framework/BlackBoxCore;->mCurrentLogcatFile:Ljava/io/File;

    invoke-direct {p0, v2}, Lcom/app/framework/BlackBoxCore;->dumpLogcatSnapshot(Ljava/io/File;)V

    move-object v1, v2

    :cond_2
    invoke-direct {p0, v1, p4}, Lcom/app/framework/BlackBoxCore;->appendCrashInfo(Ljava/io/File;Ljava/lang/Throwable;)V

    invoke-direct {p0, p1, v1}, Lcom/app/framework/BlackBoxCore;->uploadLogcatFile(Landroid/content/Context;Ljava/io/File;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p2, :cond_3

    goto :goto_2

    :goto_1
    :try_start_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz p2, :cond_3

    :goto_2
    invoke-interface {p2, p3, p4}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    :cond_3
    return-void

    :goto_3
    if-eqz p2, :cond_4

    invoke-interface {p2, p3, p4}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    :cond_4
    throw p1
.end method

.method private static synthetic lambda$setLogcatUploadUrl$0(Landroid/content/Context;)V
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    invoke-direct {v0, p0}, Lcom/app/framework/BlackBoxCore;->uploadPendingLogcats(Landroid/content/Context;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private synthetic lambda$startAnrWatchdog$2(Landroid/content/Context;)V
    .locals 5

    :cond_0
    :goto_0
    const-wide/16 v0, 0x7d0

    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-wide v2, p0, Lcom/app/framework/BlackBoxCore;->mMainThreadHeartbeatMs:J

    sub-long/2addr v0, v2

    const-wide/16 v2, 0x2710

    cmp-long v4, v0, v2

    if-ltz v4, :cond_1

    iget-boolean v2, p0, Lcom/app/framework/BlackBoxCore;->mAnrReported:Z

    if-nez v2, :cond_0

    const/4 v2, 0x1

    iput-boolean v2, p0, Lcom/app/framework/BlackBoxCore;->mAnrReported:Z

    invoke-direct {p0, p1, v0, v1}, Lcom/app/framework/BlackBoxCore;->handlePotentialAnr(Landroid/content/Context;J)V

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_1
    const-wide/16 v2, 0x1388

    cmp-long v4, v0, v2

    if-gez v4, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/app/framework/BlackBoxCore;->mAnrReported:Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    goto :goto_0

    :catch_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V

    return-void
.end method

.method private synthetic lambda$startLogcat$1()V
    .locals 6

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/BlackBoxCore;->startAnrWatchdog(Landroid/content/Context;)V

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->isLogcatEnabledOnServer()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-direct {p0, v0}, Lcom/app/framework/BlackBoxCore;->cleanStalePendingLogcats(Landroid/content/Context;)V

    return-void

    :cond_0
    invoke-direct {p0, v0}, Lcom/app/framework/BlackBoxCore;->uploadPendingLogcats(Landroid/content/Context;)V

    new-instance v1, Ljava/io/File;

    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v2

    const-string v3, "logcat_pending"

    invoke-direct {v1, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v2

    if-nez v2, :cond_1

    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    :cond_1
    new-instance v2, Ljava/io/File;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "session_"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v4, ".txt"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    iput-object v2, p0, Lcom/app/framework/BlackBoxCore;->mCurrentLogcatFile:Ljava/io/File;

    invoke-direct {p0, v0}, Lcom/app/framework/BlackBoxCore;->installCrashUploadHandler(Landroid/content/Context;)V

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mLogcatProcess:Ljava/lang/Process;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mLogcatProcess:Ljava/lang/Process;

    invoke-static {v0}, Lcom/ninja/engine/o0OOo0o0;->OooO00o(Ljava/lang/Process;)Z

    move-result v0

    if-eqz v0, :cond_2

    return-void

    :cond_2
    :try_start_0
    const-string v0, "logcat -c"

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/app/framework/utils/ShellUtils;->execCommand(Ljava/lang/String;Z)Lcom/app/framework/utils/ShellUtils$CommandResult;

    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v0

    const-string v3, "logcat"

    invoke-virtual {v0, v3}, Ljava/lang/Runtime;->exec(Ljava/lang/String;)Ljava/lang/Process;

    move-result-object v0

    iput-object v0, p0, Lcom/app/framework/BlackBoxCore;->mLogcatProcess:Ljava/lang/Process;

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mLogcatProcess:Ljava/lang/Process;

    invoke-virtual {v0}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    new-instance v3, Ljava/io/FileOutputStream;

    invoke-direct {v3, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const/16 v2, 0x1000

    :try_start_2
    new-array v2, v2, [B

    :goto_0
    invoke-virtual {v0, v2}, Ljava/io/InputStream;->read([B)I

    move-result v4

    const/4 v5, -0x1

    if-eq v4, v5, :cond_3

    invoke-virtual {v3, v2, v1, v4}, Ljava/io/FileOutputStream;->write([BII)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_3
    :try_start_3
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    goto :goto_6

    :catch_0
    move-exception v0

    goto :goto_5

    :catchall_1
    move-exception v1

    goto :goto_3

    :goto_1
    :try_start_5
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception v2

    :try_start_6
    invoke-virtual {v1, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :goto_3
    if-eqz v0, :cond_4

    :try_start_7
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    goto :goto_4

    :catchall_3
    move-exception v0

    :try_start_8
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_4
    :goto_4
    throw v1
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0

    :goto_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_6
    return-void
.end method

.method public static mainThread()Ljava/lang/Object;
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x0

    const-class v2, Lcom/ninja/engine/iL;

    invoke-static {v2, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/iL;

    invoke-interface {v0}, Lcom/ninja/engine/iL;->currentActivityThread()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method private notifyServiceAvailableCallbacks()V
    .locals 3

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mServiceCallbackLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/app/framework/BlackBoxCore;->mServiceAvailableCallbacks:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Lcom/app/framework/BlackBoxCore;->mServiceAvailableCallbacks:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    iget-object v1, p0, Lcom/app/framework/BlackBoxCore;->mServiceAvailableCallbacks:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :catch_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Runnable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :try_start_2
    iget-object v1, p0, Lcom/app/framework/BlackBoxCore;->mServiceAvailableCallbacks:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->clear()V

    :cond_1
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v1
.end method

.method private refreshProcessContext()V
    .locals 0

    return-void
.end method

.method private refreshServerProcessContext()V
    .locals 0

    return-void
.end method

.method private safeGetProcessName(Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    :try_start_0
    invoke-static {p1}, Lcom/app/framework/BlackBoxCore;->getProcessName(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    const/4 p1, 0x0

    return-object p1
.end method

.method private scheduleDelayedRetry(Landroid/content/Intent;I)V
    .locals 2

    mul-int/lit16 p2, p2, 0x3e8

    :try_start_0
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, Lcom/app/framework/BlackBoxCore$1;

    invoke-direct {v1, p0, p1}, Lcom/app/framework/BlackBoxCore$1;-><init>(Lcom/app/framework/BlackBoxCore;Landroid/content/Intent;)V

    int-to-long p1, p2

    invoke-virtual {v0, v1, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->tryAlternativeStartupMethods()V

    :goto_0
    return-void
.end method

.method private scheduleDelayedServerRetry(Landroid/content/Intent;I)V
    .locals 2

    mul-int/lit16 p2, p2, 0x3e8

    :try_start_0
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, Lcom/app/framework/BlackBoxCore$9;

    invoke-direct {v1, p0, p1}, Lcom/app/framework/BlackBoxCore$9;-><init>(Lcom/app/framework/BlackBoxCore;Landroid/content/Intent;)V

    int-to-long p1, p2

    invoke-virtual {v0, v1, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->tryAlternativeServerStartupMethods()V

    :goto_0
    return-void
.end method

.method private scheduleDelayedServerServiceStart()V
    .locals 4

    :try_start_0
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, Lcom/app/framework/BlackBoxCore$8;

    invoke-direct {v1, p0}, Lcom/app/framework/BlackBoxCore$8;-><init>(Lcom/app/framework/BlackBoxCore;)V

    const-wide/16 v2, 0x1388

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private scheduleDelayedServiceStart()V
    .locals 4

    :try_start_0
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, Lcom/app/framework/BlackBoxCore$4;

    invoke-direct {v1, p0}, Lcom/app/framework/BlackBoxCore$4;-><init>(Lcom/app/framework/BlackBoxCore;)V

    const-wide/16 v2, 0x1388

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private scheduleProcessRecovery(II)V
    .locals 2

    :try_start_0
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance p2, Lcom/app/framework/BlackBoxCore$3;

    invoke-direct {p2, p0}, Lcom/app/framework/BlackBoxCore$3;-><init>(Lcom/app/framework/BlackBoxCore;)V

    const/16 v0, 0x7d0

    int-to-long v0, v0

    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private scheduleProviderCheck()V
    .locals 4

    :try_start_0
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, Lcom/app/framework/BlackBoxCore$2;

    invoke-direct {v1, p0}, Lcom/app/framework/BlackBoxCore$2;-><init>(Lcom/app/framework/BlackBoxCore;)V

    const-wide/16 v2, 0x3e8

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private scheduleServerProcessRecovery(II)V
    .locals 2

    :try_start_0
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance p2, Lcom/app/framework/BlackBoxCore$7;

    invoke-direct {p2, p0}, Lcom/app/framework/BlackBoxCore$7;-><init>(Lcom/app/framework/BlackBoxCore;)V

    const/16 v0, 0x7d0

    int-to-long v0, v0

    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private setEssentialProperties(Landroid/content/Context;Lcom/app/framework/app/configuration/ClientConfiguration;)V
    .locals 2

    const-string v0, "true"

    if-eqz p2, :cond_3

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt p2, v1, :cond_0

    :try_start_0
    const-string p2, "L"

    filled-new-array {p2}, [Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Lcom/ninja/engine/ooO0Oooo;->OooOO0O([Ljava/lang/String;)Z

    move-result p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p2

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_0
    const/4 p2, 0x0

    :goto_0
    if-nez p2, :cond_1

    :try_start_1
    invoke-static {}, Lcom/app/framework/core/NativeCore;->disableHiddenApi()Z

    move-result p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_1
    :goto_1
    if-nez p2, :cond_2

    :try_start_2
    invoke-static {p1}, Lme/weishu/reflection/Reflection;->OooO0O0(Landroid/content/Context;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_2
    :goto_2
    :try_start_3
    invoke-static {}, Lcom/app/framework/core/NativeCore;->disableResourceLoading()Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_3

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_3
    :try_start_4
    const-string p1, "android.view.WindowManager.IGNORE_WINDOW_LEAKS"

    invoke-static {p1, v0}, Ljava/lang/System;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    const-string p1, "android.app.Activity.IGNORE_WINDOW_LEAKS"

    invoke-static {p1, v0}, Ljava/lang/System;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    const-string p1, "android.view.WindowManager.SUPPRESS_WINDOW_LEAK_WARNINGS"

    invoke-static {p1, v0}, Ljava/lang/System;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    :try_start_5
    const-string p1, "android.app.ResourcesManager"

    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    const-string p2, "mDisableOverlayLoading"

    invoke-virtual {p1, p2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p1

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    goto :goto_4

    :catch_1
    move-exception p1

    :try_start_6
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2

    goto :goto_4

    :catch_2
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_4
    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "ClientConfiguration is null!"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static setLogcatUploadUrl(Ljava/lang/String;)V
    .locals 2

    sput-object p0, Lcom/app/framework/BlackBoxCore;->sLogcatUploadUrl:Ljava/lang/String;

    :try_start_0
    sget-object v0, Lcom/app/framework/BlackBoxCore;->sContext:Landroid/content/Context;

    if-eqz v0, :cond_0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    move-result p0

    if-nez p0, :cond_0

    new-instance p0, Ljava/lang/Thread;

    new-instance v1, Lcom/ninja/engine/o0OOoO0;

    invoke-direct {v1, v0}, Lcom/ninja/engine/o0OOoO0;-><init>(Landroid/content/Context;)V

    const-string v0, "PendingLogcatUpload"

    invoke-direct {p0, v1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Thread;->start()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_0
    :goto_0
    return-void
.end method

.method private startAnrWatchdog(Landroid/content/Context;)V
    .locals 3

    if-eqz p1, :cond_3

    sget-boolean v0, Lcom/app/framework/BlackBoxCore;->sAnrWatchdogStarted:Z

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    const-class v0, Lcom/app/framework/BlackBoxCore;

    monitor-enter v0

    :try_start_0
    sget-boolean v1, Lcom/app/framework/BlackBoxCore;->sAnrWatchdogStarted:Z

    if-eqz v1, :cond_1

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/app/framework/BlackBoxCore;->mMainThreadHeartbeatMs:J

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/app/framework/BlackBoxCore;->mAnrReported:Z

    new-instance v1, Lcom/app/framework/BlackBoxCore$5;

    invoke-direct {v1, p0}, Lcom/app/framework/BlackBoxCore$5;-><init>(Lcom/app/framework/BlackBoxCore;)V

    iget-object v2, p0, Lcom/app/framework/BlackBoxCore;->mHandler:Landroid/os/Handler;

    invoke-virtual {v2, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    new-instance v1, Ljava/lang/Thread;

    new-instance v2, Lcom/ninja/engine/o0OOo0oO;

    invoke-direct {v2, p0, p1}, Lcom/ninja/engine/o0OOo0oO;-><init>(Lcom/app/framework/BlackBoxCore;Landroid/content/Context;)V

    const-string p1, "AnrWatchdog"

    invoke-direct {v1, v2, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/4 p1, 0x1

    invoke-virtual {v1, p1}, Ljava/lang/Thread;->setDaemon(Z)V

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    sput-boolean p1, Lcom/app/framework/BlackBoxCore;->sAnrWatchdogStarted:Z

    monitor-exit v0

    return-void

    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_3
    :goto_1
    return-void
.end method

.method private startBlackProcess()V
    .locals 8

    :try_start_0
    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->isValidProcessState()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->scheduleDelayedServiceStart()V

    return-void

    :cond_0
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/app/framework/core/system/DaemonService;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    const/4 v3, 0x3

    if-ge v1, v3, :cond_6

    if-nez v2, :cond_6

    const/4 v4, 0x1

    if-lez v1, :cond_2

    if-ne v1, v4, :cond_1

    goto :goto_1

    :cond_1
    :try_start_1
    invoke-direct {p0, v0, v1}, Lcom/app/framework/BlackBoxCore;->scheduleDelayedRetry(Landroid/content/Intent;I)V

    return-void

    :catch_0
    move-exception v4

    goto :goto_2

    :catch_1
    move-exception v5

    goto :goto_3

    :cond_2
    :goto_1
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isOreo()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v5

    invoke-static {v5, v0}, Lcom/ninja/engine/o0OOo00O;->OooO00o(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/ComponentName;

    goto :goto_4

    :cond_3
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v5

    invoke-virtual {v5, v0}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_4

    :goto_2
    :try_start_2
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    goto :goto_5

    :goto_3
    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_4

    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v6

    const-string v7, "MissingForegroundServiceTypeException"

    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v6
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    if-eqz v6, :cond_4

    :try_start_3
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v6, v0}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    :goto_4
    const/4 v2, 0x1

    goto :goto_6

    :catch_2
    move-exception v4

    :try_start_4
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    invoke-direct {p0, v1, v3, v5}, Lcom/app/framework/BlackBoxCore;->handleServiceStartFailure(IILjava/lang/Exception;)V

    goto :goto_6

    :cond_4
    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_5

    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    const-string v6, "process is bad"

    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-direct {p0, v1, v3}, Lcom/app/framework/BlackBoxCore;->handleProcessBadError(II)V

    goto :goto_6

    :cond_5
    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-object v4, v5

    :goto_5
    invoke-direct {p0, v1, v3, v4}, Lcom/app/framework/BlackBoxCore;->handleServiceStartFailure(IILjava/lang/Exception;)V

    :goto_6
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_6
    if-nez v2, :cond_7

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->tryAlternativeStartupMethods()V

    return-void

    :cond_7
    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->scheduleProviderCheck()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    goto :goto_7

    :catch_3
    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->scheduleDelayedServiceStart()V

    :goto_7
    return-void
.end method

.method private startLogcat()V
    .locals 3

    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcom/ninja/engine/o0OOo0oo;

    invoke-direct {v1, p0}, Lcom/ninja/engine/o0OOo0oo;-><init>(Lcom/app/framework/BlackBoxCore;)V

    const-string v2, "LogcatCapture"

    invoke-direct {v0, v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method private tryAlternativeServerStartupMethods()V
    .locals 3

    const-class v0, Lcom/app/framework/core/system/DaemonService;

    :try_start_0
    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->getAlternativeContext()Landroid/content/Context;

    move-result-object v1

    if-eqz v1, :cond_0

    new-instance v2, Landroid/content/Intent;

    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    invoke-virtual {v2, v1, v0}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    invoke-virtual {v1, v2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_0
    :try_start_1
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v2

    if-eq v1, v2, :cond_1

    new-instance v2, Landroid/content/Intent;

    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    invoke-virtual {v2, v1, v0}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    invoke-virtual {v1, v2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    return-void

    :catch_1
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_1
    return-void
.end method

.method private tryAlternativeStartupMethods()V
    .locals 3

    const-class v0, Lcom/app/framework/core/system/DaemonService;

    :try_start_0
    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->getAlternativeContext()Landroid/content/Context;

    move-result-object v1

    if-eqz v1, :cond_0

    new-instance v2, Landroid/content/Intent;

    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    invoke-virtual {v2, v1, v0}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    invoke-virtual {v1, v2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_0
    :try_start_1
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v2

    if-eq v1, v2, :cond_1

    new-instance v2, Landroid/content/Intent;

    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    invoke-virtual {v2, v1, v0}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    invoke-virtual {v1, v2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    return-void

    :catch_1
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_1
    return-void
.end method

.method private uploadLogcatFile(Landroid/content/Context;Ljava/io/File;)V
    .locals 16

    const-string v0, "unknown"

    const-string v1, "UTF-8"

    const-string v2, "username-activation="

    sget-object v3, Lcom/app/framework/BlackBoxCore;->sLogcatUploadUrl:Ljava/lang/String;

    if-eqz v3, :cond_8

    sget-object v3, Lcom/app/framework/BlackBoxCore;->sLogcatUploadUrl:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_0

    goto/16 :goto_7

    :cond_0
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->exists()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->length()J

    move-result-wide v3

    const-wide/16 v5, 0x0

    cmp-long v7, v3, v5

    if-nez v7, :cond_1

    goto/16 :goto_7

    :cond_1
    const-string v3, "configuration-app"

    const/4 v4, 0x0

    move-object/from16 v5, p1

    invoke-virtual {v5, v3, v4}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v3

    const-string v6, "username-activation"

    const/4 v7, 0x0

    invoke-interface {v3, v6, v7}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v8, "password-activation"

    invoke-interface {v3, v8, v7}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v7, ""

    if-nez v6, :cond_2

    move-object v6, v7

    :cond_2
    if-nez v3, :cond_3

    move-object v3, v7

    :cond_3
    :try_start_0
    invoke-direct/range {p0 .. p1}, Lcom/app/framework/BlackBoxCore;->getDeviceId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v7
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-object v7, v0

    :goto_0
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v9, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, " "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v9, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    :try_start_1
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->length()J

    move-result-wide v10

    const-wide/32 v12, 0x500000

    cmp-long v14, v10, v12

    if-lez v14, :cond_4

    new-instance v14, Ljava/io/RandomAccessFile;

    const-string v15, "r"

    move-object/from16 v4, p2

    invoke-direct {v14, v4, v15}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    sub-long/2addr v10, v12

    :try_start_2
    invoke-virtual {v14, v10, v11}, Ljava/io/RandomAccessFile;->seek(J)V

    long-to-int v10, v12

    new-array v10, v10, [B

    invoke-virtual {v14, v10}, Ljava/io/RandomAccessFile;->readFully([B)V

    new-instance v11, Ljava/lang/String;

    sget-object v12, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v11, v10, v12}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {v14}, Ljava/io/RandomAccessFile;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_2

    :catch_1
    move-exception v0

    goto/16 :goto_6

    :catchall_0
    move-exception v0

    move-object v1, v0

    :try_start_4
    invoke-virtual {v14}, Ljava/io/RandomAccessFile;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object v2, v0

    :try_start_5
    invoke-virtual {v1, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_1
    throw v1

    :cond_4
    move-object/from16 v4, p2

    new-instance v11, Ljava/lang/String;

    invoke-static/range {p2 .. p2}, Lcom/ninja/engine/o0OOOooo;->OooO00o(Ljava/io/File;)Ljava/nio/file/Path;

    move-result-object v10

    invoke-static {v10}, Lcom/ninja/engine/o0OOo00;->OooO00o(Ljava/nio/file/Path;)[B

    move-result-object v10

    sget-object v12, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v11, v10, v12}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    :goto_2
    :try_start_6
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v10

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v5

    const/4 v12, 0x0

    invoke-virtual {v10, v5, v12}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v5

    iget-object v0, v5, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2

    :catch_2
    :try_start_7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    new-instance v5, Ljava/net/URL;

    sget-object v10, Lcom/app/framework/BlackBoxCore;->sLogcatUploadUrl:Ljava/lang/String;

    invoke-direct {v5, v10}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v5

    check-cast v5, Ljava/net/HttpURLConnection;

    const-string v10, "POST"

    invoke-virtual {v5, v10}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    const/16 v10, 0x2710

    invoke-virtual {v5, v10}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    const/16 v10, 0x3a98

    invoke-virtual {v5, v10}, Ljava/net/URLConnection;->setReadTimeout(I)V

    const/4 v10, 0x1

    invoke-virtual {v5, v10}, Ljava/net/URLConnection;->setDoOutput(Z)V

    const-string v10, "Content-Type"

    const-string v12, "application/x-www-form-urlencoded"

    invoke-virtual {v5, v10, v12}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v6, v1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "&password-activation="

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v3, v1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "&user-device-id="

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v7, v1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "&device-model="

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v8, v1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "&android-version="

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "&app-version="

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0, v1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "&logcat-data="

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v11, v1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v0

    array-length v1, v0

    invoke-virtual {v5, v1}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(I)V

    invoke-virtual {v5}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v1
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_3

    :try_start_8
    invoke-virtual {v1, v0}, Ljava/io/OutputStream;->write([B)V

    invoke-virtual {v1}, Ljava/io/OutputStream;->flush()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    :try_start_9
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V

    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v0

    const/16 v1, 0xc8

    if-eq v0, v1, :cond_5

    const/16 v1, 0x1ad

    if-ne v0, v1, :cond_6

    :cond_5
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->delete()Z

    :cond_6
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_3

    goto :goto_5

    :catch_3
    move-exception v0

    goto :goto_4

    :catchall_2
    move-exception v0

    move-object v2, v0

    if-eqz v1, :cond_7

    :try_start_a
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    goto :goto_3

    :catchall_3
    move-exception v0

    move-object v1, v0

    :try_start_b
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_7
    :goto_3
    throw v2
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_3

    :goto_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_5
    return-void

    :goto_6
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_8
    :goto_7
    return-void
.end method

.method private uploadPendingLogcats(Landroid/content/Context;)V
    .locals 9

    :try_start_0
    new-instance v0, Ljava/io/File;

    invoke-virtual {p1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v1

    const-string v2, "logcat_pending"

    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_3

    array-length v1, v0

    if-nez v1, :cond_1

    goto :goto_2

    :cond_1
    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_4

    aget-object v3, v0, v2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-virtual {v3}, Ljava/io/File;->lastModified()J

    move-result-wide v6

    sub-long/2addr v4, v6

    const-wide/32 v6, 0xa4cb800

    cmp-long v8, v4, v6

    if-lez v8, :cond_2

    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_3

    :cond_2
    invoke-direct {p0, p1, v3}, Lcom/app/framework/BlackBoxCore;->uploadLogcatFile(Landroid/content/Context;Ljava/io/File;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    :goto_2
    return-void

    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_4
    return-void
.end method


# virtual methods
.method public addAppLifecycleCallback(Lcom/app/framework/app/configuration/AppLifecycleCallback;)V
    .locals 1

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mAppLifecycleCallbacks:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public addServiceAvailableCallback(Ljava/lang/Runnable;)V
    .locals 2

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mServiceCallbackLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lcom/app/framework/BlackBoxCore;->mServicesInitialized:Z

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    iget-object v1, p0, Lcom/app/framework/BlackBoxCore;->mServiceAvailableCallbacks:Ljava/util/List;

    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public areServicesAvailable()Z
    .locals 13

    iget-boolean v0, p0, Lcom/app/framework/BlackBoxCore;->mServicesInitialized:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    const/16 v0, 0x9

    const/4 v2, 0x0

    :try_start_0
    invoke-virtual {p0}, Lcom/app/framework/BlackBoxCore;->isMainProcess()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->isBlackProcessRunning()Z

    move-result v3

    if-nez v3, :cond_3

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->startBlackProcess()V

    const-string v4, "activity_manager"

    const-string v5, "package_manager"

    const-string v6, "storage_manager"

    const-string v7, "user_manager"

    const-string v8, "job_manager"

    const-string v9, "xposed_manager"

    const-string v10, "account_manager"

    const-string v11, "location_manager"

    const-string v12, "notification_manager"

    filled-new-array/range {v4 .. v12}, [Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v0, :cond_2

    aget-object v5, v3, v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    invoke-direct {p0, v5}, Lcom/app/framework/BlackBoxCore;->createFallbackService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v6

    if-eqz v6, :cond_1

    iget-object v7, p0, Lcom/app/framework/BlackBoxCore;->mServices:Ljava/util/Map;

    invoke-interface {v7, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    :cond_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :catch_1
    move-exception v3

    goto :goto_3

    :cond_2
    :try_start_2
    iput-boolean v1, p0, Lcom/app/framework/BlackBoxCore;->mServicesInitialized:Z

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->notifyServiceAvailableCallbacks()V

    return v1

    :cond_3
    const-string v4, "activity_manager"

    const-string v5, "package_manager"

    const-string v6, "storage_manager"

    const-string v7, "user_manager"

    const-string v8, "job_manager"

    const-string v9, "xposed_manager"

    const-string v10, "account_manager"

    const-string v11, "location_manager"

    const-string v12, "notification_manager"

    filled-new-array/range {v4 .. v12}, [Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    :goto_1
    if-ge v4, v0, :cond_5

    aget-object v5, v3, v4
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    :try_start_3
    invoke-direct {p0, v5}, Lcom/app/framework/BlackBoxCore;->getServiceInternal(Ljava/lang/String;)Landroid/os/IBinder;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_2

    :catch_2
    :try_start_4
    invoke-direct {p0, v5}, Lcom/app/framework/BlackBoxCore;->createFallbackService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v6

    if-eqz v6, :cond_4

    iget-object v7, p0, Lcom/app/framework/BlackBoxCore;->mServices:Ljava/util/Map;

    invoke-interface {v7, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    :goto_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_5
    iput-boolean v1, p0, Lcom/app/framework/BlackBoxCore;->mServicesInitialized:Z

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->notifyServiceAvailableCallbacks()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    return v1

    :goto_3
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :try_start_5
    const-string v4, "activity_manager"

    const-string v5, "package_manager"

    const-string v6, "storage_manager"

    const-string v7, "user_manager"

    const-string v8, "job_manager"

    const-string v9, "xposed_manager"

    const-string v10, "account_manager"

    const-string v11, "location_manager"

    const-string v12, "notification_manager"

    filled-new-array/range {v4 .. v12}, [Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    :goto_4
    if-ge v4, v0, :cond_7

    aget-object v5, v3, v4
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    :try_start_6
    invoke-direct {p0, v5}, Lcom/app/framework/BlackBoxCore;->createFallbackService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v6

    if-eqz v6, :cond_6

    iget-object v7, p0, Lcom/app/framework/BlackBoxCore;->mServices:Ljava/util/Map;

    invoke-interface {v7, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3

    :catch_3
    :cond_6
    add-int/lit8 v4, v4, 0x1

    goto :goto_4

    :cond_7
    :try_start_7
    iput-boolean v1, p0, Lcom/app/framework/BlackBoxCore;->mServicesInitialized:Z

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->notifyServiceAvailableCallbacks()V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_4

    return v1

    :catch_4
    iput-boolean v2, p0, Lcom/app/framework/BlackBoxCore;->mServicesInitialized:Z

    return v2
.end method

.method public clearPackage(Ljava/lang/String;I)V
    .locals 1

    invoke-static {}, Lcom/app/framework/fake/frameworks/BPackageManager;->get()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/app/framework/fake/frameworks/BPackageManager;->clearPackage(Ljava/lang/String;I)V

    return-void
.end method

.method public closeCodeInit()V
    .locals 3

    :try_start_0
    const-class v0, Lcom/app/framework/closecode/Entry;

    const-string v1, "attach"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v0, v2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method public createUser(I)Lcom/app/framework/core/system/user/BUserInfo;
    .locals 1

    invoke-static {}, Lcom/app/framework/fake/frameworks/BUserManager;->get()Lcom/app/framework/fake/frameworks/BUserManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/app/framework/fake/frameworks/BUserManager;->createUser(I)Lcom/app/framework/core/system/user/BUserInfo;

    move-result-object p1

    return-object p1
.end method

.method public deleteUser(I)V
    .locals 1

    invoke-static {}, Lcom/app/framework/fake/frameworks/BUserManager;->get()Lcom/app/framework/fake/frameworks/BUserManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/app/framework/fake/frameworks/BUserManager;->deleteUser(I)V

    return-void
.end method

.method public doAttachBaseContext(Landroid/content/Context;Lcom/app/framework/app/configuration/ClientConfiguration;)V
    .locals 6

    sput-object p1, Lcom/app/framework/BlackBoxCore;->sContext:Landroid/content/Context;

    iput-object p2, p0, Lcom/app/framework/BlackBoxCore;->mClientConfiguration:Lcom/app/framework/app/configuration/ClientConfiguration;

    invoke-direct {p0, p1}, Lcom/app/framework/BlackBoxCore;->bootstrapStartupLogcatCapture(Landroid/content/Context;)V

    const/4 v0, 0x1

    :try_start_0
    invoke-direct {p0, p1, p2}, Lcom/app/framework/BlackBoxCore;->setEssentialProperties(Landroid/content/Context;Lcom/app/framework/app/configuration/ClientConfiguration;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    const-class p1, Landroid/view/WindowManager;

    const-string v1, "mIgnoreWindowLeaks"

    invoke-virtual {p1, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p1

    invoke-virtual {p1, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_0

    :catch_1
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->installSystemHooks()V

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->initNotificationManager()V

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/app/framework/BlackBoxCore;->getProcessName(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lcom/app/framework/BlackBoxCore$ProcessType;->Main:Lcom/app/framework/BlackBoxCore$ProcessType;

    iput-object v1, p0, Lcom/app/framework/BlackBoxCore;->mProcessType:Lcom/app/framework/BlackBoxCore$ProcessType;

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->startLogcat()V

    goto :goto_2

    :cond_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v1

    sget v2, Lcom/app/framework/R$string;->black_box_service_name:I

    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object v1, Lcom/app/framework/BlackBoxCore$ProcessType;->Server:Lcom/app/framework/BlackBoxCore$ProcessType;

    :goto_1
    iput-object v1, p0, Lcom/app/framework/BlackBoxCore;->mProcessType:Lcom/app/framework/BlackBoxCore$ProcessType;

    goto :goto_2

    :cond_1
    sget-object v1, Lcom/app/framework/BlackBoxCore$ProcessType;->BAppClient:Lcom/app/framework/BlackBoxCore$ProcessType;

    goto :goto_1

    :goto_2
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v1

    invoke-virtual {v1}, Lcom/app/framework/BlackBoxCore;->isBlackProcess()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-static {}, Lcom/app/framework/core/env/BEnvironment;->load()V

    const-string v1, "p0"

    invoke-virtual {p1, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    :cond_2
    invoke-virtual {p0}, Lcom/app/framework/BlackBoxCore;->isServerProcess()Z

    move-result p1

    if-eqz p1, :cond_a

    invoke-virtual {p2}, Lcom/app/framework/app/configuration/ClientConfiguration;->isEnableDaemonService()Z

    move-result p1

    if-eqz p1, :cond_a

    :try_start_3
    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->isValidProcessState()Z

    move-result p1

    if-nez p1, :cond_3

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->scheduleDelayedServerServiceStart()V

    return-void

    :catch_2
    move-exception p1

    goto/16 :goto_a

    :cond_3
    new-instance p1, Landroid/content/Intent;

    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object p2

    const-class v1, Lcom/app/framework/core/system/DaemonService;

    invoke-virtual {p1, p2, v1}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    const/high16 p2, 0x10000000

    invoke-virtual {p1, p2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    const/4 p2, 0x0

    const/4 v1, 0x0

    :goto_3
    const/4 v2, 0x3

    if-ge p2, v2, :cond_9

    if-nez v1, :cond_9

    if-lez p2, :cond_5

    if-ne p2, v0, :cond_4

    goto :goto_4

    :cond_4
    :try_start_4
    invoke-direct {p0, p1, p2}, Lcom/app/framework/BlackBoxCore;->scheduleDelayedServerRetry(Landroid/content/Intent;I)V

    return-void

    :catch_3
    move-exception v3

    goto :goto_5

    :catch_4
    move-exception v3

    goto :goto_6

    :cond_5
    :goto_4
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isOreo()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3, p1}, Lcom/ninja/engine/o0OOo00O;->OooO00o(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/ComponentName;

    goto :goto_7

    :cond_6
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3, p1}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_4
    .catch Ljava/lang/SecurityException; {:try_start_4 .. :try_end_4} :catch_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    goto :goto_7

    :cond_7
    :goto_5
    :try_start_5
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    goto :goto_8

    :goto_6
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_8

    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    const-string v5, "MissingForegroundServiceTypeException"

    invoke-virtual {v4, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    if-eqz v4, :cond_8

    :try_start_6
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3, p1}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5

    :goto_7
    const/4 v1, 0x1

    goto :goto_9

    :catch_5
    move-exception v3

    goto :goto_5

    :cond_8
    :try_start_7
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_7

    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    const-string v5, "process is bad"

    invoke-virtual {v4, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-direct {p0, p2, v2}, Lcom/app/framework/BlackBoxCore;->handleServerProcessBadError(II)V

    goto :goto_9

    :goto_8
    invoke-direct {p0, p2, v2, v3}, Lcom/app/framework/BlackBoxCore;->handleServerServiceStartFailure(IILjava/lang/Exception;)V

    :goto_9
    add-int/lit8 p2, p2, 0x1

    goto :goto_3

    :cond_9
    if-nez v1, :cond_a

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->tryAlternativeServerStartupMethods()V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2

    goto :goto_b

    :goto_a
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->scheduleDelayedServerServiceStart()V

    :cond_a
    :goto_b
    invoke-static {}, Lcom/app/framework/fake/hook/HookManager;->get()Lcom/app/framework/fake/hook/HookManager;

    move-result-object p1

    invoke-virtual {p1}, Lcom/app/framework/fake/hook/HookManager;->init()V

    return-void
.end method

.method public doCreate()V
    .locals 1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->installSystemHooks()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    :try_start_0
    invoke-virtual {p0}, Lcom/app/framework/BlackBoxCore;->ensureBlackProcessInitialized()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->ensureProperInitialization()V

    invoke-virtual {p0}, Lcom/app/framework/BlackBoxCore;->isBlackProcess()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/app/framework/fake/delegate/ContentProviderDelegate;->init()V

    :cond_0
    invoke-virtual {p0}, Lcom/app/framework/BlackBoxCore;->isServerProcess()Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    if-nez v0, :cond_1

    :try_start_1
    invoke-static {}, Lcom/app/framework/core/system/ServiceManager;->initVirtualManagers()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/fake/frameworks/BPackageManager;->resetTransactionThrottler()V

    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_1

    :catch_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    :try_start_3
    invoke-virtual {p0}, Lcom/app/framework/BlackBoxCore;->isServerProcess()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-static {}, Lcom/app/framework/core/system/ServiceManager;->initVirtualManagers()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    :catch_2
    :cond_2
    :goto_1
    return-void
.end method

.method public earlyBootstrap(Landroid/content/Context;)V
    .locals 1

    if-nez p1, :cond_0

    return-void

    :cond_0
    sget-object v0, Lcom/app/framework/BlackBoxCore;->sContext:Landroid/content/Context;

    if-nez v0, :cond_2

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    move-object v0, p1

    :goto_0
    sput-object v0, Lcom/app/framework/BlackBoxCore;->sContext:Landroid/content/Context;

    :cond_2
    invoke-direct {p0, p1}, Lcom/app/framework/BlackBoxCore;->installCrashUploadHandler(Landroid/content/Context;)V

    invoke-direct {p0, p1}, Lcom/app/framework/BlackBoxCore;->bootstrapStartupLogcatCapture(Landroid/content/Context;)V

    invoke-direct {p0, p1}, Lcom/app/framework/BlackBoxCore;->startAnrWatchdog(Landroid/content/Context;)V

    return-void
.end method

.method public ensureBlackProcessInitialized()V
    .locals 3

    invoke-virtual {p0}, Lcom/app/framework/BlackBoxCore;->isMainProcess()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->isBlackProcessRunning()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->startBlackProcess()V

    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x5

    if-ge v0, v1, :cond_0

    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->isBlackProcessRunning()Z

    move-result v1

    if-nez v1, :cond_0

    const-wide/16 v1, 0x1f4

    :try_start_0
    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_0
    invoke-direct {p0}, Lcom/app/framework/BlackBoxCore;->isBlackProcessRunning()Z

    :cond_1
    return-void
.end method

.method public getAppLifecycleCallbacks()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/app/framework/app/configuration/AppLifecycleCallback;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mAppLifecycleCallbacks:Ljava/util/List;

    return-object v0
.end method

.method public getCurrentAppPackage()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mCurrentAppPackage:Ljava/lang/String;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/app/framework/BlackBoxCore;->getHostPackageName()Ljava/lang/String;

    move-result-object v0

    :goto_0
    return-object v0
.end method

.method public getCurrentAppUid()I
    .locals 1

    iget v0, p0, Lcom/app/framework/BlackBoxCore;->mCurrentAppUid:I

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    iget v0, p0, Lcom/app/framework/BlackBoxCore;->mHostUid:I

    :goto_0
    return v0
.end method

.method public getExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;
    .locals 1

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mExceptionHandler:Ljava/lang/Thread$UncaughtExceptionHandler;

    return-object v0
.end method

.method public getHandler()Landroid/os/Handler;
    .locals 1

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mHandler:Landroid/os/Handler;

    return-object v0
.end method

.method public getHostPackageName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mClientConfiguration:Lcom/app/framework/app/configuration/ClientConfiguration;

    invoke-virtual {v0}, Lcom/app/framework/app/configuration/ClientConfiguration;->getHostPackageName()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getInstalledApplications(II)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Landroid/content/pm/ApplicationInfo;",
            ">;"
        }
    .end annotation

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/app/framework/fake/frameworks/BPackageManager;->getInstalledApplications(II)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public getInstalledPackages(II)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Landroid/content/pm/PackageInfo;",
            ">;"
        }
    .end annotation

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/app/framework/fake/frameworks/BPackageManager;->getInstalledPackages(II)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public getInstalledXPModules()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/app/framework/entity/pm/InstalledModule;",
            ">;"
        }
    .end annotation

    invoke-static {}, Lcom/app/framework/fake/frameworks/BXposedManager;->get()Lcom/app/framework/fake/frameworks/BXposedManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/fake/frameworks/BXposedManager;->getInstalledModules()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public getService(Ljava/lang/String;)Landroid/os/IBinder;
    .locals 1

    invoke-virtual {p0}, Lcom/app/framework/BlackBoxCore;->areServicesAvailable()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-direct {p0, p1}, Lcom/app/framework/BlackBoxCore;->getServiceInternal(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object p1

    return-object p1
.end method

.method public getUsers()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/app/framework/core/system/user/BUserInfo;",
            ">;"
        }
    .end annotation

    invoke-static {}, Lcom/app/framework/fake/frameworks/BUserManager;->get()Lcom/app/framework/fake/frameworks/BUserManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/fake/frameworks/BUserManager;->getUsers()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public installGms(I)Lcom/app/framework/entity/pm/InstallResult;
    .locals 0

    invoke-static {p1}, Lcom/app/framework/core/GmsCore;->installGApps(I)Lcom/app/framework/entity/pm/InstallResult;

    move-result-object p1

    return-object p1
.end method

.method public installPackageAsUser(Landroid/net/Uri;I)Lcom/app/framework/entity/pm/InstallResult;
    .locals 2

    .line 1
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {}, Lcom/app/framework/entity/pm/InstallOption;->installByStorage()Lcom/app/framework/entity/pm/InstallOption;

    move-result-object v1

    invoke-virtual {v1}, Lcom/app/framework/entity/pm/InstallOption;->makeUriFile()Lcom/app/framework/entity/pm/InstallOption;

    move-result-object v1

    invoke-virtual {v0, p1, v1, p2}, Lcom/app/framework/fake/frameworks/BPackageManager;->installPackageAsUser(Ljava/lang/String;Lcom/app/framework/entity/pm/InstallOption;I)Lcom/app/framework/entity/pm/InstallResult;

    move-result-object p1

    return-object p1
.end method

.method public installPackageAsUser(Ljava/io/File;I)Lcom/app/framework/entity/pm/InstallResult;
    .locals 3

    .line 2
    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->getPackageArchiveInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lcom/app/framework/entity/pm/InstallResult;

    invoke-direct {v0}, Lcom/app/framework/entity/pm/InstallResult;-><init>()V

    const-string v1, "Cannot clone BlackBox app from within BlackBox. This would create infinite recursion and is not allowed for security reasons."

    invoke-virtual {v0, v1}, Lcom/app/framework/entity/pm/InstallResult;->installError(Ljava/lang/String;)Lcom/app/framework/entity/pm/InstallResult;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    :cond_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    invoke-static {}, Lcom/app/framework/entity/pm/InstallOption;->installByStorage()Lcom/app/framework/entity/pm/InstallOption;

    move-result-object v1

    invoke-virtual {v0, p1, v1, p2}, Lcom/app/framework/fake/frameworks/BPackageManager;->installPackageAsUser(Ljava/lang/String;Lcom/app/framework/entity/pm/InstallOption;I)Lcom/app/framework/entity/pm/InstallResult;

    move-result-object p1

    return-object p1
.end method

.method public installPackageAsUser(Ljava/lang/String;I)Lcom/app/framework/entity/pm/InstallResult;
    .locals 2

    .line 3
    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance p1, Lcom/app/framework/entity/pm/InstallResult;

    invoke-direct {p1}, Lcom/app/framework/entity/pm/InstallResult;-><init>()V

    const-string p2, "Cannot clone BlackBox app from within BlackBox. This would create infinite recursion and is not allowed for security reasons."

    invoke-virtual {p1, p2}, Lcom/app/framework/entity/pm/InstallResult;->installError(Ljava/lang/String;)Lcom/app/framework/entity/pm/InstallResult;

    move-result-object p1

    return-object p1

    :catch_0
    move-exception p1

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    iget-object p1, p1, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    iget-object p1, p1, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    invoke-static {}, Lcom/app/framework/entity/pm/InstallOption;->installBySystem()Lcom/app/framework/entity/pm/InstallOption;

    move-result-object v1

    invoke-virtual {v0, p1, v1, p2}, Lcom/app/framework/fake/frameworks/BPackageManager;->installPackageAsUser(Ljava/lang/String;Lcom/app/framework/entity/pm/InstallOption;I)Lcom/app/framework/entity/pm/InstallResult;

    move-result-object p1
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    new-instance p2, Lcom/app/framework/entity/pm/InstallResult;

    invoke-direct {p2}, Lcom/app/framework/entity/pm/InstallResult;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Lcom/app/framework/entity/pm/InstallResult;->installError(Ljava/lang/String;)Lcom/app/framework/entity/pm/InstallResult;

    move-result-object p1

    return-object p1
.end method

.method public installXPModule(Landroid/net/Uri;)Lcom/app/framework/entity/pm/InstallResult;
    .locals 3

    .line 1
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {}, Lcom/app/framework/entity/pm/InstallOption;->installByStorage()Lcom/app/framework/entity/pm/InstallOption;

    move-result-object v1

    invoke-virtual {v1}, Lcom/app/framework/entity/pm/InstallOption;->makeXposed()Lcom/app/framework/entity/pm/InstallOption;

    move-result-object v1

    invoke-virtual {v1}, Lcom/app/framework/entity/pm/InstallOption;->makeUriFile()Lcom/app/framework/entity/pm/InstallOption;

    move-result-object v1

    const/4 v2, -0x4

    invoke-virtual {v0, p1, v1, v2}, Lcom/app/framework/fake/frameworks/BPackageManager;->installPackageAsUser(Ljava/lang/String;Lcom/app/framework/entity/pm/InstallOption;I)Lcom/app/framework/entity/pm/InstallResult;

    move-result-object p1

    return-object p1
.end method

.method public installXPModule(Ljava/io/File;)Lcom/app/framework/entity/pm/InstallResult;
    .locals 3

    .line 2
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    invoke-static {}, Lcom/app/framework/entity/pm/InstallOption;->installByStorage()Lcom/app/framework/entity/pm/InstallOption;

    move-result-object v1

    invoke-virtual {v1}, Lcom/app/framework/entity/pm/InstallOption;->makeXposed()Lcom/app/framework/entity/pm/InstallOption;

    move-result-object v1

    const/4 v2, -0x4

    invoke-virtual {v0, p1, v1, v2}, Lcom/app/framework/fake/frameworks/BPackageManager;->installPackageAsUser(Ljava/lang/String;Lcom/app/framework/entity/pm/InstallOption;I)Lcom/app/framework/entity/pm/InstallResult;

    move-result-object p1

    return-object p1
.end method

.method public installXPModule(Ljava/lang/String;)Lcom/app/framework/entity/pm/InstallResult;
    .locals 3

    .line 3
    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p1

    iget-object p1, p1, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    iget-object p1, p1, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    invoke-static {}, Lcom/app/framework/entity/pm/InstallOption;->installBySystem()Lcom/app/framework/entity/pm/InstallOption;

    move-result-object v1

    invoke-virtual {v1}, Lcom/app/framework/entity/pm/InstallOption;->makeXposed()Lcom/app/framework/entity/pm/InstallOption;

    move-result-object v1

    const/4 v2, -0x4

    invoke-virtual {v0, p1, v1, v2}, Lcom/app/framework/fake/frameworks/BPackageManager;->installPackageAsUser(Ljava/lang/String;Lcom/app/framework/entity/pm/InstallOption;I)Lcom/app/framework/entity/pm/InstallResult;

    move-result-object p1
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    new-instance v0, Lcom/app/framework/entity/pm/InstallResult;

    invoke-direct {v0}, Lcom/app/framework/entity/pm/InstallResult;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/app/framework/entity/pm/InstallResult;->installError(Ljava/lang/String;)Lcom/app/framework/entity/pm/InstallResult;

    move-result-object p1

    return-object p1
.end method

.method public isBlackBoxApp(Ljava/io/File;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    if-eqz p1, :cond_1

    :try_start_0
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1, v0}, Landroid/content/pm/PackageManager;->getPackageArchiveInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p1, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_1
    :goto_0
    return v0
.end method

.method public isBlackBoxApp(Ljava/lang/String;)Z
    .locals 1

    .line 2
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public isBlackProcess()Z
    .locals 2

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mProcessType:Lcom/app/framework/BlackBoxCore$ProcessType;

    sget-object v1, Lcom/app/framework/BlackBoxCore$ProcessType;->BAppClient:Lcom/app/framework/BlackBoxCore$ProcessType;

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public isHideRoot()Z
    .locals 1

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mClientConfiguration:Lcom/app/framework/app/configuration/ClientConfiguration;

    invoke-virtual {v0}, Lcom/app/framework/app/configuration/ClientConfiguration;->isHideRoot()Z

    move-result v0

    return v0
.end method

.method public isHideXposed()Z
    .locals 1

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mClientConfiguration:Lcom/app/framework/app/configuration/ClientConfiguration;

    invoke-virtual {v0}, Lcom/app/framework/app/configuration/ClientConfiguration;->isHideXposed()Z

    move-result v0

    return v0
.end method

.method public isInstallGms(I)Z
    .locals 0

    invoke-static {p1}, Lcom/app/framework/core/GmsCore;->isInstalledGoogleService(I)Z

    move-result p1

    return p1
.end method

.method public isInstalled(Ljava/lang/String;I)Z
    .locals 1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/app/framework/fake/frameworks/BPackageManager;->isInstalled(Ljava/lang/String;I)Z

    move-result p1

    return p1
.end method

.method public isInstalledXposedModule(Ljava/lang/String;)Z
    .locals 1

    const/4 v0, -0x4

    invoke-virtual {p0, p1, v0}, Lcom/app/framework/BlackBoxCore;->isInstalled(Ljava/lang/String;I)Z

    move-result p1

    return p1
.end method

.method public isMainProcess()Z
    .locals 2

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mProcessType:Lcom/app/framework/BlackBoxCore$ProcessType;

    sget-object v1, Lcom/app/framework/BlackBoxCore$ProcessType;->Main:Lcom/app/framework/BlackBoxCore$ProcessType;

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public isModuleEnable(Ljava/lang/String;)Z
    .locals 1

    invoke-static {}, Lcom/app/framework/fake/frameworks/BXposedManager;->get()Lcom/app/framework/fake/frameworks/BXposedManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/app/framework/fake/frameworks/BXposedManager;->isModuleEnable(Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public isSandboxedEnvironment()Z
    .locals 1

    iget-boolean v0, p0, Lcom/app/framework/BlackBoxCore;->mIsSandboxedEnvironment:Z

    return v0
.end method

.method public isServerProcess()Z
    .locals 2

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mProcessType:Lcom/app/framework/BlackBoxCore$ProcessType;

    sget-object v1, Lcom/app/framework/BlackBoxCore$ProcessType;->Server:Lcom/app/framework/BlackBoxCore$ProcessType;

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public isServicesAvailable()Z
    .locals 1

    iget-boolean v0, p0, Lcom/app/framework/BlackBoxCore;->mServicesInitialized:Z

    return v0
.end method

.method public isSupportGms()Z
    .locals 1

    invoke-static {}, Lcom/app/framework/core/GmsCore;->isSupportGms()Z

    move-result v0

    return v0
.end method

.method public isXPEnable()Z
    .locals 1

    invoke-static {}, Lcom/app/framework/fake/frameworks/BXposedManager;->get()Lcom/app/framework/fake/frameworks/BXposedManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/fake/frameworks/BXposedManager;->isXPEnable()Z

    move-result v0

    return v0
.end method

.method public isXposedModule(Ljava/io/File;)Z
    .locals 0

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/app/framework/utils/compat/XposedParserCompat;->isXPModule(Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public launchApk(Ljava/lang/String;I)Z
    .locals 1

    invoke-virtual {p0, p1, p2}, Lcom/app/framework/BlackBoxCore;->onBeforeMainLaunchApk(Ljava/lang/String;I)V

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/app/framework/fake/frameworks/BPackageManager;->getLaunchIntentForPackage(Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/app/framework/BlackBoxCore;->startActivity(Landroid/content/Intent;I)V

    const/4 p1, 0x1

    return p1
.end method

.method public onAfterMainActivityOnCreate(Landroid/app/Activity;)V
    .locals 2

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

    invoke-virtual {v1, p1}, Lcom/app/framework/app/configuration/AppLifecycleCallback;->afterMainActivityOnCreate(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public onAfterMainApplicationAttach(Landroid/app/Application;Landroid/content/Context;)V
    .locals 2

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

    invoke-virtual {v1, p1, p2}, Lcom/app/framework/app/configuration/AppLifecycleCallback;->afterMainApplicationAttach(Landroid/app/Application;Landroid/content/Context;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public onBeforeMainActivityOnCreate(Landroid/app/Activity;)V
    .locals 2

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

    invoke-virtual {v1, p1}, Lcom/app/framework/app/configuration/AppLifecycleCallback;->beforeMainActivityOnCreate(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public onBeforeMainApplicationAttach(Landroid/app/Application;Landroid/content/Context;)V
    .locals 2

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

    invoke-virtual {v1, p1, p2}, Lcom/app/framework/app/configuration/AppLifecycleCallback;->beforeMainApplicationAttach(Landroid/app/Application;Landroid/content/Context;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public onBeforeMainLaunchApk(Ljava/lang/String;I)V
    .locals 2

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

    invoke-virtual {v1, p1, p2}, Lcom/app/framework/app/configuration/AppLifecycleCallback;->beforeMainLaunchApk(Ljava/lang/String;I)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public removeAppLifecycleCallback(Lcom/app/framework/app/configuration/AppLifecycleCallback;)V
    .locals 1

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mAppLifecycleCallbacks:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public removeServiceAvailableCallback(Ljava/lang/Runnable;)V
    .locals 2

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mServiceCallbackLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/app/framework/BlackBoxCore;->mServiceAvailableCallbacks:Ljava/util/List;

    invoke-interface {v1, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public requestInstallPackage(Ljava/io/File;I)Z
    .locals 1

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mClientConfiguration:Lcom/app/framework/app/configuration/ClientConfiguration;

    invoke-virtual {v0, p1, p2}, Lcom/app/framework/app/configuration/ClientConfiguration;->requestInstallPackage(Ljava/io/File;I)Z

    move-result p1

    return p1
.end method

.method public resolveUidForOperation(ILjava/lang/String;)I
    .locals 0

    if-lez p1, :cond_0

    const/16 p2, 0x2710

    if-ge p1, p2, :cond_0

    return p1

    :cond_0
    const/16 p2, 0x4e1f

    if-le p1, p2, :cond_1

    return p1

    :cond_1
    :try_start_0
    iget-boolean p2, p0, Lcom/app/framework/BlackBoxCore;->mIsSandboxedEnvironment:Z

    if-eqz p2, :cond_2

    iget p2, p0, Lcom/app/framework/BlackBoxCore;->mCurrentAppUid:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-lez p2, :cond_2

    return p2

    :catch_0
    move-exception p2

    goto :goto_0

    :cond_2
    return p1

    :goto_0
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    return p1
.end method

.method public setCurrentAppUid(ILjava/lang/String;)V
    .locals 0

    iput p1, p0, Lcom/app/framework/BlackBoxCore;->mCurrentAppUid:I

    iput-object p2, p0, Lcom/app/framework/BlackBoxCore;->mCurrentAppPackage:Ljava/lang/String;

    iget p2, p0, Lcom/app/framework/BlackBoxCore;->mHostUid:I

    if-eq p1, p2, :cond_0

    const/16 p2, 0x2710

    if-le p1, p2, :cond_0

    const/16 p2, 0x4e1f

    if-ge p1, p2, :cond_0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/app/framework/BlackBoxCore;->mIsSandboxedEnvironment:Z

    :cond_0
    return-void
.end method

.method public setExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V
    .locals 0

    iput-object p1, p0, Lcom/app/framework/BlackBoxCore;->mExceptionHandler:Ljava/lang/Thread$UncaughtExceptionHandler;

    return-void
.end method

.method public setModuleEnable(Ljava/lang/String;Z)V
    .locals 1

    invoke-static {}, Lcom/app/framework/fake/frameworks/BXposedManager;->get()Lcom/app/framework/fake/frameworks/BXposedManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/app/framework/fake/frameworks/BXposedManager;->setModuleEnable(Ljava/lang/String;Z)V

    return-void
.end method

.method public setXPEnable(Z)V
    .locals 1

    invoke-static {}, Lcom/app/framework/fake/frameworks/BXposedManager;->get()Lcom/app/framework/fake/frameworks/BXposedManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/app/framework/fake/frameworks/BXposedManager;->setXPEnable(Z)V

    return-void
.end method

.method public startActivity(Landroid/content/Intent;I)V
    .locals 1

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore;->mClientConfiguration:Lcom/app/framework/app/configuration/ClientConfiguration;

    invoke-virtual {v0}, Lcom/app/framework/app/configuration/ClientConfiguration;->isEnableLauncherActivity()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p1, p2}, Lcom/app/framework/app/LauncherActivity;->launch(Landroid/content/Intent;I)V

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBActivityManager()Lcom/app/framework/fake/frameworks/BActivityManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/app/framework/fake/frameworks/BActivityManager;->startActivity(Landroid/content/Intent;I)V

    :goto_0
    return-void
.end method

.method public stopPackage(Ljava/lang/String;I)V
    .locals 1

    invoke-static {}, Lcom/app/framework/fake/frameworks/BPackageManager;->get()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/app/framework/fake/frameworks/BPackageManager;->stopPackage(Ljava/lang/String;I)V

    return-void
.end method

.method public uninstallGms(I)Z
    .locals 0

    invoke-static {p1}, Lcom/app/framework/core/GmsCore;->uninstallGApps(I)V

    invoke-static {p1}, Lcom/app/framework/core/GmsCore;->isInstalledGoogleService(I)Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method

.method public uninstallPackage(Ljava/lang/String;)V
    .locals 1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/app/framework/fake/frameworks/BPackageManager;->uninstallPackage(Ljava/lang/String;)V

    return-void
.end method

.method public uninstallPackageAsUser(Ljava/lang/String;I)V
    .locals 1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/app/framework/fake/frameworks/BPackageManager;->uninstallPackageAsUser(Ljava/lang/String;I)V

    return-void
.end method

.method public uninstallXPModule(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/app/framework/BlackBoxCore;->uninstallPackage(Ljava/lang/String;)V

    return-void
.end method

.method public waitForServicesAvailable(J)Z
    .locals 5

    iget-boolean v0, p0, Lcom/app/framework/BlackBoxCore;->mServicesInitialized:Z

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    :goto_0
    iget-boolean v2, p0, Lcom/app/framework/BlackBoxCore;->mServicesInitialized:Z

    if-nez v2, :cond_1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sub-long/2addr v2, v0

    cmp-long v4, v2, p1

    if-gez v4, :cond_1

    const-wide/16 v2, 0x64

    :try_start_0
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V

    const/4 p1, 0x0

    return p1

    :cond_1
    iget-boolean p1, p0, Lcom/app/framework/BlackBoxCore;->mServicesInitialized:Z

    return p1
.end method
