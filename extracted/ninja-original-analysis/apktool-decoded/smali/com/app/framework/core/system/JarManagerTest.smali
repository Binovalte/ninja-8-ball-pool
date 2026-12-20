.class public Lcom/app/framework/core/system/JarManagerTest;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "JarManagerTest"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static testConfiguration()V
    .locals 4

    invoke-static {}, Lcom/app/framework/core/system/JarConfig;->getRequiredJars()[Lcom/app/framework/core/system/JarConfig$JarDefinition;

    move-result-object v0

    array-length v1, v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, v0, v2

    invoke-virtual {v3}, Lcom/app/framework/core/system/JarConfig$JarDefinition;->getAssetName()Ljava/lang/String;

    invoke-virtual {v3}, Lcom/app/framework/core/system/JarConfig$JarDefinition;->getFileName()Ljava/lang/String;

    invoke-virtual {v3}, Lcom/app/framework/core/system/JarConfig$JarDefinition;->getMinSize()J

    invoke-virtual {v3}, Lcom/app/framework/core/system/JarConfig$JarDefinition;->isRequired()Z

    invoke-virtual {v3}, Lcom/app/framework/core/system/JarConfig$JarDefinition;->getDescription()Ljava/lang/String;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/core/system/JarConfig;->getOptimalBufferSize()I

    return-void
.end method

.method private static testJarFileRetrieval(Lcom/app/framework/core/system/JarManager;)V
    .locals 1

    invoke-virtual {p0}, Lcom/app/framework/core/system/JarManager;->getEmptyJar()Ljava/io/File;

    invoke-virtual {p0}, Lcom/app/framework/core/system/JarManager;->getJunitJar()Ljava/io/File;

    const-string v0, "empty.jar"

    invoke-virtual {p0, v0}, Lcom/app/framework/core/system/JarManager;->getJarFile(Ljava/lang/String;)Ljava/io/File;

    return-void
.end method

.method public static testJarManager()V
    .locals 3

    :try_start_0
    invoke-static {}, Lcom/app/framework/core/system/JarManager;->getInstance()Lcom/app/framework/core/system/JarManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/core/system/JarManager;->initializeAsync()V

    const-wide/16 v1, 0x7d0

    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V

    invoke-virtual {v0}, Lcom/app/framework/core/system/JarManager;->isReady()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lcom/app/framework/core/system/JarManager;->initializeSync()V

    :cond_0
    invoke-static {v0}, Lcom/app/framework/core/system/JarManagerTest;->testJarFileRetrieval(Lcom/app/framework/core/system/JarManager;)V

    invoke-virtual {v0}, Lcom/app/framework/core/system/JarManager;->getCacheStats()Ljava/lang/String;

    const-string v1, "empty.jar"

    invoke-virtual {v0, v1}, Lcom/app/framework/core/system/JarManager;->getJarInfo(Ljava/lang/String;)Ljava/lang/String;

    const-string v1, "junit.jar"

    invoke-virtual {v0, v1}, Lcom/app/framework/core/system/JarManager;->getJarInfo(Ljava/lang/String;)Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method
