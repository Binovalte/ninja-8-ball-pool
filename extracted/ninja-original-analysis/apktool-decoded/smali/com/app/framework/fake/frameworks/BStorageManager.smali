.class public Lcom/app/framework/fake/frameworks/BStorageManager;
.super Lcom/app/framework/fake/frameworks/VirtualServiceManager;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/app/framework/fake/frameworks/VirtualServiceManager<",
        "Lcom/app/framework/core/system/os/IBStorageManagerService;",
        ">;"
    }
.end annotation


# static fields
.field private static final sStorageManager:Lcom/app/framework/fake/frameworks/BStorageManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/app/framework/fake/frameworks/BStorageManager;

    invoke-direct {v0}, Lcom/app/framework/fake/frameworks/BStorageManager;-><init>()V

    sput-object v0, Lcom/app/framework/fake/frameworks/BStorageManager;->sStorageManager:Lcom/app/framework/fake/frameworks/BStorageManager;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;-><init>()V

    return-void
.end method

.method public static get()Lcom/app/framework/fake/frameworks/BStorageManager;
    .locals 1

    sget-object v0, Lcom/app/framework/fake/frameworks/BStorageManager;->sStorageManager:Lcom/app/framework/fake/frameworks/BStorageManager;

    return-object v0
.end method


# virtual methods
.method public getServiceName()Ljava/lang/String;
    .locals 1

    const-string v0, "storage_manager"

    return-object v0
.end method

.method public getUriForFile(Ljava/lang/String;)Landroid/net/Uri;
    .locals 1

    :try_start_0
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getService()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lcom/app/framework/core/system/os/IBStorageManagerService;

    invoke-interface {v0, p1}, Lcom/app/framework/core/system/os/IBStorageManagerService;->getUriForFile(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    const/4 p1, 0x0

    return-object p1
.end method

.method public getVolumeList(ILjava/lang/String;II)[Landroid/os/storage/StorageVolume;
    .locals 1

    :try_start_0
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getService()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lcom/app/framework/core/system/os/IBStorageManagerService;

    invoke-interface {v0, p1, p2, p3, p4}, Lcom/app/framework/core/system/os/IBStorageManagerService;->getVolumeList(ILjava/lang/String;II)[Landroid/os/storage/StorageVolume;

    move-result-object p1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    const/4 p1, 0x0

    new-array p1, p1, [Landroid/os/storage/StorageVolume;

    return-object p1
.end method
