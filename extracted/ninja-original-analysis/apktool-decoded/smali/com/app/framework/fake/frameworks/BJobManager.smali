.class public Lcom/app/framework/fake/frameworks/BJobManager;
.super Lcom/app/framework/fake/frameworks/VirtualServiceManager;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/app/framework/fake/frameworks/VirtualServiceManager<",
        "Lcom/app/framework/core/system/am/IBJobManagerService;",
        ">;"
    }
.end annotation


# static fields
.field private static final sJobManager:Lcom/app/framework/fake/frameworks/BJobManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/app/framework/fake/frameworks/BJobManager;

    invoke-direct {v0}, Lcom/app/framework/fake/frameworks/BJobManager;-><init>()V

    sput-object v0, Lcom/app/framework/fake/frameworks/BJobManager;->sJobManager:Lcom/app/framework/fake/frameworks/BJobManager;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;-><init>()V

    return-void
.end method

.method public static get()Lcom/app/framework/fake/frameworks/BJobManager;
    .locals 1

    sget-object v0, Lcom/app/framework/fake/frameworks/BJobManager;->sJobManager:Lcom/app/framework/fake/frameworks/BJobManager;

    return-object v0
.end method


# virtual methods
.method public cancel(Ljava/lang/String;I)I
    .locals 2

    :try_start_0
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getService()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lcom/app/framework/core/system/am/IBJobManagerService;

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getUserId()I

    move-result v1

    invoke-interface {v0, p1, p2, v1}, Lcom/app/framework/core/system/am/IBJobManagerService;->cancel(Ljava/lang/String;II)I

    move-result p1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    const/4 p1, -0x1

    return p1
.end method

.method public cancelAll(Ljava/lang/String;)V
    .locals 2

    :try_start_0
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getService()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lcom/app/framework/core/system/am/IBJobManagerService;

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getUserId()I

    move-result v1

    invoke-interface {v0, p1, v1}, Lcom/app/framework/core/system/am/IBJobManagerService;->cancelAll(Ljava/lang/String;I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_0
    return-void
.end method

.method public getServiceName()Ljava/lang/String;
    .locals 1

    const-string v0, "job_manager"

    return-object v0
.end method

.method public queryJobRecord(Ljava/lang/String;I)Lcom/app/framework/entity/JobRecord;
    .locals 2

    :try_start_0
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getService()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lcom/app/framework/core/system/am/IBJobManagerService;

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getUserId()I

    move-result v1

    invoke-interface {v0, p1, p2, v1}, Lcom/app/framework/core/system/am/IBJobManagerService;->queryJobRecord(Ljava/lang/String;II)Lcom/app/framework/entity/JobRecord;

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

.method public schedule(Landroid/app/job/JobInfo;)Landroid/app/job/JobInfo;
    .locals 2

    :try_start_0
    invoke-virtual {p0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getService()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lcom/app/framework/core/system/am/IBJobManagerService;

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getUserId()I

    move-result v1

    invoke-interface {v0, p1, v1}, Lcom/app/framework/core/system/am/IBJobManagerService;->schedule(Landroid/app/job/JobInfo;I)Landroid/app/job/JobInfo;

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
