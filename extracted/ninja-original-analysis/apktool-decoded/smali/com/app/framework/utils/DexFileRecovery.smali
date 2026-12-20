.class public Lcom/app/framework/utils/DexFileRecovery;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/utils/DexFileRecovery$AlternativeApkStrategy;,
        Lcom/app/framework/utils/DexFileRecovery$HostAppApkStrategy;,
        Lcom/app/framework/utils/DexFileRecovery$SystemApkStrategy;,
        Lcom/app/framework/utils/DexFileRecovery$DexExtractionStrategy;,
        Lcom/app/framework/utils/DexFileRecovery$BackupRestoreStrategy;,
        Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;,
        Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;
    }
.end annotation


# static fields
.field private static final MAX_RECOVERY_ATTEMPTS:I = 0x3

.field private static final TAG:Ljava/lang/String; = "DexFileRecovery"

.field private static final sRecoveryCache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;",
            ">;"
        }
    .end annotation
.end field

.field private static final sRecoveryStrategies:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Lcom/app/framework/utils/DexFileRecovery;->sRecoveryCache:Ljava/util/Map;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lcom/app/framework/utils/DexFileRecovery;->sRecoveryStrategies:Ljava/util/List;

    invoke-static {}, Lcom/app/framework/utils/DexFileRecovery;->initializeRecoveryStrategies()V

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic OooO00o(Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/app/framework/utils/DexFileRecovery;->lambda$initializeRecoveryStrategies$0(Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;)I

    move-result p0

    return p0
.end method

.method public static clearCache()V
    .locals 1

    sget-object v0, Lcom/app/framework/utils/DexFileRecovery;->sRecoveryCache:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    return-void
.end method

.method public static forceRecovery(Ljava/lang/String;)Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;
    .locals 1

    sget-object v0, Lcom/app/framework/utils/DexFileRecovery;->sRecoveryCache:Ljava/util/Map;

    invoke-interface {v0, p0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p0}, Lcom/app/framework/utils/DexFileRecovery;->recoverDexFile(Ljava/lang/String;)Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;

    move-result-object p0

    return-object p0
.end method

.method public static getRecoveryStats()Ljava/lang/String;
    .locals 4

    sget-object v0, Lcom/app/framework/utils/DexFileRecovery;->sRecoveryCache:Ljava/util/Map;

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

    check-cast v3, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;

    iget-boolean v3, v3, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->success:Z

    if-eqz v3, :cond_0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Recovery Stats - Successful: "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", Failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", Total Attempts: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v1, Lcom/app/framework/utils/DexFileRecovery;->sRecoveryCache:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->size()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private static initializeRecoveryStrategies()V
    .locals 3

    sget-object v0, Lcom/app/framework/utils/DexFileRecovery;->sRecoveryStrategies:Ljava/util/List;

    new-instance v1, Lcom/app/framework/utils/DexFileRecovery$AlternativeApkStrategy;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lcom/app/framework/utils/DexFileRecovery$AlternativeApkStrategy;-><init>(Lcom/ninja/engine/oOO0OOoo;)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    new-instance v1, Lcom/app/framework/utils/DexFileRecovery$HostAppApkStrategy;

    invoke-direct {v1, v2}, Lcom/app/framework/utils/DexFileRecovery$HostAppApkStrategy;-><init>(Lcom/ninja/engine/oOO0Oo0O;)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    new-instance v1, Lcom/app/framework/utils/DexFileRecovery$SystemApkStrategy;

    invoke-direct {v1, v2}, Lcom/app/framework/utils/DexFileRecovery$SystemApkStrategy;-><init>(Lcom/ninja/engine/oOO0Oo0o;)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    new-instance v1, Lcom/app/framework/utils/DexFileRecovery$DexExtractionStrategy;

    invoke-direct {v1, v2}, Lcom/app/framework/utils/DexFileRecovery$DexExtractionStrategy;-><init>(Lcom/ninja/engine/oOO0Oo0;)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    new-instance v1, Lcom/app/framework/utils/DexFileRecovery$BackupRestoreStrategy;

    invoke-direct {v1, v2}, Lcom/app/framework/utils/DexFileRecovery$BackupRestoreStrategy;-><init>(Lcom/ninja/engine/oOO0Oo00;)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    new-instance v1, Lcom/ninja/engine/oOO0OOoO;

    invoke-direct {v1}, Lcom/ninja/engine/oOO0OOoO;-><init>()V

    invoke-static {v0, v1}, Lcom/ninja/engine/oOO0OOo;->OooO00o(Ljava/util/List;Ljava/util/Comparator;)V

    invoke-interface {v0}, Ljava/util/List;->size()I

    return-void
.end method

.method public static isValidApkFile(Ljava/io/File;)Z
    .locals 7

    const/4 v0, 0x0

    if-eqz p0, :cond_3

    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_4

    :cond_0
    :try_start_0
    invoke-virtual {p0}, Ljava/io/File;->length()J

    move-result-wide v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    const-wide/32 v3, 0xf4240

    cmp-long v5, v1, v3

    if-gez v5, :cond_1

    return v0

    :cond_1
    :try_start_1
    new-instance v1, Ljava/util/zip/ZipFile;

    invoke-direct {v1, p0}, Ljava/util/zip/ZipFile;-><init>(Ljava/io/File;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :try_start_2
    const-string v2, "classes.dex"

    invoke-virtual {v1, v2}, Ljava/util/zip/ZipFile;->getEntry(Ljava/lang/String;)Ljava/util/zip/ZipEntry;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Ljava/util/zip/ZipEntry;->getSize()J

    move-result-wide v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const-wide/16 v4, 0x0

    cmp-long v6, v2, v4

    if-lez v6, :cond_2

    const/4 v2, 0x1

    goto :goto_0

    :catchall_0
    move-exception v2

    goto :goto_1

    :cond_2
    const/4 v2, 0x0

    :goto_0
    :try_start_3
    invoke-virtual {v1}, Ljava/util/zip/ZipFile;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    return v2

    :catch_0
    move-exception v1

    goto :goto_3

    :goto_1
    :try_start_4
    invoke-virtual {v1}, Ljava/util/zip/ZipFile;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v1

    :try_start_5
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw v2
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    :goto_3
    :try_start_6
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    return v0

    :catch_1
    move-exception v1

    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_3
    :goto_4
    return v0
.end method

.method private static synthetic lambda$initializeRecoveryStrategies$0(Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;)I
    .locals 0

    invoke-interface {p1}, Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;->getPriority()I

    move-result p1

    invoke-interface {p0}, Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;->getPriority()I

    move-result p0

    invoke-static {p1, p0}, Ljava/lang/Integer;->compare(II)I

    move-result p0

    return p0
.end method

.method public static recoverDexFile(Ljava/lang/String;)Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;
    .locals 4

    if-nez p0, :cond_0

    new-instance p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;

    const-string v0, "Corrupted file path is null"

    invoke-direct {p0, v0}, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;-><init>(Ljava/lang/String;)V

    return-object p0

    :cond_0
    sget-object v0, Lcom/app/framework/utils/DexFileRecovery;->sRecoveryCache:Ljava/util/Map;

    invoke-interface {v0, p0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;

    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    return-object p0

    :cond_1
    sget-object v0, Lcom/app/framework/utils/DexFileRecovery;->sRecoveryStrategies:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;

    :try_start_0
    invoke-interface {v1}, Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;->getName()Ljava/lang/String;

    invoke-interface {v1, p0}, Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;->attemptRecovery(Ljava/lang/String;)Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;

    move-result-object v2

    iget-boolean v3, v2, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->success:Z

    if-eqz v3, :cond_2

    invoke-interface {v1}, Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;->getName()Ljava/lang/String;

    sget-object v3, Lcom/app/framework/utils/DexFileRecovery;->sRecoveryCache:Ljava/util/Map;

    invoke-interface {v3, p0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v2

    :catch_0
    move-exception v2

    goto :goto_1

    :cond_2
    invoke-interface {v1}, Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;->getName()Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :goto_1
    invoke-interface {v1}, Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;->getName()Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    goto :goto_0

    :cond_3
    new-instance v0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;

    const-string v1, "All recovery strategies failed for "

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;-><init>(Ljava/lang/String;)V

    sget-object v1, Lcom/app/framework/utils/DexFileRecovery;->sRecoveryCache:Ljava/util/Map;

    invoke-interface {v1, p0, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method
