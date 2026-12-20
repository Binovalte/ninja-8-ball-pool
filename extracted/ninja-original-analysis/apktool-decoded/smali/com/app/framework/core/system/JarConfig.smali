.class public Lcom/app/framework/core/system/JarConfig;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/core/system/JarConfig$JarDefinition;
    }
.end annotation


# static fields
.field public static final CACHE_CLEANUP_INTERVAL_MS:J = 0x493e0L

.field public static final DEFAULT_BUFFER_SIZE:I = 0x2000

.field public static final EMPTY_JAR:Lcom/app/framework/core/system/JarConfig$JarDefinition;

.field public static final ENABLE_ASYNC_LOADING:Z = true

.field public static final ENABLE_FILE_HASHING:Z = true

.field public static final ENABLE_SIZE_VALIDATION:Z = true

.field public static final JUNIT_JAR:Lcom/app/framework/core/system/JarConfig$JarDefinition;

.field public static final MAX_BUFFER_SIZE:I = 0x8000

.field public static final MAX_CACHE_SIZE:I = 0xa

.field public static final MAX_RETRY_ATTEMPTS:I = 0x3

.field public static final MAX_RETRY_DELAY_MS:J = 0x1388L

.field public static final MIN_BUFFER_SIZE:I = 0x400

.field public static final RETRY_DELAY_MS:J = 0x3e8L


# direct methods
.method static constructor <clinit>()V
    .locals 15

    new-instance v7, Lcom/app/framework/core/system/JarConfig$JarDefinition;

    const-string v5, "Empty JAR for fallback DEX loading"

    const/4 v6, 0x1

    const-string v1, "empty.jar"

    const-string v2, "empty.apk"

    const-wide/16 v3, 0x64

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Lcom/app/framework/core/system/JarConfig$JarDefinition;-><init>(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Z)V

    sput-object v7, Lcom/app/framework/core/system/JarConfig;->EMPTY_JAR:Lcom/app/framework/core/system/JarConfig$JarDefinition;

    new-instance v0, Lcom/app/framework/core/system/JarConfig$JarDefinition;

    const-string v13, "JUnit testing framework support"

    const/4 v14, 0x0

    const-string v9, "junit.jar"

    const-string v10, "junit.apk"

    const-wide/16 v11, 0x3e8

    move-object v8, v0

    invoke-direct/range {v8 .. v14}, Lcom/app/framework/core/system/JarConfig$JarDefinition;-><init>(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Z)V

    sput-object v0, Lcom/app/framework/core/system/JarConfig;->JUNIT_JAR:Lcom/app/framework/core/system/JarConfig$JarDefinition;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static getJarDefinition(Ljava/lang/String;)Lcom/app/framework/core/system/JarConfig$JarDefinition;
    .locals 5

    invoke-static {}, Lcom/app/framework/core/system/JarConfig;->getRequiredJars()[Lcom/app/framework/core/system/JarConfig$JarDefinition;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    invoke-virtual {v3}, Lcom/app/framework/core/system/JarConfig$JarDefinition;->getAssetName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    return-object v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static getOptimalBufferSize()I
    .locals 5

    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Runtime;->maxMemory()J

    move-result-wide v0

    const-wide/32 v2, 0x20000000

    cmp-long v4, v0, v2

    if-lez v4, :cond_0

    const v0, 0x8000

    return v0

    :cond_0
    const-wide/32 v2, 0x10000000

    cmp-long v4, v0, v2

    if-lez v4, :cond_1

    const/16 v0, 0x2000

    return v0

    :cond_1
    const/16 v0, 0x400

    return v0
.end method

.method public static getRequiredJars()[Lcom/app/framework/core/system/JarConfig$JarDefinition;
    .locals 3

    const/4 v0, 0x2

    new-array v0, v0, [Lcom/app/framework/core/system/JarConfig$JarDefinition;

    sget-object v1, Lcom/app/framework/core/system/JarConfig;->EMPTY_JAR:Lcom/app/framework/core/system/JarConfig$JarDefinition;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lcom/app/framework/core/system/JarConfig;->JUNIT_JAR:Lcom/app/framework/core/system/JarConfig$JarDefinition;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static validateFile(Ljava/io/File;Lcom/app/framework/core/system/JarConfig$JarDefinition;)Z
    .locals 4

    const/4 v0, 0x0

    if-eqz p0, :cond_2

    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ljava/io/File;->length()J

    move-result-wide v1

    invoke-virtual {p1}, Lcom/app/framework/core/system/JarConfig$JarDefinition;->getMinSize()J

    move-result-wide p0

    cmp-long v3, v1, p0

    if-gez v3, :cond_1

    return v0

    :cond_1
    const/4 p0, 0x1

    return p0

    :cond_2
    :goto_0
    return v0
.end method
