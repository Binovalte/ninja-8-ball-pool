.class public Lcom/app/framework/fake/service/IPackageManagerProxy;
.super Lcom/app/framework/fake/hook/BinderInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/IPackageManagerProxy$SimpleAudioPermissionHook;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$CheckSelfPermission;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$ShouldShowRequestPermissionRationale;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$RequestPermissions;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$DisableIconLoading;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$SetSplashScreenTheme;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$XiaomiSecurityBypass;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$QueryIntentActivities;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$getComponentEnabledSetting;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$GetSharedLibraries;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$GetInstallerPackageName;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$GetPackagesForUid;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$CanRequestPackageInstalls;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$ResolveContentProvider;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$QueryBroadcastReceivers;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$QueryContentProviders;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$GetApplicationInfo;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$GetInstalledPackages;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$GetInstalledApplications;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$GetServiceInfo;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$GetActivityInfo;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$GetReceiverInfo;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$GetProviderInfo;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$GetPackageUid;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$GetPackageInfo;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$SetComponentEnabledSetting;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$ResolveService;,
        Lcom/app/framework/fake/service/IPackageManagerProxy$ResolveIntent;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "PackageManagerStub"


# direct methods
.method public constructor <init>()V
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x0

    const-class v2, Lcom/ninja/engine/iL;

    invoke-static {v2, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/iL;

    invoke-interface {v0}, Lcom/ninja/engine/iL;->sPackageManager()Landroid/os/IInterface;

    move-result-object v0

    invoke-interface {v0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/fake/hook/BinderInvocationStub;-><init>(Landroid/os/IBinder;)V

    return-void
.end method

.method public static bridge synthetic OooO00o(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/app/framework/fake/service/IPackageManagerProxy;->isAudioPermission(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static bridge synthetic OooO0O0(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/app/framework/fake/service/IPackageManagerProxy;->isNetworkPermission(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static bridge synthetic OooO0OO(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/app/framework/fake/service/IPackageManagerProxy;->isNotificationOrXiaomiPermission(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static bridge synthetic OooO0Oo(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/app/framework/fake/service/IPackageManagerProxy;->isStorageOrMediaPermission(Ljava/lang/String;)Z

    move-result p0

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

.method private static isNotificationOrXiaomiPermission(Ljava/lang/String;)Z
    .locals 3

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    :cond_0
    const-string v1, "android.permission.POST_NOTIFICATIONS"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    return v2

    :cond_1
    const-string v1, "miui.permission.USE_INTERNAL_GENERAL_API"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    const-string v1, "miui.permission.OPTIMIZE_POWER"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    const-string v1, "miui.permission.RUN_IN_BACKGROUND"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    const-string v1, "miui.permission.POST_NOTIFICATIONS"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    const-string v1, "miui.permission.AUTO_START"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    const-string v1, "miui.permission.BACKGROUND_POPUP_WINDOW"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    const-string v1, "miui.permission.SHOW_WHEN_LOCKED"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    const-string v1, "miui.permission.TURN_SCREEN_ON"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2

    goto :goto_0

    :cond_2
    return v0

    :cond_3
    :goto_0
    return v2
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


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x0

    const-class v2, Lcom/ninja/engine/iL;

    invoke-static {v2, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/iL;

    invoke-interface {v0}, Lcom/ninja/engine/iL;->sPackageManager()Landroid/os/IInterface;

    move-result-object v0

    return-object v0
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 4

    const-class p1, Lcom/ninja/engine/iL;

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/iL;

    invoke-interface {p1, p2}, Lcom/ninja/engine/iL;->_set_sPackageManager(Ljava/lang/Object;)V

    const-string p1, "package"

    invoke-virtual {p0, p1}, Lcom/app/framework/fake/hook/BinderInvocationStub;->replaceSystemService(Ljava/lang/String;)V

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object p1

    const-class v2, Lcom/ninja/engine/oOoOoooo;

    invoke-static {v2, p1, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/oOoOoooo;

    invoke-interface {p1}, Lcom/ninja/engine/oOoOoooo;->getSystemContext()Ljava/lang/Object;

    move-result-object p1

    const-class v2, Lcom/ninja/engine/ZM;

    invoke-static {v2, p1, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ninja/engine/ZM;

    invoke-interface {v3}, Lcom/ninja/engine/ZM;->getPackageManager()Landroid/content/pm/PackageManager;

    invoke-static {v2, p1, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/ZM;

    invoke-interface {p1}, Lcom/ninja/engine/ZM;->mPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p1

    if-eqz p1, :cond_0

    const-class v2, Lcom/ninja/engine/SR;

    invoke-static {v2, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/SR;

    invoke-interface {v0}, Lcom/ninja/engine/SR;->disableApplicationInfoCache()Ljava/lang/Void;

    :try_start_0
    const-string v0, "android.app.ApplicationPackageManager"

    invoke-static {v0}, Lcom/app/framework/utils/Reflector;->on(Ljava/lang/String;)Lcom/app/framework/utils/Reflector;

    move-result-object v0

    const-string v1, "mPM"

    invoke-virtual {v0, v1}, Lcom/app/framework/utils/Reflector;->field(Ljava/lang/String;)Lcom/app/framework/utils/Reflector;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/app/framework/utils/Reflector;->set(Ljava/lang/Object;Ljava/lang/Object;)Lcom/app/framework/utils/Reflector;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :cond_0
    :goto_0
    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public onBindMethod()V
    .locals 3

    invoke-super {p0}, Lcom/app/framework/fake/hook/BinderInvocationStub;->onBindMethod()V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "addOnPermissionsChangeListener"

    invoke-direct {v0, v2, v1}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/ValueMethodProxy;

    const-string v2, "removeOnPermissionsChangeListener"

    invoke-direct {v0, v2, v1}, Lcom/app/framework/fake/service/base/ValueMethodProxy;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IPackageManagerProxy$SimpleAudioPermissionHook;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IPackageManagerProxy$SimpleAudioPermissionHook;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IPackageManagerProxy$CheckSelfPermission;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IPackageManagerProxy$CheckSelfPermission;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IPackageManagerProxy$ShouldShowRequestPermissionRationale;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IPackageManagerProxy$ShouldShowRequestPermissionRationale;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IPackageManagerProxy$RequestPermissions;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IPackageManagerProxy$RequestPermissions;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IPackageManagerProxy$DisableIconLoading;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IPackageManagerProxy$DisableIconLoading;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IPackageManagerProxy$SetSplashScreenTheme;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IPackageManagerProxy$SetSplashScreenTheme;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IPackageManagerProxy$XiaomiSecurityBypass;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IPackageManagerProxy$XiaomiSecurityBypass;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IPackageManagerProxy$QueryIntentActivities;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IPackageManagerProxy$QueryIntentActivities;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    return-void
.end method
