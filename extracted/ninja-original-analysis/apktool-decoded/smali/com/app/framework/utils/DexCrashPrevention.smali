.class public Lcom/app/framework/utils/DexCrashPrevention;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;
    }
.end annotation


# static fields
.field private static final PROBLEMATIC_APK_PATTERNS:[Ljava/lang/String;

.field private static final TAG:Ljava/lang/String; = "DexCrashPrevention"

.field private static sIsInitialized:Z = false

.field private static final sPreventionCache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Lcom/app/framework/utils/DexCrashPrevention;->sPreventionCache:Ljava/util/Map;

    const-string v0, "split_config.arm64_v8a.apk"

    const-string v1, "split_config.armeabi_v7a.apk"

    const-string v2, "split_config.xhdpi.apk"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/app/framework/utils/DexCrashPrevention;->PROBLEMATIC_APK_PATTERNS:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic OooO00o(Ljava/io/File;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/app/framework/utils/DexCrashPrevention;->lambda$findBaseApkPath$0(Ljava/io/File;Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static synthetic OooO0O0(Ljava/io/File;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/app/framework/utils/DexCrashPrevention;->lambda$getVirtualAppApkFiles$1(Ljava/io/File;Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method private static attemptCorruptionRecovery(Ljava/lang/String;)Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;
    .locals 5

    const-string v0, "Corruption Recovery"

    const-string v1, "Recovery failed: "

    const-string v2, "Successfully recovered via "

    const/4 v3, 0x0

    :try_start_0
    invoke-static {p0}, Lcom/app/framework/utils/DexFileRecovery;->recoverDexFile(Ljava/lang/String;)Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;

    move-result-object p0

    iget-boolean v4, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->success:Z

    if-eqz v4, :cond_0

    new-instance v1, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->recoveryMethod:Ljava/lang/String;

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2, p0}, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    return-object v1

    :catch_0
    move-exception p0

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->errorMessage:Ljava/lang/String;

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v2, v0, v3, p0}, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;-><init>(Ljava/lang/String;ZLjava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v2

    :goto_0
    new-instance v1, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Error during recovery: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, v0, v3, p0}, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    return-object v1
.end method

.method public static clearCache()V
    .locals 1

    sget-object v0, Lcom/app/framework/utils/DexCrashPrevention;->sPreventionCache:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    return-void
.end method

.method private static findBaseApkPath(Ljava/io/File;)Ljava/lang/String;
    .locals 1

    :try_start_0
    invoke-virtual {p0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lcom/ninja/engine/oOO0OOOO;

    invoke-direct {v0}, Lcom/ninja/engine/oOO0OOOO;-><init>()V

    invoke-virtual {p0, v0}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    move-result-object p0

    if-eqz p0, :cond_0

    array-length v0, p0

    if-lez v0, :cond_0

    const/4 v0, 0x0

    aget-object p0, p0, v0

    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static forcePrevention(Ljava/lang/String;)Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;
    .locals 1

    sget-object v0, Lcom/app/framework/utils/DexCrashPrevention;->sPreventionCache:Ljava/util/Map;

    invoke-interface {v0, p0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p0}, Lcom/app/framework/utils/DexCrashPrevention;->validateAndPreventCorruption(Ljava/lang/String;)Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    move-result-object p0

    return-object p0
.end method

.method public static getPreventionStats()Ljava/lang/String;
    .locals 4

    sget-object v0, Lcom/app/framework/utils/DexCrashPrevention;->sPreventionCache:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    iget-boolean v3, v3, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;->success:Z

    if-eqz v3, :cond_0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Prevention Stats - Successful: "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", Failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", Total Attempts: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v1, Lcom/app/framework/utils/DexCrashPrevention;->sPreventionCache:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->size()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static getStatus()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DEX Crash Prevention Status:\nInitialized: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-boolean v1, Lcom/app/framework/utils/DexCrashPrevention;->sIsInitialized:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, "\nCache Size: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v1, Lcom/app/framework/utils/DexCrashPrevention;->sPreventionCache:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->size()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "\nPrevention Stats: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Lcom/app/framework/utils/DexCrashPrevention;->getPreventionStats()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\nRecovery Stats: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Lcom/app/framework/utils/DexFileRecovery;->getRecoveryStats()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private static getVirtualAppApkFiles()[Ljava/lang/String;
    .locals 4

    :try_start_0
    invoke-static {}, Lcom/app/framework/utils/DexCrashPrevention;->getVirtualAppDirectory()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Lcom/ninja/engine/oOO0OOOo;

    invoke-direct {v0}, Lcom/ninja/engine/oOO0OOOo;-><init>()V

    invoke-virtual {v1, v0}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_1

    array-length v1, v0

    new-array v1, v1, [Ljava/lang/String;

    const/4 v2, 0x0

    :goto_0
    array-length v3, v0

    if-ge v2, v3, :cond_0

    aget-object v3, v0, v2

    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    aput-object v3, v1, v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_0
    return-object v1

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method private static getVirtualAppDirectory()Ljava/lang/String;
    .locals 2

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, v0, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    if-eqz v1, :cond_0

    new-instance v1, Ljava/io/File;

    iget-object v0, v0, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->getParent()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private static handleProblematicSplitApk(Ljava/io/File;)Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;
    .locals 8

    const-string v0, "Split APK Handling"

    const-string v1, "Failed to recover split APK: "

    const-string v2, "Recovered split APK via "

    const-string v3, "Using valid base APK instead of problematic split: "

    const/4 v4, 0x0

    :try_start_0
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    invoke-static {p0}, Lcom/app/framework/utils/DexCrashPrevention;->findBaseApkPath(Ljava/io/File;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x1

    if-eqz v5, :cond_0

    new-instance v7, Ljava/io/File;

    invoke-direct {v7, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-static {v7}, Lcom/app/framework/utils/DexFileRecovery;->isValidApkFile(Ljava/io/File;)Z

    move-result v7

    if-eqz v7, :cond_0

    new-instance p0, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    invoke-virtual {v3, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v0, v6, v1}, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    return-object p0

    :catch_0
    move-exception p0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/app/framework/utils/DexFileRecovery;->recoverDexFile(Ljava/lang/String;)Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;

    move-result-object p0

    iget-boolean v3, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->success:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v5, "Split APK Recovery"

    if-eqz v3, :cond_1

    :try_start_1
    new-instance v1, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->recoveryMethod:Ljava/lang/String;

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, v5, v6, p0}, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    return-object v1

    :cond_1
    new-instance v2, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->errorMessage:Ljava/lang/String;

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v2, v5, v4, p0}, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;-><init>(Ljava/lang/String;ZLjava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object v2

    :goto_0
    new-instance v1, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Error handling split APK: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, v0, v4, p0}, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    return-object v1
.end method

.method private static hookDexFileValidation()V
    .locals 0

    return-void
.end method

.method public static initialize()V
    .locals 1

    sget-boolean v0, Lcom/app/framework/utils/DexCrashPrevention;->sIsInitialized:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-static {}, Lcom/app/framework/utils/DexCrashPrevention;->installProactivePrevention()V

    invoke-static {}, Lcom/app/framework/utils/DexCrashPrevention;->installDexFileValidation()V

    invoke-static {}, Lcom/app/framework/utils/DexCrashPrevention;->installClassLoaderMonitoring()V

    invoke-static {}, Lcom/app/framework/utils/DexCrashPrevention;->installApkIntegrityChecks()V

    const/4 v0, 0x1

    sput-boolean v0, Lcom/app/framework/utils/DexCrashPrevention;->sIsInitialized:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private static installApkIntegrityChecks()V
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/utils/DexCrashPrevention;->setupPeriodicIntegrityChecks()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private static installClassLoaderMonitoring()V
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/utils/DexCrashPrevention;->setupClassLoaderMonitoring()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private static installDexFileValidation()V
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/utils/DexCrashPrevention;->hookDexFileValidation()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private static installProactivePrevention()V
    .locals 1

    :try_start_0
    invoke-static {}, Lcom/app/framework/utils/DexCrashPrevention;->setupApkFileMonitoring()V

    invoke-static {}, Lcom/app/framework/utils/DexCrashPrevention;->prevalidateCriticalApkFiles()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private static isProblematicSplitApk(Ljava/lang/String;)Z
    .locals 5

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    :cond_0
    sget-object v1, Lcom/app/framework/utils/DexCrashPrevention;->PROBLEMATIC_APK_PATTERNS:[Ljava/lang/String;

    array-length v2, v1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_2

    aget-object v4, v1, v3

    invoke-virtual {p0, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    return v0
.end method

.method private static synthetic lambda$findBaseApkPath$0(Ljava/io/File;Ljava/lang/String;)Z
    .locals 0

    const-string p0, ".apk"

    invoke-virtual {p1, p0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_0

    const-string p0, "split_config"

    invoke-virtual {p1, p0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method private static synthetic lambda$getVirtualAppApkFiles$1(Ljava/io/File;Ljava/lang/String;)Z
    .locals 0

    const-string p0, ".apk"

    invoke-virtual {p1, p0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method private static prevalidateCriticalApkFiles()V
    .locals 5

    :try_start_0
    invoke-static {}, Lcom/app/framework/utils/DexCrashPrevention;->getVirtualAppApkFiles()[Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    if-eqz v3, :cond_0

    invoke-static {v3}, Lcom/app/framework/utils/DexCrashPrevention;->validateAndPreventCorruption(Ljava/lang/String;)Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    move-result-object v3

    iget-boolean v4, v3, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;->success:Z

    invoke-virtual {v3}, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;->toString()Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_2

    :cond_0
    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_1
    return-void
.end method

.method private static setupApkFileMonitoring()V
    .locals 2

    :try_start_0
    invoke-static {}, Lcom/app/framework/utils/DexCrashPrevention;->getVirtualAppDirectory()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_0
    :goto_0
    return-void
.end method

.method private static setupClassLoaderMonitoring()V
    .locals 1

    :try_start_0
    const-class v0, Lcom/app/framework/utils/DexCrashPrevention;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private static setupPeriodicIntegrityChecks()V
    .locals 0

    return-void
.end method

.method public static validateAndPreventCorruption(Ljava/lang/String;)Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;
    .locals 6

    const/4 v0, 0x0

    const-string v1, "Validation"

    if-nez p0, :cond_0

    new-instance p0, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    const-string v2, "APK file path is null"

    invoke-direct {p0, v1, v0, v2}, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    return-object p0

    :cond_0
    sget-object v2, Lcom/app/framework/utils/DexCrashPrevention;->sPreventionCache:Ljava/util/Map;

    invoke-interface {v2, p0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    return-object p0

    :cond_1
    :try_start_0
    new-instance v3, Ljava/io/File;

    invoke-direct {v3, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    move-result v4

    if-nez v4, :cond_2

    new-instance v3, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    const-string v4, "APK file does not exist"

    invoke-direct {v3, v1, v0, v4}, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    invoke-interface {v2, p0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v3

    :catch_0
    move-exception v2

    goto :goto_0

    :cond_2
    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/app/framework/utils/DexCrashPrevention;->isProblematicSplitApk(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    invoke-static {v3}, Lcom/app/framework/utils/DexCrashPrevention;->handleProblematicSplitApk(Ljava/io/File;)Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    move-result-object v3

    invoke-interface {v2, p0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v3

    :cond_3
    invoke-static {v3}, Lcom/app/framework/utils/DexFileRecovery;->isValidApkFile(Ljava/io/File;)Z

    move-result v3

    if-eqz v3, :cond_4

    new-instance v3, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    const-string v4, "APK file is valid"

    const/4 v5, 0x1

    invoke-direct {v3, v1, v5, v4}, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    invoke-interface {v2, p0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v3

    :cond_4
    invoke-static {p0}, Lcom/app/framework/utils/DexCrashPrevention;->attemptCorruptionRecovery(Ljava/lang/String;)Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    move-result-object v3

    invoke-interface {v2, p0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v3

    :goto_0
    new-instance v3, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Error during validation: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v3, v1, v0, v2}, Lcom/app/framework/utils/DexCrashPrevention$PreventionResult;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    sget-object v0, Lcom/app/framework/utils/DexCrashPrevention;->sPreventionCache:Ljava/util/Map;

    invoke-interface {v0, p0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v3
.end method
