.class public Lcom/app/framework/core/system/os/BStorageManagerService;
.super Lcom/app/framework/core/system/os/IBStorageManagerService$Stub;
.source "SourceFile"

# interfaces
.implements Lcom/app/framework/core/system/ISystemService;


# static fields
.field private static final sService:Lcom/app/framework/core/system/os/BStorageManagerService;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/app/framework/core/system/os/BStorageManagerService;

    invoke-direct {v0}, Lcom/app/framework/core/system/os/BStorageManagerService;-><init>()V

    sput-object v0, Lcom/app/framework/core/system/os/BStorageManagerService;->sService:Lcom/app/framework/core/system/os/BStorageManagerService;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/core/system/os/IBStorageManagerService$Stub;-><init>()V

    return-void
.end method

.method public static get()Lcom/app/framework/core/system/os/BStorageManagerService;
    .locals 1

    sget-object v0, Lcom/app/framework/core/system/os/BStorageManagerService;->sService:Lcom/app/framework/core/system/os/BStorageManagerService;

    return-object v0
.end method


# virtual methods
.method public getUriForFile(Ljava/lang/String;)Landroid/net/Uri;
    .locals 3

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {}, Lcom/app/framework/proxy/ProxyManifest;->getProxyFileProvider()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/io/File;

    invoke-direct {v2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v1, v2}, Lcom/app/framework/fake/provider/FileProvider;->getUriForFile(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;)Landroid/net/Uri;

    move-result-object p1

    return-object p1
.end method

.method public getVolumeList(ILjava/lang/String;II)[Landroid/os/storage/StorageVolume;
    .locals 6

    const-class p1, Lcom/ninja/engine/DO;

    const-class p2, Lcom/ninja/engine/VM;

    const/4 p3, 0x0

    const/4 v0, 0x0

    invoke-static {p2, p3, v0}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/VM;

    invoke-interface {v1, v0, v0}, Lcom/ninja/engine/VM;->getVolumeList(II)[Landroid/os/storage/StorageVolume;

    move-result-object v1

    if-nez v1, :cond_0

    return-object p3

    :cond_0
    :try_start_0
    invoke-static {p2, p3, v0}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/ninja/engine/VM;

    invoke-static {}, Landroid/os/Process;->myUid()I

    move-result v1

    invoke-static {v1}, Lcom/app/framework/core/system/user/BUserHandle;->getUserId(I)I

    move-result v1

    invoke-interface {p2, v1, v0}, Lcom/ninja/engine/VM;->getVolumeList(II)[Landroid/os/storage/StorageVolume;

    move-result-object p2

    if-nez p2, :cond_1

    return-object p3

    :cond_1
    array-length v1, p2

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_3

    aget-object v3, p2, v2

    invoke-static {p1, v3, v0}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ninja/engine/DO;

    invoke-static {p4}, Lcom/app/framework/core/env/BEnvironment;->getExternalUserDir(I)Ljava/io/File;

    move-result-object v5

    invoke-interface {v4, v5}, Lcom/ninja/engine/DO;->_set_mPath(Ljava/lang/Object;)V

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isPie()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {p1, v3, v0}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ninja/engine/DO;

    invoke-static {p4}, Lcom/app/framework/core/env/BEnvironment;->getExternalUserDir(I)Ljava/io/File;

    move-result-object v4

    invoke-interface {v3, v4}, Lcom/ninja/engine/DO;->_set_mInternalPath(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_2
    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    return-object p2

    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    return-object p3
.end method

.method public systemReady()V
    .locals 0

    return-void
.end method
