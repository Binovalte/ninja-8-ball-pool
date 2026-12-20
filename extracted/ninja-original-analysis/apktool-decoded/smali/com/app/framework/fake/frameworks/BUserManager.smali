.class public Lcom/app/framework/fake/frameworks/BUserManager;
.super Lcom/app/framework/fake/frameworks/VirtualServiceManager;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/app/framework/fake/frameworks/VirtualServiceManager<",
        "Lcom/app/framework/core/system/user/IBUserManagerService;",
        ">;"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "BUserManager"

.field private static final sUserManager:Lcom/app/framework/fake/frameworks/BUserManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/app/framework/fake/frameworks/BUserManager;

    invoke-direct {v0}, Lcom/app/framework/fake/frameworks/BUserManager;-><init>()V

    sput-object v0, Lcom/app/framework/fake/frameworks/BUserManager;->sUserManager:Lcom/app/framework/fake/frameworks/BUserManager;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;-><init>()V

    return-void
.end method

.method public static get()Lcom/app/framework/fake/frameworks/BUserManager;
    .locals 1

    sget-object v0, Lcom/app/framework/fake/frameworks/BUserManager;->sUserManager:Lcom/app/framework/fake/frameworks/BUserManager;

    return-object v0
.end method


# virtual methods
.method public createUser(I)Lcom/app/framework/core/system/user/BUserInfo;
    .locals 2

    :try_start_0
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getService()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lcom/app/framework/core/system/user/IBUserManagerService;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/app/framework/core/system/user/IBUserManagerService;->createUser(I)Lcom/app/framework/core/system/user/BUserInfo;

    move-result-object p1
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    return-object p1

    :catch_0
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->clearServiceCache()V

    const-wide/16 v0, 0x64

    :try_start_1
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getService()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lcom/app/framework/core/system/user/IBUserManagerService;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/app/framework/core/system/user/IBUserManagerService;->createUser(I)Lcom/app/framework/core/system/user/BUserInfo;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    return-object p1

    :catch_1
    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public deleteUser(I)V
    .locals 2

    :try_start_0
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getService()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lcom/app/framework/core/system/user/IBUserManagerService;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/app/framework/core/system/user/IBUserManagerService;->deleteUser(I)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    goto :goto_0

    :catch_0
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->clearServiceCache()V

    const-wide/16 v0, 0x64

    :try_start_1
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getService()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lcom/app/framework/core/system/user/IBUserManagerService;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/app/framework/core/system/user/IBUserManagerService;->deleteUser(I)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :cond_0
    :goto_0
    return-void
.end method

.method public getServiceName()Ljava/lang/String;
    .locals 1

    const-string v0, "user_manager"

    return-object v0
.end method

.method public getUsers()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/app/framework/core/system/user/BUserInfo;",
            ">;"
        }
    .end annotation

    :try_start_0
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getService()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lcom/app/framework/core/system/user/IBUserManagerService;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/app/framework/core/system/user/IBUserManagerService;->getUsers()Ljava/util/List;

    move-result-object v0
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    return-object v0

    :catch_0
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->clearServiceCache()V

    const-wide/16 v0, 0x64

    :try_start_1
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getService()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lcom/app/framework/core/system/user/IBUserManagerService;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/app/framework/core/system/user/IBUserManagerService;->getUsers()Ljava/util/List;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    return-object v0

    :catch_1
    :cond_0
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
