.class public Lcom/app/framework/fake/service/IActivityManagerProxy$GetIntentSender;
.super Lcom/app/framework/fake/hook/MethodHook;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ProxyMethod;
    value = "getIntentSender"
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/fake/service/IActivityManagerProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "GetIntentSender"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/MethodHook;-><init>()V

    return-void
.end method

.method private getIntentsIndex([Ljava/lang/Object;)I
    .locals 2

    const/4 v0, 0x0

    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_1

    aget-object v1, p1, v0

    instance-of v1, v1, [Landroid/content/Intent;

    if-eqz v1, :cond_0

    return v0

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isR()Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x6

    return p1

    :cond_2
    const/4 p1, 0x5

    return p1
.end method


# virtual methods
.method public hook(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    const/4 v0, 0x0

    aget-object v1, p3, v0

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-direct {p0, p3}, Lcom/app/framework/fake/service/IActivityManagerProxy$GetIntentSender;->getIntentsIndex([Ljava/lang/Object;)I

    move-result v2

    aget-object v2, p3, v2

    check-cast v2, [Landroid/content/Intent;

    invoke-static {p3}, Lcom/app/framework/utils/MethodParameterUtils;->replaceFirstAppPkg([Ljava/lang/Object;)Ljava/lang/String;

    const/4 v3, 0x0

    :goto_0
    array-length v4, v2

    if-ge v3, v4, :cond_1

    aget-object v4, v2, v3

    const/4 v5, 0x2

    if-eq v1, v5, :cond_0

    goto :goto_1

    :cond_0
    new-instance v5, Landroid/content/Intent;

    invoke-direct {v5}, Landroid/content/Intent;-><init>()V

    new-instance v6, Landroid/content/ComponentName;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v7

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppPid()I

    move-result v8

    invoke-static {v8}, Lcom/app/framework/proxy/ProxyManifest;->getProxyPendingActivity(I)Ljava/lang/String;

    move-result-object v8

    invoke-direct {v6, v7, v8}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5, v6}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getUserId()I

    move-result v6

    invoke-static {v5, v4, v6}, Lcom/app/framework/proxy/record/ProxyPendingRecord;->saveStub(Landroid/content/Intent;Landroid/content/Intent;I)V

    aput-object v5, v2, v3

    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {p2, p1, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/IInterface;

    if-eqz p1, :cond_3

    invoke-static {}, Lcom/app/framework/fake/frameworks/BPackageManager;->get()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object p2

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getCallingBUid()I

    move-result p3

    invoke-virtual {p2, p3}, Lcom/app/framework/fake/frameworks/BPackageManager;->getPackagesForUid(I)[Ljava/lang/String;

    move-result-object p2

    array-length p3, p2

    const/4 v1, 0x1

    if-ge p3, v1, :cond_2

    new-array p2, v1, [Ljava/lang/String;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object p3

    aput-object p3, p2, v0

    :cond_2
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBActivityManager()Lcom/app/framework/fake/frameworks/BActivityManager;

    move-result-object p3

    invoke-interface {p1}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v1

    aget-object p2, p2, v0

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getCallingBUid()I

    move-result v0

    invoke-virtual {p3, v1, p2, v0}, Lcom/app/framework/fake/frameworks/BActivityManager;->getIntentSender(Landroid/os/IBinder;Ljava/lang/String;I)V

    :cond_3
    return-object p1
.end method
