.class public Lcom/app/framework/core/system/pm/installer/CreateUserExecutor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/app/framework/core/system/pm/installer/Executor;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public exec(Lcom/app/framework/core/system/pm/BPackageSettings;Lcom/app/framework/entity/pm/InstallOption;I)I
    .locals 0

    iget-object p1, p1, Lcom/app/framework/core/system/pm/BPackageSettings;->pkg:Lcom/app/framework/core/system/pm/BPackage;

    iget-object p1, p1, Lcom/app/framework/core/system/pm/BPackage;->packageName:Ljava/lang/String;

    invoke-static {p1, p3}, Lcom/app/framework/core/env/BEnvironment;->getDataLibDir(Ljava/lang/String;I)Ljava/io/File;

    move-result-object p2

    invoke-static {p2}, Lcom/app/framework/utils/FileUtils;->deleteDir(Ljava/io/File;)I

    invoke-static {p1, p3}, Lcom/app/framework/core/env/BEnvironment;->getDataDir(Ljava/lang/String;I)Ljava/io/File;

    move-result-object p2

    invoke-static {p2}, Lcom/app/framework/utils/FileUtils;->mkdirs(Ljava/io/File;)V

    invoke-static {p1, p3}, Lcom/app/framework/core/env/BEnvironment;->getDataCacheDir(Ljava/lang/String;I)Ljava/io/File;

    move-result-object p2

    invoke-static {p2}, Lcom/app/framework/utils/FileUtils;->mkdirs(Ljava/io/File;)V

    invoke-static {p1, p3}, Lcom/app/framework/core/env/BEnvironment;->getDataFilesDir(Ljava/lang/String;I)Ljava/io/File;

    move-result-object p2

    invoke-static {p2}, Lcom/app/framework/utils/FileUtils;->mkdirs(Ljava/io/File;)V

    invoke-static {p1, p3}, Lcom/app/framework/core/env/BEnvironment;->getDataDatabasesDir(Ljava/lang/String;I)Ljava/io/File;

    move-result-object p2

    invoke-static {p2}, Lcom/app/framework/utils/FileUtils;->mkdirs(Ljava/io/File;)V

    invoke-static {p1, p3}, Lcom/app/framework/core/env/BEnvironment;->getDeDataDir(Ljava/lang/String;I)Ljava/io/File;

    move-result-object p1

    invoke-static {p1}, Lcom/app/framework/utils/FileUtils;->mkdirs(Ljava/io/File;)V

    const/4 p1, 0x0

    return p1
.end method
