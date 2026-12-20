.class public Lcom/app/framework/core/system/pm/installer/CopyExecutor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/app/framework/core/system/pm/installer/Executor;


# static fields
.field private static final TAG:Ljava/lang/String; = "CopyExecutor"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private copyFile(Ljava/io/File;Ljava/io/File;)V
    .locals 3

    new-instance v0, Ljava/io/FileInputStream;

    invoke-direct {v0, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    :try_start_0
    new-instance p1, Ljava/io/FileOutputStream;

    invoke-direct {p1, p2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/16 p2, 0x2000

    :try_start_1
    new-array p2, p2, [B

    :goto_0
    invoke-virtual {v0, p2}, Ljava/io/InputStream;->read([B)I

    move-result v1

    if-lez v1, :cond_0

    const/4 v2, 0x0

    invoke-virtual {p1, p2, v2, v1}, Ljava/io/OutputStream;->write([BII)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p2

    goto :goto_1

    :cond_0
    :try_start_2
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    return-void

    :catchall_1
    move-exception p1

    goto :goto_3

    :goto_1
    :try_start_3
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception p1

    :try_start_4
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_3
    :try_start_5
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto :goto_4

    :catchall_3
    move-exception p2

    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_4
    throw p1
.end method


# virtual methods
.method public exec(Lcom/app/framework/core/system/pm/BPackageSettings;Lcom/app/framework/entity/pm/InstallOption;I)I
    .locals 4

    iget-object p3, p1, Lcom/app/framework/core/system/pm/BPackageSettings;->pkg:Lcom/app/framework/core/system/pm/BPackage;

    iget-object p3, p3, Lcom/app/framework/core/system/pm/BPackage;->packageName:Ljava/lang/String;

    invoke-static {p3}, Lcom/app/framework/core/env/BEnvironment;->getAppLibDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object p3

    const/4 v0, -0x1

    const/4 v1, 0x1

    :try_start_0
    invoke-virtual {p2, v1}, Lcom/app/framework/entity/pm/InstallOption;->isFlag(I)Z

    move-result v2

    if-nez v2, :cond_0

    new-instance v2, Ljava/io/File;

    iget-object v3, p1, Lcom/app/framework/core/system/pm/BPackageSettings;->pkg:Lcom/app/framework/core/system/pm/BPackage;

    iget-object v3, v3, Lcom/app/framework/core/system/pm/BPackage;->baseCodePath:Ljava/lang/String;

    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-static {v2, p3}, Lcom/app/framework/utils/NativeUtils;->copyNativeLib(Ljava/io/File;Ljava/io/File;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_4

    :cond_0
    :goto_0
    const/4 p3, 0x2

    invoke-virtual {p2, p3}, Lcom/app/framework/entity/pm/InstallOption;->isFlag(I)Z

    move-result p3

    if-eqz p3, :cond_3

    new-instance p3, Ljava/io/File;

    iget-object v1, p1, Lcom/app/framework/core/system/pm/BPackageSettings;->pkg:Lcom/app/framework/core/system/pm/BPackage;

    iget-object v1, v1, Lcom/app/framework/core/system/pm/BPackage;->baseCodePath:Ljava/lang/String;

    invoke-direct {p3, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    iget-object v1, p1, Lcom/app/framework/core/system/pm/BPackageSettings;->pkg:Lcom/app/framework/core/system/pm/BPackage;

    iget-object v1, v1, Lcom/app/framework/core/system/pm/BPackage;->packageName:Ljava/lang/String;

    invoke-static {v1}, Lcom/app/framework/core/env/BEnvironment;->getBaseApkDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object v1

    const/16 v2, 0x8

    :try_start_1
    invoke-virtual {p2, v2}, Lcom/app/framework/entity/pm/InstallOption;->isFlag(I)Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-static {p3, v1}, Lcom/app/framework/utils/FileUtils;->renameTo(Ljava/io/File;Ljava/io/File;)Z

    move-result p2

    if-nez p2, :cond_2

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_1
    invoke-static {p3, v1}, Lcom/app/framework/utils/FileUtils;->copyFile(Ljava/io/File;Ljava/io/File;)V

    :cond_2
    invoke-virtual {v1}, Ljava/io/File;->setReadOnly()Z

    iget-object p1, p1, Lcom/app/framework/core/system/pm/BPackageSettings;->pkg:Lcom/app/framework/core/system/pm/BPackage;

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Lcom/app/framework/core/system/pm/BPackage;->baseCodePath:Ljava/lang/String;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    return v0

    :cond_3
    invoke-virtual {p2, v1}, Lcom/app/framework/entity/pm/InstallOption;->isFlag(I)Z

    :goto_3
    const/4 p1, 0x0

    return p1

    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    return v0
.end method
