.class public Lcom/app/framework/fake/hook/HookManager;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final TAG:Ljava/lang/String; = "HookManager"

.field private static final sHookManager:Lcom/app/framework/fake/hook/HookManager;


# instance fields
.field private final mInjectors:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/app/framework/fake/hook/IInjectHook;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/app/framework/fake/hook/HookManager;

    invoke-direct {v0}, Lcom/app/framework/fake/hook/HookManager;-><init>()V

    sput-object v0, Lcom/app/framework/fake/hook/HookManager;->sHookManager:Lcom/app/framework/fake/hook/HookManager;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/app/framework/fake/hook/HookManager;->mInjectors:Ljava/util/Map;

    return-void
.end method

.method public static get()Lcom/app/framework/fake/hook/HookManager;
    .locals 1

    sget-object v0, Lcom/app/framework/fake/hook/HookManager;->sHookManager:Lcom/app/framework/fake/hook/HookManager;

    return-object v0
.end method

.method private handleHookError(Lcom/app/framework/fake/hook/IInjectHook;Ljava/lang/Exception;)V
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    const-string p2, "ActivityManager"

    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p2

    if-nez p2, :cond_0

    const-string p2, "PackageManager"

    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p2

    if-nez p2, :cond_0

    const-string p2, "WebView"

    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p2

    if-nez p2, :cond_0

    const-string p2, "ContentProvider"

    invoke-virtual {v0, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p2

    if-eqz p2, :cond_1

    :cond_0
    :try_start_0
    invoke-interface {p1}, Lcom/app/framework/fake/hook/IInjectHook;->isBadEnv()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-interface {p1}, Lcom/app/framework/fake/hook/IInjectHook;->injectHook()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    return-void
.end method


# virtual methods
.method public addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V
    .locals 2

    iget-object v0, p0, Lcom/app/framework/fake/hook/HookManager;->mInjectors:Ljava/util/Map;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public areCriticalHooksInstalled()Z
    .locals 6

    const-string v0, "WebViewProxy"

    const-string v1, "IContentProviderProxy"

    const-string v2, "IActivityManagerProxy"

    const-string v3, "IPackageManagerProxy"

    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    const/4 v3, 0x4

    if-ge v2, v3, :cond_2

    aget-object v3, v0, v2

    iget-object v4, p0, Lcom/app/framework/fake/hook/HookManager;->mInjectors:Ljava/util/Map;

    invoke-interface {v4}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return v1

    :cond_2
    const/4 v0, 0x1

    return v0
.end method

.method public checkAll()V
    .locals 4

    iget-object v0, p0, Lcom/app/framework/fake/hook/HookManager;->mInjectors:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Class;

    iget-object v2, p0, Lcom/app/framework/fake/hook/HookManager;->mInjectors:Ljava/util/Map;

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/app/framework/fake/hook/IInjectHook;

    if-eqz v2, :cond_0

    invoke-interface {v2}, Lcom/app/framework/fake/hook/IInjectHook;->isBadEnv()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    invoke-interface {v2}, Lcom/app/framework/fake/hook/IInjectHook;->injectHook()V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public checkEnv(Ljava/lang/Class;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    iget-object v0, p0, Lcom/app/framework/fake/hook/HookManager;->mInjectors:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/app/framework/fake/hook/IInjectHook;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/app/framework/fake/hook/IInjectHook;->isBadEnv()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    invoke-interface {v0}, Lcom/app/framework/fake/hook/IInjectHook;->injectHook()V

    :cond_0
    return-void
.end method

.method public init()V
    .locals 2

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/BlackBoxCore;->isBlackProcess()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/BlackBoxCore;->isServerProcess()Z

    move-result v0

    if-eqz v0, :cond_a

    :cond_0
    new-instance v0, Lcom/app/framework/fake/service/IDisplayManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IDisplayManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/libcore/OsStub;

    invoke-direct {v0}, Lcom/app/framework/fake/service/libcore/OsStub;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IActivityManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IActivityManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IPackageManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IPackageManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/ITelephonyManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/ITelephonyManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/HCallbackProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/HCallbackProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IAppOpsManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IAppOpsManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/INotificationManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/INotificationManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IAlarmManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IAlarmManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IAppWidgetManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IAppWidgetManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/context/ContentServiceStub;

    invoke-direct {v0}, Lcom/app/framework/fake/service/context/ContentServiceStub;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IWindowManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IWindowManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IUserManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IUserManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/context/RestrictionsManagerStub;

    invoke-direct {v0}, Lcom/app/framework/fake/service/context/RestrictionsManagerStub;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMediaSessionManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMediaSessionManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IAudioServiceProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IAudioServiceProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/ISensorPrivacyManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/ISensorPrivacyManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/ContentResolverProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/ContentResolverProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IWebViewUpdateServiceProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IWebViewUpdateServiceProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/SystemLibraryProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/SystemLibraryProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/ReLinkerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/ReLinkerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/WebViewProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/WebViewProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/WebViewFactoryProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/WebViewFactoryProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/WorkManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/WorkManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/MediaRecorderProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/MediaRecorderProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/AudioRecordProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/AudioRecordProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMiuiSecurityManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/ISettingsProviderProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/ISettingsProviderProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/FeatureFlagUtilsProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/FeatureFlagUtilsProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/MediaRecorderClassProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/MediaRecorderClassProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/SQLiteDatabaseProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/SQLiteDatabaseProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/ClassLoaderProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/ClassLoaderProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/FileSystemProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/FileSystemProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/GmsProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/GmsProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/LevelDbProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/LevelDbProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/DeviceIdProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/DeviceIdProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/GoogleAccountManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/GoogleAccountManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/AuthenticationProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/AuthenticationProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/AndroidIdProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/AndroidIdProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/AudioPermissionProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/AudioPermissionProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/ILocationManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/ILocationManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IStorageManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IStorageManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/ILauncherAppsProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/ILauncherAppsProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IJobServiceProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IJobServiceProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IAccessibilityManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IAccessibilityManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/ITelephonyRegistryProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/ITelephonyRegistryProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IDevicePolicyManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IDevicePolicyManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IAccountManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IAccountManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IConnectivityManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IConnectivityManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IDnsResolverProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IDnsResolverProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IAttributionSourceProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IAttributionSourceProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IContentProviderProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IContentProviderProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/ISettingsSystemProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/ISettingsSystemProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/ISystemSensorManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/ISystemSensorManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IXiaomiAttributionSourceProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IXiaomiAttributionSourceProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IXiaomiSettingsProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IXiaomiSettingsProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IXiaomiMiuiServicesProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IXiaomiMiuiServicesProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IPhoneSubInfoProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IPhoneSubInfoProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IMediaRouterServiceProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IMediaRouterServiceProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IPowerManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IPowerManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IContextHubServiceProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IContextHubServiceProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IVibratorServiceProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IVibratorServiceProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IPersistentDataBlockServiceProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IPersistentDataBlockServiceProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    invoke-static {}, Lcom/app/framework/fake/delegate/AppInstrumentation;->get()Lcom/app/framework/fake/delegate/AppInstrumentation;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IWifiManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IWifiManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IWifiScannerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IWifiScannerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/ApkAssetsProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/ApkAssetsProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/ResourcesManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/ResourcesManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_1

    new-instance v0, Lcom/app/framework/fake/service/ICredentialManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/ICredentialManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    :cond_1
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isS()Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Lcom/app/framework/fake/service/IActivityClientProxy;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/app/framework/fake/service/IActivityClientProxy;-><init>(Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IVpnManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IVpnManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    :cond_2
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isR()Z

    move-result v0

    if-eqz v0, :cond_3

    new-instance v0, Lcom/app/framework/fake/service/IPermissionManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IPermissionManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    :cond_3
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isQ()Z

    move-result v0

    if-eqz v0, :cond_4

    new-instance v0, Lcom/app/framework/fake/service/IActivityTaskManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IActivityTaskManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    :cond_4
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isPie()Z

    move-result v0

    if-eqz v0, :cond_5

    new-instance v0, Lcom/app/framework/fake/service/ISystemUpdateProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/ISystemUpdateProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    :cond_5
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isOreo()Z

    move-result v0

    if-eqz v0, :cond_6

    new-instance v0, Lcom/app/framework/fake/service/IAutofillManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IAutofillManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IDeviceIdentifiersPolicyProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IDeviceIdentifiersPolicyProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IStorageStatsManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IStorageStatsManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    :cond_6
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isN_MR1()Z

    move-result v0

    if-eqz v0, :cond_7

    new-instance v0, Lcom/app/framework/fake/service/IShortcutManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IShortcutManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    :cond_7
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isN()Z

    move-result v0

    if-eqz v0, :cond_8

    new-instance v0, Lcom/app/framework/fake/service/INetworkManagementServiceProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/INetworkManagementServiceProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    :cond_8
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isM()Z

    move-result v0

    if-eqz v0, :cond_9

    new-instance v0, Lcom/app/framework/fake/service/IFingerprintManagerProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IFingerprintManagerProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    new-instance v0, Lcom/app/framework/fake/service/IGraphicsStatsProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IGraphicsStatsProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    :cond_9
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isL()Z

    move-result v0

    if-eqz v0, :cond_a

    new-instance v0, Lcom/app/framework/fake/service/IJobServiceProxy;

    invoke-direct {v0}, Lcom/app/framework/fake/service/IJobServiceProxy;-><init>()V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/HookManager;->addInjector(Lcom/app/framework/fake/hook/IInjectHook;)V

    :cond_a
    invoke-virtual {p0}, Lcom/app/framework/fake/hook/HookManager;->injectAll()V

    return-void
.end method

.method public injectAll()V
    .locals 3

    iget-object v0, p0, Lcom/app/framework/fake/hook/HookManager;->mInjectors:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/app/framework/fake/hook/IInjectHook;

    :try_start_0
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    invoke-interface {v1}, Lcom/app/framework/fake/hook/IInjectHook;->injectHook()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    invoke-direct {p0, v1, v2}, Lcom/app/framework/fake/hook/HookManager;->handleHookError(Lcom/app/framework/fake/hook/IInjectHook;Ljava/lang/Exception;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public reinitializeHooks()V
    .locals 1

    iget-object v0, p0, Lcom/app/framework/fake/hook/HookManager;->mInjectors:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    invoke-virtual {p0}, Lcom/app/framework/fake/hook/HookManager;->init()V

    return-void
.end method
