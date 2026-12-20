.class public Lcom/app/framework/fake/service/HCallbackProxy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/app/framework/fake/hook/IInjectHook;
.implements Landroid/os/Handler$Callback;


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field public static final TAG:Ljava/lang/String; = "HCallbackStub"


# instance fields
.field private mBeing:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private mOtherCallback:Landroid/os/Handler$Callback;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/app/framework/fake/service/HCallbackProxy;->mBeing:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method

.method private checkActivityClient()V
    .locals 5

    const-class v0, Lcom/ninja/engine/hN;

    const/4 v1, 0x0

    const/4 v2, 0x0

    :try_start_0
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ninja/engine/hN;

    invoke-interface {v3}, Lcom/ninja/engine/hN;->getActivityClientController()Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/lang/reflect/Proxy;

    if-nez v4, :cond_0

    new-instance v4, Lcom/app/framework/fake/service/IActivityClientProxy;

    invoke-direct {v4, v3}, Lcom/app/framework/fake/service/IActivityClientProxy;-><init>(Ljava/lang/Object;)V

    const/4 v3, 0x1

    invoke-virtual {v4, v3}, Lcom/app/framework/fake/service/IActivityClientProxy;->onlyProxy(Z)V

    invoke-virtual {v4}, Lcom/app/framework/fake/hook/ClassInvocationStub;->injectHook()V

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/hN;

    invoke-interface {v0}, Lcom/ninja/engine/hN;->getInstance()Ljava/lang/Object;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/QM;

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/QM;

    invoke-interface {v0}, Lcom/ninja/engine/QM;->INTERFACE_SINGLETON()Ljava/lang/Object;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/iM;

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/iM;

    invoke-virtual {v4}, Lcom/app/framework/fake/service/IActivityClientProxy;->getProxyInvocation()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ninja/engine/iM;->_set_mKnownInstance(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    :cond_0
    :goto_0
    return-void
.end method

.method private fixLaunchActivityConfiguration(Lcom/ninja/engine/ON;Landroid/content/pm/ActivityInfo;)V
    .locals 5

    .line 1
    :try_start_0
    iget p2, p2, Landroid/content/pm/ActivityInfo;->screenOrientation:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    const/4 v2, 0x6

    .line 8
    if-eq p2, v2, :cond_1

    .line 9
    .line 10
    const/16 v2, 0x8

    .line 11
    .line 12
    if-eq p2, v2, :cond_1

    .line 13
    .line 14
    const/16 v2, 0xb

    .line 15
    .line 16
    if-ne p2, v2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    const/4 v2, 0x1

    .line 22
    :goto_1
    if-eq p2, v1, :cond_2

    .line 23
    .line 24
    const/4 v3, 0x7

    .line 25
    if-eq p2, v3, :cond_2

    .line 26
    .line 27
    const/16 v3, 0x9

    .line 28
    .line 29
    if-eq p2, v3, :cond_2

    .line 30
    .line 31
    const/16 v3, 0xc

    .line 32
    .line 33
    if-ne p2, v3, :cond_3

    .line 34
    .line 35
    :cond_2
    const/4 v0, 0x1

    .line 36
    :cond_3
    if-nez v2, :cond_4

    .line 37
    .line 38
    if-nez v0, :cond_4

    .line 39
    .line 40
    return-void

    .line 41
    :cond_4
    :try_start_1
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    const-string v0, "window"

    .line 46
    .line 47
    invoke-virtual {p2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    check-cast p2, Landroid/view/WindowManager;

    .line 52
    .line 53
    if-eqz p2, :cond_5

    .line 54
    .line 55
    invoke-interface {p2}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 56
    .line 57
    .line 58
    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 59
    goto :goto_2

    .line 60
    :catchall_0
    :cond_5
    const/4 p2, 0x0

    .line 61
    :goto_2
    if-nez p2, :cond_6

    .line 62
    .line 63
    return-void

    .line 64
    :cond_6
    :try_start_2
    new-instance v0, Landroid/util/DisplayMetrics;

    .line 65
    .line 66
    invoke-direct {v0}, Landroid/util/DisplayMetrics;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2, v0}, Landroid/view/Display;->getRealMetrics(Landroid/util/DisplayMetrics;)V

    .line 70
    .line 71
    .line 72
    iget p2, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 73
    .line 74
    iget v3, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 75
    .line 76
    if-eqz v2, :cond_7

    .line 77
    .line 78
    invoke-static {p2, v3}, Ljava/lang/Math;->max(II)I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    invoke-static {p2, v3}, Ljava/lang/Math;->min(II)I

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    const/4 v2, 0x2

    .line 87
    goto :goto_3

    .line 88
    :catchall_1
    move-exception p1

    .line 89
    goto :goto_4

    .line 90
    :cond_7
    invoke-static {p2, v3}, Ljava/lang/Math;->min(II)I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    invoke-static {p2, v3}, Ljava/lang/Math;->max(II)I

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    move v1, v2

    .line 99
    const/4 v2, 0x1

    .line 100
    :goto_3
    new-instance v3, Landroid/content/res/Configuration;

    .line 101
    .line 102
    invoke-direct {v3}, Landroid/content/res/Configuration;-><init>()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 103
    .line 104
    .line 105
    :try_start_3
    invoke-interface {p1}, Lcom/ninja/engine/ON;->mCurConfig()Landroid/content/res/Configuration;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    if-eqz v4, :cond_8

    .line 110
    .line 111
    invoke-virtual {v3, v4}, Landroid/content/res/Configuration;->setTo(Landroid/content/res/Configuration;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 112
    .line 113
    .line 114
    :catchall_2
    :cond_8
    :try_start_4
    iput v2, v3, Landroid/content/res/Configuration;->orientation:I

    .line 115
    .line 116
    int-to-float v1, v1

    .line 117
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 118
    .line 119
    div-float/2addr v1, v0

    .line 120
    float-to-int v1, v1

    .line 121
    iput v1, v3, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 122
    .line 123
    int-to-float p2, p2

    .line 124
    div-float/2addr p2, v0

    .line 125
    float-to-int p2, p2

    .line 126
    iput p2, v3, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 127
    .line 128
    invoke-static {v1, p2}, Ljava/lang/Math;->min(II)I

    .line 129
    .line 130
    .line 131
    move-result p2

    .line 132
    iput p2, v3, Landroid/content/res/Configuration;->smallestScreenWidthDp:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 133
    .line 134
    :try_start_5
    invoke-interface {p1, v3}, Lcom/ninja/engine/ON;->_set_mCurConfig(Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 135
    .line 136
    .line 137
    :catchall_3
    :try_start_6
    new-instance p2, Landroid/content/res/Configuration;

    .line 138
    .line 139
    invoke-direct {p2}, Landroid/content/res/Configuration;-><init>()V

    .line 140
    .line 141
    .line 142
    iput v2, p2, Landroid/content/res/Configuration;->orientation:I

    .line 143
    .line 144
    iget v0, v3, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 145
    .line 146
    iput v0, p2, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 147
    .line 148
    iget v0, v3, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 149
    .line 150
    iput v0, p2, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 151
    .line 152
    iget v0, v3, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 153
    .line 154
    iput v0, p2, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 155
    .line 156
    invoke-interface {p1, p2}, Lcom/ninja/engine/ON;->_set_mOverrideConfig(Ljava/lang/Object;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 157
    .line 158
    .line 159
    goto :goto_5

    .line 160
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    :catchall_4
    :goto_5
    return-void
.end method

.method private getH()Landroid/os/Handler;
    .locals 3

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/oOoOoooo;

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOoOoooo;

    invoke-interface {v0}, Lcom/ninja/engine/oOoOoooo;->mH()Landroid/os/Handler;

    move-result-object v0

    return-object v0
.end method

.method private getHCallback()Landroid/os/Handler$Callback;
    .locals 3

    invoke-direct {p0}, Lcom/app/framework/fake/service/HCallbackProxy;->getH()Landroid/os/Handler;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/Kn;

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/Kn;

    invoke-interface {v0}, Lcom/ninja/engine/Kn;->mCallback()Landroid/os/Handler$Callback;

    move-result-object v0

    return-object v0
.end method

.method private getLaunchActivityItem(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    const-class v0, Lcom/ninja/engine/GS;

    const/4 v1, 0x0

    invoke-static {v0, p1, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/GS;

    invoke-interface {v0}, Lcom/ninja/engine/GS;->mActivityCallbacks()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    return-object v1

    :cond_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    const-class v2, Lcom/ninja/engine/ON;

    invoke-static {v2}, Lcom/ninja/engine/o0oo0ooo;->classReady(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    return-object v0

    :cond_2
    return-object v1
.end method

.method private handleCreateService(Ljava/lang/Object;)Z
    .locals 5

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppPackageName()Ljava/lang/String;

    move-result-object v0

    const-class v2, Lcom/ninja/engine/oo0OoO00;

    invoke-static {v2, p1, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/oo0OoO00;

    invoke-interface {v2}, Lcom/ninja/engine/oo0OoO00;->info()Landroid/content/pm/ServiceInfo;

    move-result-object v2

    iget-object v3, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppPid()I

    move-result v4

    invoke-static {v4}, Lcom/app/framework/proxy/ProxyManifest;->getProxyService(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    iget-object v3, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppPid()I

    move-result v4

    invoke-static {v4}, Lcom/app/framework/proxy/ProxyManifest;->getProxyJobService(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    new-instance p1, Landroid/content/Intent;

    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    new-instance v3, Landroid/content/ComponentName;

    iget-object v2, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    invoke-direct {v3, v0, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBActivityManager()Lcom/app/framework/fake/frameworks/BActivityManager;

    move-result-object v0

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getUserId()I

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {v0, p1, v3, v1, v2}, Lcom/app/framework/fake/frameworks/BActivityManager;->startService(Landroid/content/Intent;Ljava/lang/String;ZI)Landroid/content/ComponentName;

    const/4 p1, 0x1

    return p1

    :cond_0
    return v1
.end method

.method private handleLaunchActivity(Ljava/lang/Object;)Z
    .locals 11

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isPie()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0, p1}, Lcom/app/framework/fake/service/HCallbackProxy;->getLaunchActivityItem(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, p1

    :goto_0
    const/4 v1, 0x0

    if-nez v0, :cond_1

    return v1

    :cond_1
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isPie()Z

    move-result v2

    const-class v3, Lcom/ninja/engine/ON;

    const-class v4, Lcom/ninja/engine/o0O0OOo;

    if-eqz v2, :cond_2

    invoke-static {v3, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/ON;

    invoke-interface {v2}, Lcom/ninja/engine/ON;->mIntent()Landroid/content/Intent;

    move-result-object v2

    const-class v5, Lcom/ninja/engine/GS;

    invoke-static {v5, p1, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/GS;

    invoke-interface {p1}, Lcom/ninja/engine/GS;->mActivityToken()Landroid/os/IBinder;

    move-result-object p1

    goto :goto_1

    :cond_2
    invoke-static {v4, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/o0O0OOo;

    invoke-interface {p1}, Lcom/ninja/engine/o0O0OOo;->intent()Landroid/content/Intent;

    move-result-object v2

    invoke-interface {p1}, Lcom/ninja/engine/o0O0OOo;->token()Landroid/os/IBinder;

    move-result-object p1

    :goto_1
    if-nez v2, :cond_3

    return v1

    :cond_3
    invoke-static {v2}, Lcom/app/framework/proxy/record/ProxyActivityRecord;->create(Landroid/content/Intent;)Lcom/app/framework/proxy/record/ProxyActivityRecord;

    move-result-object v5

    iget-object v6, v5, Lcom/app/framework/proxy/record/ProxyActivityRecord;->mActivityInfo:Landroid/content/pm/ActivityInfo;

    if-eqz v6, :cond_b

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppConfig()Lcom/app/framework/entity/AppConfig;

    move-result-object v7

    const/4 v8, 0x1

    if-nez v7, :cond_6

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBActivityManager()Lcom/app/framework/fake/frameworks/BActivityManager;

    move-result-object p1

    iget-object v7, v6, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    iget-object v9, v6, Landroid/content/pm/ActivityInfo;->processName:Ljava/lang/String;

    iget v10, v5, Lcom/app/framework/proxy/record/ProxyActivityRecord;->mUserId:I

    invoke-virtual {p1, v7, v9, v10}, Lcom/app/framework/fake/frameworks/BActivityManager;->restartProcess(Ljava/lang/String;Ljava/lang/String;I)V

    iget-object p1, v5, Lcom/app/framework/proxy/record/ProxyActivityRecord;->mTarget:Landroid/content/Intent;

    if-nez p1, :cond_4

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBPackageManager()Lcom/app/framework/fake/frameworks/BPackageManager;

    move-result-object p1

    iget-object v7, v6, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    iget v9, v5, Lcom/app/framework/proxy/record/ProxyActivityRecord;->mUserId:I

    invoke-virtual {p1, v7, v9}, Lcom/app/framework/fake/frameworks/BPackageManager;->getLaunchIntentForPackage(Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object p1

    :cond_4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v7

    invoke-virtual {v2, v7}, Landroid/content/Intent;->setExtrasClassLoader(Ljava/lang/ClassLoader;)V

    iget-object v7, v5, Lcom/app/framework/proxy/record/ProxyActivityRecord;->mActivityInfo:Landroid/content/pm/ActivityInfo;

    iget-object v9, v5, Lcom/app/framework/proxy/record/ProxyActivityRecord;->mActivityRecord:Landroid/os/IBinder;

    iget v5, v5, Lcom/app/framework/proxy/record/ProxyActivityRecord;->mUserId:I

    invoke-static {v2, p1, v7, v9, v5}, Lcom/app/framework/proxy/record/ProxyActivityRecord;->saveStub(Landroid/content/Intent;Landroid/content/Intent;Landroid/content/pm/ActivityInfo;Landroid/os/IBinder;I)V

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isPie()Z

    move-result p1

    if-eqz p1, :cond_5

    invoke-static {v3, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/ON;

    invoke-interface {p1, v2}, Lcom/ninja/engine/ON;->_set_mIntent(Ljava/lang/Object;)V

    invoke-interface {p1, v6}, Lcom/ninja/engine/ON;->_set_mInfo(Ljava/lang/Object;)V

    goto :goto_2

    :cond_5
    invoke-static {v4, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/o0O0OOo;

    invoke-interface {p1, v2}, Lcom/ninja/engine/o0O0OOo;->_set_intent(Ljava/lang/Object;)V

    invoke-interface {p1, v6}, Lcom/ninja/engine/o0O0OOo;->_set_activityInfo(Ljava/lang/Object;)V

    :goto_2
    return v8

    :cond_6
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object v2

    invoke-virtual {v2}, Lcom/app/framework/app/BActivityThread;->isInit()Z

    move-result v2

    if-nez v2, :cond_7

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object p1

    iget-object v0, v6, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    iget-object v1, v6, Landroid/content/pm/ActivityInfo;->processName:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Lcom/app/framework/app/BActivityThread;->bindApplication(Ljava/lang/String;Ljava/lang/String;)V

    return v8

    :cond_7
    invoke-static {}, Lcom/ninja/engine/oOOo0o;->OooO00o()Lcom/ninja/engine/hQ;

    move-result-object v2

    invoke-interface {v2}, Lcom/ninja/engine/hQ;->getDefault()Landroid/os/IInterface;

    move-result-object v2

    const-class v7, Lcom/ninja/engine/vQ;

    invoke-static {v7, v2, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/vQ;

    invoke-interface {v2, p1, v1}, Lcom/ninja/engine/vQ;->getTaskForActivity(Landroid/os/IBinder;Z)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getBActivityManager()Lcom/app/framework/fake/frameworks/BActivityManager;

    move-result-object v7

    iget-object v8, v5, Lcom/app/framework/proxy/record/ProxyActivityRecord;->mActivityRecord:Landroid/os/IBinder;

    invoke-virtual {v7, v2, p1, v8}, Lcom/app/framework/fake/frameworks/BActivityManager;->onActivityCreated(ILandroid/os/IBinder;Landroid/os/IBinder;)V

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isTiramisu()Z

    move-result v2

    if-eqz v2, :cond_8

    goto :goto_3

    :cond_8
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isS()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v0

    const-class v2, Lcom/ninja/engine/oOoOoooo;

    invoke-static {v2, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOoOoooo;

    invoke-interface {v0, p1}, Lcom/ninja/engine/oOoOoooo;->getLaunchingActivity(Landroid/os/IBinder;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {v4, p1, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/o0O0OOo;

    iget-object v0, v5, Lcom/app/framework/proxy/record/ProxyActivityRecord;->mTarget:Landroid/content/Intent;

    invoke-interface {p1, v0}, Lcom/ninja/engine/o0O0OOo;->_set_intent(Ljava/lang/Object;)V

    invoke-interface {p1, v6}, Lcom/ninja/engine/o0O0OOo;->_set_activityInfo(Ljava/lang/Object;)V

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/app/BActivityThread;->getPackageInfo()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/ninja/engine/o0O0OOo;->_set_packageInfo(Ljava/lang/Object;)V

    invoke-direct {p0}, Lcom/app/framework/fake/service/HCallbackProxy;->checkActivityClient()V

    goto :goto_4

    :cond_9
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isPie()Z

    move-result p1

    if-eqz p1, :cond_a

    :goto_3
    invoke-static {v3, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/ON;

    iget-object v0, v5, Lcom/app/framework/proxy/record/ProxyActivityRecord;->mTarget:Landroid/content/Intent;

    invoke-interface {p1, v0}, Lcom/ninja/engine/ON;->_set_mIntent(Ljava/lang/Object;)V

    invoke-interface {p1, v6}, Lcom/ninja/engine/ON;->_set_mInfo(Ljava/lang/Object;)V

    invoke-direct {p0, p1, v6}, Lcom/app/framework/fake/service/HCallbackProxy;->fixLaunchActivityConfiguration(Lcom/ninja/engine/ON;Landroid/content/pm/ActivityInfo;)V

    goto :goto_4

    :cond_a
    invoke-static {v4, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/o0O0OOo;

    iget-object v0, v5, Lcom/app/framework/proxy/record/ProxyActivityRecord;->mTarget:Landroid/content/Intent;

    invoke-interface {p1, v0}, Lcom/ninja/engine/o0O0OOo;->_set_intent(Ljava/lang/Object;)V

    invoke-interface {p1, v6}, Lcom/ninja/engine/o0O0OOo;->_set_activityInfo(Ljava/lang/Object;)V

    :cond_b
    :goto_4
    return v1
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 6
    .param p1    # Landroid/os/Message;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/app/framework/fake/service/HCallbackProxy;->mBeing:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v0

    const/4 v2, 0x0

    if-nez v0, :cond_4

    :try_start_0
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isPie()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v3, 0x0

    const-class v4, Lcom/ninja/engine/oooO0OO;

    if-eqz v0, :cond_0

    :try_start_1
    iget v0, p1, Landroid/os/Message;->what:I

    invoke-static {v4, v3, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/oooO0OO;

    invoke-interface {v5}, Lcom/ninja/engine/oooO0OO;->EXECUTE_TRANSACTION()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-ne v0, v5, :cond_1

    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    invoke-direct {p0, v0}, Lcom/app/framework/fake/service/HCallbackProxy;->handleLaunchActivity(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0}, Lcom/app/framework/fake/service/HCallbackProxy;->getH()Landroid/os/Handler;

    move-result-object v0

    invoke-static {p1}, Landroid/os/Message;->obtain(Landroid/os/Message;)Landroid/os/Message;

    move-result-object p1

    :goto_0
    invoke-virtual {v0, p1}, Landroid/os/Handler;->sendMessageAtFrontOfQueue(Landroid/os/Message;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object p1, p0, Lcom/app/framework/fake/service/HCallbackProxy;->mBeing:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    return v1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :try_start_2
    iget v0, p1, Landroid/os/Message;->what:I

    invoke-static {v4, v3, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/oooO0OO;

    invoke-interface {v5}, Lcom/ninja/engine/oooO0OO;->LAUNCH_ACTIVITY()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-ne v0, v5, :cond_1

    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    invoke-direct {p0, v0}, Lcom/app/framework/fake/service/HCallbackProxy;->handleLaunchActivity(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0}, Lcom/app/framework/fake/service/HCallbackProxy;->getH()Landroid/os/Handler;

    move-result-object v0

    invoke-static {p1}, Landroid/os/Message;->obtain(Landroid/os/Message;)Landroid/os/Message;

    move-result-object p1

    goto :goto_0

    :cond_1
    iget v0, p1, Landroid/os/Message;->what:I

    invoke-static {v4, v3, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oooO0OO;

    invoke-interface {v1}, Lcom/ninja/engine/oooO0OO;->CREATE_SERVICE()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v0, v1, :cond_2

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    invoke-direct {p0, p1}, Lcom/app/framework/fake/service/HCallbackProxy;->handleCreateService(Ljava/lang/Object;)Z

    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_1
    iget-object v0, p0, Lcom/app/framework/fake/service/HCallbackProxy;->mBeing:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    return p1

    :cond_2
    :try_start_3
    iget-object v0, p0, Lcom/app/framework/fake/service/HCallbackProxy;->mOtherCallback:Landroid/os/Handler$Callback;

    if-eqz v0, :cond_3

    invoke-interface {v0, p1}, Landroid/os/Handler$Callback;->handleMessage(Landroid/os/Message;)Z

    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_1

    :cond_3
    iget-object p1, p0, Lcom/app/framework/fake/service/HCallbackProxy;->mBeing:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    return v2

    :goto_2
    iget-object v0, p0, Lcom/app/framework/fake/service/HCallbackProxy;->mBeing:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    throw p1

    :cond_4
    return v2
.end method

.method public injectHook()V
    .locals 3

    invoke-direct {p0}, Lcom/app/framework/fake/service/HCallbackProxy;->getHCallback()Landroid/os/Handler$Callback;

    move-result-object v0

    iput-object v0, p0, Lcom/app/framework/fake/service/HCallbackProxy;->mOtherCallback:Landroid/os/Handler$Callback;

    if-eqz v0, :cond_1

    if-eq v0, p0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/app/framework/fake/service/HCallbackProxy;->mOtherCallback:Landroid/os/Handler$Callback;

    :cond_1
    invoke-direct {p0}, Lcom/app/framework/fake/service/HCallbackProxy;->getH()Landroid/os/Handler;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/Kn;

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/Kn;

    invoke-interface {v0, p0}, Lcom/ninja/engine/Kn;->_set_mCallback(Ljava/lang/Object;)V

    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    invoke-direct {p0}, Lcom/app/framework/fake/service/HCallbackProxy;->getHCallback()Landroid/os/Handler$Callback;

    move-result-object v0

    if-eqz v0, :cond_0

    if-eq v0, p0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method
