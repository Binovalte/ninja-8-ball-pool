.class public Lcom/app/framework/fake/service/IActivityManagerProxy;
.super Lcom/app/framework/fake/hook/ClassInvocationStub;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ScanClass;
    value = {
        Lcom/app/framework/fake/service/ActivityManagerCommonProxy;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/IActivityManagerProxy$updateConfiguration;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$unregisterUidObserver;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$registerUidObserver;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$setRequestedOrientation;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$SetTaskDescription;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$checkUriPermission;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$checkPermission;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$getCurrentUser;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$getHistoricalProcessExitReasons;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$setServiceForeground;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$GrantUriPermission;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$RegisterReceiver;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$RegisterReceiverWithFeature;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$SendIntentSender;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$PeekService;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$PublishService;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$finishReceiver;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$unregisterReceiver;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$BroadcastIntent;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$BroadcastIntentWithFeature;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$GetIntentSenderWithFeature;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$GetIntentSenderWithSourceToken;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$getUidForIntentSender;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$getPackageForIntentSender;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$GetIntentSender;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$GetServices;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$GetRunningAppProcesses;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$UnbindService;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$BindIsolatedService;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$bindServiceInstance;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$BindService;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$SetActivityLocusContext;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$StopServiceToken;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$StopService;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$StartService;,
        Lcom/app/framework/fake/service/IActivityManagerProxy$GetContentProvider;
    }
.end annotation


# static fields
.field private static final ADVERTISING_ID_ACTION:Ljava/lang/String; = "com.google.android.gms.ads.identifier.service.START"

.field private static final ADVERTISING_ID_DESCRIPTOR:Ljava/lang/String; = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService"

.field public static final TAG:Ljava/lang/String; = "ActivityManagerStub"

.field private static final THREAT_EVENT_ACTIONS:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final TRANSACTION_GET_ID:I = 0x1

.field private static final TRANSACTION_IS_LIMIT_AD_TRACKING_ENABLED:I = 0x2

.field private static final TRANSACTION_IS_LIMIT_AD_TRACKING_ENABLED_NO_ARG:I = 0x6


# direct methods
.method static constructor <clinit>()V
    .locals 14

    new-instance v0, Ljava/util/HashSet;

    const-string v12, "ActiveADBDetected"

    const-string v13, "RuntimeBundleValidationViolation"

    const-string v1, "HookFrameworkDetected"

    const-string v2, "IllegalDisplayEvent"

    const-string v3, "IllegalAccessibilityServiceEvent"

    const-string v4, "FridaDetected"

    const-string v5, "FridaCustomDetected"

    const-string v6, "MagiskManagerDetected"

    const-string v7, "RootedDevice"

    const-string v8, "UnknownSourcesEnabled"

    const-string v9, "DetectUnlockedBootloader"

    const-string v10, "OverlayDetected"

    const-string v11, "DeveloperOptionsEnabled"

    filled-new-array/range {v1 .. v13}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    sput-object v0, Lcom/app/framework/fake/service/IActivityManagerProxy;->THREAT_EVENT_ACTIONS:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;-><init>()V

    return-void
.end method

.method public static BindServiceCommon(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const-string v3, "games"

    const/4 v4, 0x2

    :try_start_0
    aget-object v5, v2, v4

    check-cast v5, Landroid/content/Intent;

    const/4 v6, 0x3

    aget-object v6, v2, v6

    check-cast v6, Ljava/lang/String;

    const/4 v7, 0x4

    aget-object v8, v2, v7

    check-cast v8, Landroid/app/IServiceConnection;

    if-nez v5, :cond_0

    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-virtual {v5}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    move-result-object v10

    const/4 v11, 0x0

    if-eqz v10, :cond_1

    invoke-virtual {v10}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    move-result-object v10
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_1
    move-object v10, v11

    :goto_0
    const-string v12, "com.android.vending"

    const/4 v13, 0x1

    if-eqz v9, :cond_2

    :try_start_1
    const-string v14, "com.google.android.play.core.integrityservice.BIND_INTEGRITY_SERVICE"

    invoke-virtual {v14, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_3

    const-string v14, "com.google.android.play.core.expressintegrityservice.BIND_EXPRESS_INTEGRITY_SERVICE"

    invoke-virtual {v14, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_3

    :cond_2
    if-eqz v10, :cond_4

    const-string v14, "IntegrityService"

    invoke-virtual {v10, v14}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v14

    if-nez v14, :cond_3

    const-string v14, "IntegrityBroker"

    invoke-virtual {v10, v14}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_4

    :cond_3
    new-instance v3, Lcom/app/framework/fake/service/IActivityManagerProxy$1;

    invoke-direct {v3}, Lcom/app/framework/fake/service/IActivityManagerProxy$1;-><init>()V

    new-instance v4, Landroid/content/ComponentName;

    const-string v5, "com.google.android.finsky.integrityservice.IntegrityService"

    invoke-direct {v4, v12, v5}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v8, v4, v3}, Lcom/app/framework/fake/service/IActivityManagerProxy;->deliverFakeConnected(Landroid/app/IServiceConnection;Landroid/content/ComponentName;Landroid/os/IBinder;)V

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :cond_4
    const-string v10, "com.google.android.gms.ads.identifier.service.START"

    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    const-string v14, "com.google.android.gms"

    if-eqz v10, :cond_5

    :try_start_2
    invoke-static {}, Lcom/app/framework/utils/FakeAdvertisingId;->get()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Lcom/app/framework/fake/service/IActivityManagerProxy$2;

    invoke-direct {v4, v3}, Lcom/app/framework/fake/service/IActivityManagerProxy$2;-><init>(Ljava/lang/String;)V

    new-instance v3, Landroid/content/ComponentName;

    const-string v5, "com.google.android.gms.ads.identifier.service.AdvertisingIdService"

    invoke-direct {v3, v14, v5}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v8, v3, v4}, Lcom/app/framework/fake/service/IActivityManagerProxy;->deliverFakeConnected(Landroid/app/IServiceConnection;Landroid/content/ComponentName;Landroid/os/IBinder;)V

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-object v0

    :cond_5
    const-string v10, ""

    if-eqz v9, :cond_6

    :try_start_3
    invoke-virtual {v9}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v9

    goto :goto_1

    :cond_6
    move-object v9, v10

    :goto_1
    invoke-virtual {v5}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    move-result-object v15

    if-eqz v15, :cond_7

    invoke-virtual {v15}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v10

    :cond_7
    invoke-virtual {v9, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v9

    const/4 v15, 0x0

    if-nez v9, :cond_1a

    invoke-virtual {v10, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_8

    goto/16 :goto_5

    :cond_8
    invoke-virtual {v5}, Landroid/content/Intent;->getPackage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    move-result-object v9

    if-eqz v3, :cond_9

    invoke-virtual {v3, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_a

    const-string v10, "com.google.android.gsf"

    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_a

    invoke-virtual {v3, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_a

    const-string v10, "com.google.android.play.games"

    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_a

    :cond_9
    if-eqz v9, :cond_b

    invoke-virtual {v9}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_b

    :cond_a
    const/4 v10, 0x1

    goto :goto_2

    :cond_b
    const/4 v10, 0x0

    :goto_2
    if-eqz v10, :cond_c

    invoke-virtual {v5}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    invoke-static {v9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    :cond_c
    const-string v12, "_B_|_UserId"

    const/4 v14, -0x1

    invoke-virtual {v5, v12, v14}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v12

    if-ne v12, v14, :cond_d

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getUserId()I

    move-result v12

    :cond_d
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object v14

    invoke-virtual {v14, v5, v15, v6, v12}, Lcom/app/framework/fake/frameworks/BPackageManager;->resolveService(Landroid/content/Intent;ILjava/lang/String;I)Landroid/content/pm/ResolveInfo;

    move-result-object v14

    if-eqz v10, :cond_e

    invoke-static {v3}, Lcom/app/framework/core/env/AppSystemEnv;->isGmsPackage(Ljava/lang/String;)Z

    move-result v16

    if-eqz v16, :cond_e

    goto :goto_3

    :cond_e
    const/4 v13, 0x0

    :goto_3
    if-nez v14, :cond_f

    invoke-virtual {v5}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    move-result-object v16

    invoke-static/range {v16 .. v16}, Lcom/app/framework/core/env/AppSystemEnv;->isOpenPackage(Landroid/content/ComponentName;)Z

    move-result v16

    if-nez v16, :cond_f

    if-eqz v13, :cond_18

    :cond_f
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBActivityManager()Lcom/app/framework/fake/frameworks/BActivityManager;

    move-result-object v13

    if-nez v8, :cond_10

    goto :goto_4

    :cond_10
    invoke-interface {v8}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v11

    :goto_4
    invoke-virtual {v13, v5, v11, v6, v12}, Lcom/app/framework/fake/frameworks/BActivityManager;->bindService(Landroid/content/Intent;Landroid/os/IBinder;Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v6

    if-eqz v10, :cond_12

    invoke-virtual {v5}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    invoke-static {v9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    if-eqz v6, :cond_11

    invoke-virtual {v6}, Landroid/content/Intent;->toString()Ljava/lang/String;

    :cond_11
    if-eqz v14, :cond_12

    iget-object v9, v14, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    iget-object v9, v9, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    :cond_12
    if-eqz v8, :cond_14

    invoke-virtual {v5}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    move-result-object v9

    if-nez v9, :cond_13

    if-eqz v14, :cond_13

    new-instance v9, Landroid/content/ComponentName;

    iget-object v11, v14, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    iget-object v12, v11, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    iget-object v11, v11, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    invoke-direct {v9, v12, v11}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5, v9}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    :cond_13
    invoke-static {v8, v5}, Lcom/app/framework/fake/delegate/ServiceConnectionDelegate;->createProxy(Landroid/app/IServiceConnection;Landroid/content/Intent;)Landroid/app/IServiceConnection;

    move-result-object v9

    aput-object v9, v2, v7

    const-class v7, Lcom/ninja/engine/oOoOoooO;

    invoke-static {v7, v8, v15}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/ninja/engine/oOoOoooO;

    invoke-interface {v7}, Lcom/ninja/engine/oOoOoooO;->mDispatcher()Ljava/lang/ref/WeakReference;

    move-result-object v7

    if-eqz v7, :cond_14

    invoke-virtual {v7}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v7

    const-class v8, Lcom/ninja/engine/oOOoO0o;

    invoke-static {v8, v7, v15}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/ninja/engine/oOOoO0o;

    invoke-interface {v7, v9}, Lcom/ninja/engine/oOOoO0o;->_set_mConnection(Ljava/lang/Object;)V

    :cond_14
    if-eqz v6, :cond_15

    invoke-virtual {v6}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    move-result-object v7

    if-eqz v7, :cond_15

    invoke-virtual {v6}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    move-result-object v7

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_15

    invoke-static/range {p2 .. p2}, Lcom/app/framework/fake/service/IActivityManagerProxy;->getFlagsIndex([Ljava/lang/Object;)I

    move-result v7

    if-ltz v7, :cond_15

    aget-object v8, v2, v7

    invoke-static {v8}, Lcom/app/framework/utils/MethodParameterUtils;->toInt(Ljava/lang/Object;)I

    move-result v8

    const v9, 0x7fffffff

    and-int/2addr v8, v9

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    aput-object v8, v2, v7

    :cond_15
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v7

    aput-object v7, v2, p3

    if-eqz v6, :cond_17

    aput-object v6, v2, v4

    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-eqz v10, :cond_16

    invoke-virtual {v5}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    :cond_16
    return-object v3

    :cond_17
    if-eqz v10, :cond_18

    invoke-virtual {v5}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    :cond_18
    if-eqz v3, :cond_19

    invoke-static {v3}, Lcom/app/framework/core/env/AppSystemEnv;->isGmsPackage(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_19

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v3

    aput-object v3, v2, p3

    :cond_19
    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_1a
    :goto_5
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    return-object v0

    :catch_0
    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public static bridge synthetic OooO00o()Ljava/util/Set;
    .locals 1

    .line 1
    sget-object v0, Lcom/app/framework/fake/service/IActivityManagerProxy;->THREAT_EVENT_ACTIONS:Ljava/util/Set;

    return-object v0
.end method

.method public static bridge synthetic OooO0O0(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/app/framework/fake/service/IActivityManagerProxy;->isAudioPermission(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static bridge synthetic OooO0OO(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/app/framework/fake/service/IActivityManagerProxy;->isNetworkPermission(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static bridge synthetic OooO0Oo(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/app/framework/fake/service/IActivityManagerProxy;->isStorageOrMediaPermission(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static bridge synthetic OooO0o0([Ljava/lang/Object;I)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/app/framework/fake/service/IActivityManagerProxy;->isThreatEventFilter([Ljava/lang/Object;I)Z

    move-result p0

    return p0
.end method

.method private static deliverFakeConnected(Landroid/app/IServiceConnection;Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 10

    const/4 v0, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    const-class v4, Landroid/os/IBinder;

    const-class v5, Landroid/content/ComponentName;

    const-string v6, "connected"

    if-nez p0, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v7

    new-array v8, v0, [Ljava/lang/Class;

    aput-object v5, v8, v3

    aput-object v4, v8, v2

    sget-object v9, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v9, v8, v1

    invoke-virtual {v7, v6, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    new-array v0, v0, [Ljava/lang/Object;

    aput-object p1, v0, v3

    aput-object p2, v0, v2

    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    aput-object v8, v0, v1

    invoke-virtual {v7, p0, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p0

    goto :goto_0

    :catch_1
    :try_start_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    new-array v7, v1, [Ljava/lang/Class;

    aput-object v5, v7, v3

    aput-object v4, v7, v2

    invoke-virtual {v0, v6, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v1, v1, [Ljava/lang/Object;

    aput-object p1, v1, v3

    aput-object p2, v1, v2

    invoke-virtual {v0, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :goto_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    :goto_1
    return-void
.end method

.method private static getFlagsIndex([Ljava/lang/Object;)I
    .locals 3

    const/4 v0, 0x5

    :goto_0
    array-length v1, p0

    if-ge v0, v1, :cond_2

    aget-object v1, p0, v0

    instance-of v2, v1, Ljava/lang/Integer;

    if-nez v2, :cond_1

    instance-of v1, v1, Ljava/lang/Long;

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    return v0

    :cond_2
    const/4 p0, -0x1

    return p0
.end method

.method private static isAudioPermission(Ljava/lang/String;)Z
    .locals 2

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    :cond_0
    const-string v1, "android.permission.RECORD_AUDIO"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "android.permission.CAPTURE_AUDIO_OUTPUT"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "android.permission.MODIFY_AUDIO_SETTINGS"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "android.permission.FOREGROUND_SERVICE_MICROPHONE"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "android.permission.FOREGROUND_SERVICE_MEDIA_PROJECTION"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "android.permission.FOREGROUND_SERVICE_CAMERA"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "android.permission.FOREGROUND_SERVICE_LOCATION"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "android.permission.FOREGROUND_SERVICE_HEALTH"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "android.permission.FOREGROUND_SERVICE_DATA_SYNC"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "android.permission.FOREGROUND_SERVICE_SPECIAL_USE"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "android.permission.FOREGROUND_SERVICE_SYSTEM_EXEMPTED"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "android.permission.FOREGROUND_SERVICE_PHONE_CALL"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "android.permission.FOREGROUND_SERVICE_CONNECTED_DEVICE"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2

    :cond_1
    const/4 v0, 0x1

    :cond_2
    return v0
.end method

.method private static isNetworkPermission(Ljava/lang/String;)Z
    .locals 2

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    :cond_0
    const-string v1, "android.permission.INTERNET"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "android.permission.ACCESS_NETWORK_STATE"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "android.permission.ACCESS_WIFI_STATE"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "android.permission.CHANGE_NETWORK_STATE"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "android.permission.CHANGE_WIFI_STATE"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2

    :cond_1
    const/4 v0, 0x1

    :cond_2
    return v0
.end method

.method private static isStorageOrMediaPermission(Ljava/lang/String;)Z
    .locals 3

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    :cond_0
    const-string v1, "android.permission.READ_EXTERNAL_STORAGE"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x1

    if-nez v1, :cond_4

    const-string v1, "android.permission.WRITE_EXTERNAL_STORAGE"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    const-string v1, "android.permission.READ_MEDIA_AUDIO"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "android.permission.READ_MEDIA_VIDEO"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "android.permission.READ_MEDIA_IMAGES"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "android.permission.READ_MEDIA_VISUAL"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "android.permission.READ_MEDIA_AURAL"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "android.permission.ACCESS_MEDIA_LOCATION"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_0

    :cond_2
    const-string v1, "android.permission.READ_MEDIA_AUDIO_USER_SELECTED"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "android.permission.READ_MEDIA_VIDEO_USER_SELECTED"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "android.permission.READ_MEDIA_IMAGES_USER_SELECTED"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const-string v1, "android.permission.READ_MEDIA_AURAL_USER_SELECTED"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    goto :goto_0

    :cond_3
    return v0

    :cond_4
    :goto_0
    return v2
.end method

.method private static isThreatEventFilter([Ljava/lang/Object;I)Z
    .locals 3

    const/4 v0, 0x0

    if-ltz p1, :cond_1

    array-length v1, p0

    if-ge p1, v1, :cond_1

    aget-object p0, p0, p1

    instance-of p1, p0, Landroid/content/IntentFilter;

    if-eqz p1, :cond_1

    check-cast p0, Landroid/content/IntentFilter;

    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0}, Landroid/content/IntentFilter;->countActions()I

    move-result v1

    if-ge p1, v1, :cond_1

    sget-object v1, Lcom/app/framework/fake/service/IActivityManagerProxy;->THREAT_EVENT_ACTIONS:Ljava/util/Set;

    invoke-virtual {p0, p1}, Landroid/content/IntentFilter;->getAction(I)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_1
    return v0
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 3

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isOreo()Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    const-class v0, Lcom/ninja/engine/yR;

    invoke-static {v0, v2, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/yR;

    invoke-interface {v0}, Lcom/ninja/engine/yR;->IActivityManagerSingleton()Ljava/lang/Object;

    move-result-object v2

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isL()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lcom/ninja/engine/oOOo0o;->OooO00o()Lcom/ninja/engine/hQ;

    move-result-object v0

    invoke-interface {v0}, Lcom/ninja/engine/hQ;->gDefault()Ljava/lang/Object;

    move-result-object v2

    :cond_1
    :goto_0
    const-class v0, Lcom/ninja/engine/UD;

    invoke-static {v0, v2, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/UD;

    invoke-interface {v0}, Lcom/ninja/engine/UD;->get()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isOreo()Z

    move-result p1

    const/4 v0, 0x0

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    const-class p1, Lcom/ninja/engine/yR;

    invoke-static {p1, v1, v0}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/yR;

    invoke-interface {p1}, Lcom/ninja/engine/yR;->IActivityManagerSingleton()Ljava/lang/Object;

    move-result-object v1

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isL()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-static {}, Lcom/ninja/engine/oOOo0o;->OooO00o()Lcom/ninja/engine/hQ;

    move-result-object p1

    invoke-interface {p1}, Lcom/ninja/engine/hQ;->gDefault()Ljava/lang/Object;

    move-result-object v1

    :cond_1
    :goto_0
    const-class p1, Lcom/ninja/engine/UD;

    invoke-static {p1, v1, v0}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/UD;

    invoke-interface {p1, p2}, Lcom/ninja/engine/UD;->_set_mInstance(Ljava/lang/Object;)V

    return-void
.end method

.method public invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    :try_start_0
    invoke-super {p0, p1, p2, p3}, Lcom/app/framework/fake/hook/ClassInvocationStub;->invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    invoke-super {p0, p1, p2, p3}, Lcom/app/framework/fake/hook/ClassInvocationStub;->invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :catch_1
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p1

    const-string p2, "set"

    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    const/4 p3, 0x0

    if-nez p2, :cond_6

    const-string p2, "update"

    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_0

    goto :goto_2

    :cond_0
    const-string p2, "get"

    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-nez p2, :cond_6

    const-string p2, "query"

    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_1

    goto :goto_2

    :cond_1
    const-string p2, "start"

    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-nez p2, :cond_5

    const-string p2, "bind"

    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_2

    goto :goto_1

    :cond_2
    const-string p2, "stop"

    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-nez p2, :cond_4

    const-string p2, "unbind"

    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_3
    return-object p3

    :cond_4
    :goto_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :cond_5
    :goto_1
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_6
    :goto_2
    return-object p3
.end method

.method public isBadEnv()Z
    .locals 2

    invoke-virtual {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->getProxyInvocation()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0}, Lcom/app/framework/fake/service/IActivityManagerProxy;->getWho()Ljava/lang/Object;

    move-result-object v1

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public onBindMethod()V
    .locals 2

    invoke-super {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->onBindMethod()V

    new-instance v0, Lcom/app/framework/fake/service/base/PkgMethodProxy;

    const-string v1, "getAppStartMode"

    invoke-direct {v0, v1}, Lcom/app/framework/fake/service/base/PkgMethodProxy;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/PkgMethodProxy;

    const-string v1, "setAppLockedVerifying"

    invoke-direct {v0, v1}, Lcom/app/framework/fake/service/base/PkgMethodProxy;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/PkgMethodProxy;

    const-string v1, "reportJunkFromApp"

    invoke-direct {v0, v1}, Lcom/app/framework/fake/service/base/PkgMethodProxy;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    return-void
.end method
