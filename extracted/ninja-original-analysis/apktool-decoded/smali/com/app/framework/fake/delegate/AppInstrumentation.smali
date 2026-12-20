.class public final Lcom/app/framework/fake/delegate/AppInstrumentation;
.super Lcom/app/framework/fake/delegate/BaseInstrumentationDelegate;
.source "SourceFile"

# interfaces
.implements Lcom/app/framework/fake/hook/IInjectHook;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/delegate/AppInstrumentation$LifecycleCallbackHookList;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field private static final TAG:Ljava/lang/String; = "AppInstrumentation"

.field private static sAppInstrumentation:Lcom/app/framework/fake/delegate/AppInstrumentation; = null

.field private static volatile sCreatingActivity:Landroid/app/Activity; = null

.field private static volatile sCreatingBundle:Landroid/os/Bundle; = null

.field private static sGuestClassLoader:Ljava/lang/ClassLoader; = null

.field private static sLifecycleHookInstalled:Z = false

.field private static sPendingResultReceiver:Landroid/os/ResultReceiver;

.field private static sPreApiTokenReceiver:Landroid/content/BroadcastReceiver;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/delegate/BaseInstrumentationDelegate;-><init>()V

    return-void
.end method

.method public static bridge synthetic OooO00o()Landroid/app/Activity;
    .locals 1

    .line 1
    sget-object v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sCreatingActivity:Landroid/app/Activity;

    return-object v0
.end method

.method public static bridge synthetic OooO0O0()Landroid/os/Bundle;
    .locals 1

    .line 1
    sget-object v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sCreatingBundle:Landroid/os/Bundle;

    return-object v0
.end method

.method public static bridge synthetic OooO0OO()Ljava/lang/ClassLoader;
    .locals 1

    .line 1
    sget-object v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sGuestClassLoader:Ljava/lang/ClassLoader;

    return-object v0
.end method

.method public static bridge synthetic OooO0Oo()Landroid/os/ResultReceiver;
    .locals 1

    .line 1
    sget-object v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sPendingResultReceiver:Landroid/os/ResultReceiver;

    return-object v0
.end method

.method public static bridge synthetic OooO0o(Landroid/os/ResultReceiver;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sPendingResultReceiver:Landroid/os/ResultReceiver;

    return-void
.end method

.method public static bridge synthetic OooO0o0(Ljava/lang/ClassLoader;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sGuestClassLoader:Ljava/lang/ClassLoader;

    return-void
.end method

.method public static bridge synthetic OooO0oO(Landroid/content/BroadcastReceiver;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sPreApiTokenReceiver:Landroid/content/BroadcastReceiver;

    return-void
.end method

.method private checkActivity(Landroid/app/Activity;)V
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/app/framework/utils/HackAppUtils;->enableQQLogOutput(Ljava/lang/String;Ljava/lang/ClassLoader;)V

    invoke-direct {p0}, Lcom/app/framework/fake/delegate/AppInstrumentation;->checkHCallback()V

    invoke-static {}, Lcom/app/framework/fake/hook/HookManager;->get()Lcom/app/framework/fake/hook/HookManager;

    move-result-object v0

    const-class v1, Lcom/app/framework/fake/service/IActivityClientProxy;

    invoke-virtual {v0, v1}, Lcom/app/framework/fake/hook/HookManager;->checkEnv(Ljava/lang/Class;)V

    const-class v0, Lcom/ninja/engine/yN;

    const/4 v1, 0x0

    invoke-static {v0, p1, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/yN;

    invoke-interface {v0}, Lcom/ninja/engine/yN;->mActivityInfo()Landroid/content/pm/ActivityInfo;

    move-result-object v0

    iget v1, v0, Landroid/content/pm/ActivityInfo;->screenOrientation:I

    invoke-static {p1, v1}, Lcom/app/framework/utils/compat/ActivityManagerCompat;->setActivityOrientation(Landroid/app/Activity;I)V

    invoke-direct {p0, p1, v0}, Lcom/app/framework/fake/delegate/AppInstrumentation;->fixDisplayDimensions(Landroid/app/Activity;Landroid/content/pm/ActivityInfo;)V

    invoke-static {p1}, Lcom/app/framework/utils/compat/ContextCompat;->fix(Landroid/content/Context;)V

    invoke-static {p1}, Lcom/app/framework/utils/compat/ActivityCompat;->fix(Landroid/app/Activity;)V

    iget v1, v0, Landroid/content/pm/ActivityInfo;->theme:I

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p1

    iget v0, v0, Landroid/content/pm/ActivityInfo;->theme:I

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    :cond_0
    return-void
.end method

.method private checkHCallback()V
    .locals 2

    invoke-static {}, Lcom/app/framework/fake/hook/HookManager;->get()Lcom/app/framework/fake/hook/HookManager;

    move-result-object v0

    const-class v1, Lcom/app/framework/fake/service/HCallbackProxy;

    invoke-virtual {v0, v1}, Lcom/app/framework/fake/hook/HookManager;->checkEnv(Ljava/lang/Class;)V

    return-void
.end method

.method private checkInstrumentation(Landroid/app/Instrumentation;)Z
    .locals 9

    instance-of v0, p1, Lcom/app/framework/fake/delegate/AppInstrumentation;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-class v2, Landroid/app/Instrumentation;

    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_1

    return v4

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    move-result-object v3

    array-length v5, v3

    const/4 v6, 0x0

    :goto_0
    if-ge v6, v5, :cond_3

    aget-object v7, v3, v6

    invoke-virtual {v7}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v8

    invoke-virtual {v2, v8}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v8

    if-eqz v8, :cond_2

    invoke-virtual {v7, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    :try_start_0
    invoke-virtual {v7, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    instance-of v7, v7, Lcom/app/framework/fake/delegate/AppInstrumentation;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v7, :cond_2

    return v1

    :catch_0
    return v4

    :cond_2
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {v0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    return v4
.end method

.method private fixDisplayDimensions(Landroid/app/Activity;Landroid/content/pm/ActivityInfo;)V
    .locals 13

    :try_start_0
    iget p2, p2, Landroid/content/pm/ActivityInfo;->screenOrientation:I

    invoke-direct {p0, p2}, Lcom/app/framework/fake/delegate/AppInstrumentation;->isLandscapeOrientation(I)Z

    move-result v0

    invoke-direct {p0, p2}, Lcom/app/framework/fake/delegate/AppInstrumentation;->isPortraitOrientation(I)Z

    move-result p2

    if-nez v0, :cond_0

    if-nez p2, :cond_0

    return-void

    :cond_0
    invoke-virtual {p1}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v1

    invoke-interface {v1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v1

    if-nez v1, :cond_1

    return-void

    :cond_1
    new-instance v2, Landroid/util/DisplayMetrics;

    invoke-direct {v2}, Landroid/util/DisplayMetrics;-><init>()V

    invoke-virtual {v1, v2}, Landroid/view/Display;->getRealMetrics(Landroid/util/DisplayMetrics;)V

    iget v1, v2, Landroid/util/DisplayMetrics;->widthPixels:I

    iget v3, v2, Landroid/util/DisplayMetrics;->heightPixels:I

    if-eqz v0, :cond_2

    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    move-result v4

    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    move-result v5

    const/4 v6, 0x2

    goto :goto_0

    :cond_2
    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    move-result v4

    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    move-result v5

    const/4 v6, 0x1

    :goto_0
    if-eqz v0, :cond_3

    if-ge v1, v3, :cond_4

    :cond_3
    if-eqz p2, :cond_5

    if-lt v3, v1, :cond_5

    :cond_4
    return-void

    :cond_5
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p2

    if-eqz p2, :cond_6

    const/16 v0, 0x400

    invoke-virtual {p2, v0}, Landroid/view/Window;->addFlags(I)V

    const/16 v0, 0x800

    invoke-virtual {p2, v0}, Landroid/view/Window;->clearFlags(I)V

    invoke-virtual {p2, v4, v5}, Landroid/view/Window;->setLayout(II)V

    :cond_6
    iget p2, v2, Landroid/util/DisplayMetrics;->density:F

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    move-object v7, p0

    move v9, v4

    move v10, v5

    move v11, v6

    move v12, p2

    invoke-direct/range {v7 .. v12}, Lcom/app/framework/fake/delegate/AppInstrumentation;->fixResourcesDisplayMetrics(Landroid/content/res/Resources;IIIF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    if-eqz v8, :cond_7

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    if-eq v8, v0, :cond_7

    move-object v7, p0

    move v9, v4

    move v10, v5

    move v11, v6

    move v12, p2

    invoke-direct/range {v7 .. v12}, Lcom/app/framework/fake/delegate/AppInstrumentation;->fixResourcesDisplayMetrics(Landroid/content/res/Resources;IIIF)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :cond_7
    :goto_1
    :try_start_3
    invoke-virtual {p1}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v0

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    if-eqz v8, :cond_8

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    if-eq v8, p1, :cond_8

    move-object v7, p0

    move v9, v4

    move v10, v5

    move v11, v6

    move v12, p2

    invoke-direct/range {v7 .. v12}, Lcom/app/framework/fake/delegate/AppInstrumentation;->fixResourcesDisplayMetrics(Landroid/content/res/Resources;IIIF)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p1

    :try_start_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    :cond_8
    :goto_2
    return-void
.end method

.method private fixResourcesDisplayMetrics(Landroid/content/res/Resources;IIIF)V
    .locals 3

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    if-eqz v0, :cond_1

    iput p2, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    iput p3, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    :cond_1
    new-instance v1, Landroid/content/res/Configuration;

    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    iput p4, v1, Landroid/content/res/Configuration;->orientation:I

    int-to-float p2, p2

    div-float/2addr p2, p5

    float-to-int p2, p2

    iput p2, v1, Landroid/content/res/Configuration;->screenWidthDp:I

    int-to-float p3, p3

    div-float/2addr p3, p5

    float-to-int p3, p3

    iput p3, v1, Landroid/content/res/Configuration;->screenHeightDp:I

    invoke-static {p2, p3}, Ljava/lang/Math;->min(II)I

    move-result p2

    iput p2, v1, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    invoke-virtual {p1, v1, v0}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    return-void
.end method

.method public static get()Lcom/app/framework/fake/delegate/AppInstrumentation;
    .locals 2

    sget-object v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sAppInstrumentation:Lcom/app/framework/fake/delegate/AppInstrumentation;

    if-nez v0, :cond_1

    const-class v0, Lcom/app/framework/fake/delegate/AppInstrumentation;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lcom/app/framework/fake/delegate/AppInstrumentation;->sAppInstrumentation:Lcom/app/framework/fake/delegate/AppInstrumentation;

    if-nez v1, :cond_0

    new-instance v1, Lcom/app/framework/fake/delegate/AppInstrumentation;

    invoke-direct {v1}, Lcom/app/framework/fake/delegate/AppInstrumentation;-><init>()V

    sput-object v1, Lcom/app/framework/fake/delegate/AppInstrumentation;->sAppInstrumentation:Lcom/app/framework/fake/delegate/AppInstrumentation;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_1
    :goto_2
    sget-object v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sAppInstrumentation:Lcom/app/framework/fake/delegate/AppInstrumentation;

    return-object v0
.end method

.method private static getActiveUserId()I
    .locals 1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getUserId()I

    move-result v0

    if-gez v0, :cond_0

    const/4 v0, 0x0

    :cond_0
    return v0
.end method

.method private getCurrInstrumentation()Landroid/app/Instrumentation;
    .locals 3

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/oOoOoooo;

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOoOoooo;

    invoke-interface {v0}, Lcom/ninja/engine/oOoOoooo;->mInstrumentation()Landroid/app/Instrumentation;

    move-result-object v0

    return-object v0
.end method

.method private handleHiddenActivitySignIn(Landroid/app/Activity;)V
    .locals 3

    :try_start_0
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "TYPE"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "SIGN_IN_INTENT"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    const-string v2, "BEGIN_SIGN_IN"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    const-string v1, "RESULT_RECEIVER"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Landroid/os/ResultReceiver;

    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object p1

    invoke-static {}, Lcom/app/framework/fake/delegate/AppInstrumentation;->getActiveUserId()I

    move-result v1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, v1}, Lcom/app/framework/app/GoogleSignInHelper;->getCachedIdToken(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-static {v0, v2, p1}, Lcom/app/framework/app/GoogleSignInHelper;->deliverTokenViaResultReceiver(Landroid/os/ResultReceiver;Ljava/lang/String;Ljava/lang/ClassLoader;)V

    return-void

    :cond_2
    sput-object v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sPendingResultReceiver:Landroid/os/ResultReceiver;

    sput-object p1, Lcom/app/framework/fake/delegate/AppInstrumentation;->sGuestClassLoader:Ljava/lang/ClassLoader;

    invoke-static {}, Lcom/app/framework/fake/delegate/AppInstrumentation;->registerPreApiTokenReceiver()V

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1, v1}, Lcom/app/framework/app/GoogleSignInHelper;->launchWebViewSignIn(Landroid/content/Context;I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method private static installLifecycleHook(Landroid/app/Application;)V
    .locals 3

    sget-boolean v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sLifecycleHookInstalled:Z

    if-nez v0, :cond_2

    if-nez p0, :cond_0

    goto :goto_2

    :cond_0
    const/4 v0, 0x1

    sput-boolean v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sLifecycleHookInstalled:Z

    :try_start_0
    const-class v1, Landroid/app/Application;

    const-string v2, "mActivityLifecycleCallbacks"

    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v1, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    if-eqz v0, :cond_1

    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    new-instance v2, Lcom/app/framework/fake/delegate/AppInstrumentation$LifecycleCallbackHookList;

    invoke-direct {v2, v0}, Lcom/app/framework/fake/delegate/AppInstrumentation$LifecycleCallbackHookList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v1, p0, v2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p0

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    throw p0

    :catchall_1
    move-exception p0

    goto :goto_1

    :cond_1
    new-instance v2, Lcom/app/framework/fake/delegate/AppInstrumentation$LifecycleCallbackHookList;

    invoke-direct {v2}, Lcom/app/framework/fake/delegate/AppInstrumentation$LifecycleCallbackHookList;-><init>()V

    invoke-virtual {v1, p0, v2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_0
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->size()I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_2

    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_2
    :goto_2
    return-void
.end method

.method private isLandscapeOrientation(I)Z
    .locals 1

    if-eqz p1, :cond_1

    const/4 v0, 0x6

    if-eq p1, v0, :cond_1

    const/16 v0, 0x8

    if-eq p1, v0, :cond_1

    const/16 v0, 0xb

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method private isPortraitOrientation(I)Z
    .locals 2

    const/4 v0, 0x1

    if-eq p1, v0, :cond_1

    const/4 v1, 0x7

    if-eq p1, v1, :cond_1

    const/16 v1, 0x9

    if-eq p1, v1, :cond_1

    const/16 v1, 0xc

    if-ne p1, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :cond_1
    :goto_0
    return v0
.end method

.method private static registerPreApiTokenReceiver()V
    .locals 4

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-object v1, Lcom/app/framework/fake/delegate/AppInstrumentation;->sPreApiTokenReceiver:Landroid/content/BroadcastReceiver;

    if-eqz v1, :cond_0

    :try_start_0
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    nop

    :cond_0
    :goto_0
    new-instance v1, Lcom/app/framework/fake/delegate/AppInstrumentation$1;

    invoke-direct {v1}, Lcom/app/framework/fake/delegate/AppInstrumentation$1;-><init>()V

    sput-object v1, Lcom/app/framework/fake/delegate/AppInstrumentation;->sPreApiTokenReceiver:Landroid/content/BroadcastReceiver;

    new-instance v1, Landroid/content/IntentFilter;

    invoke-direct {v1}, Landroid/content/IntentFilter;-><init>()V

    const-string v2, "com.ninja.engine.GSI_TOKEN"

    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v2, "com.ninja.engine.GSI_CANCEL"

    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x21

    if-lt v2, v3, :cond_1

    sget-object v2, Lcom/app/framework/fake/delegate/AppInstrumentation;->sPreApiTokenReceiver:Landroid/content/BroadcastReceiver;

    const/4 v3, 0x4

    invoke-static {v0, v2, v1, v3}, Lcom/ninja/engine/o0Oo0Oo0;->OooO00o(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    goto :goto_1

    :cond_1
    sget-object v2, Lcom/app/framework/fake/delegate/AppInstrumentation;->sPreApiTokenReceiver:Landroid/content/BroadcastReceiver;

    invoke-virtual {v0, v2, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    :goto_1
    return-void
.end method


# virtual methods
.method public callActivityOnCreate(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lcom/app/framework/fake/delegate/AppInstrumentation;->checkActivity(Landroid/app/Activity;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    invoke-virtual {v0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_2
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "androidx.credentials.playservices.HiddenActivity"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-direct {p0, p1}, Lcom/app/framework/fake/delegate/AppInstrumentation;->handleHiddenActivitySignIn(Landroid/app/Activity;)V

    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "TYPE"

    const-string v2, "BLOCKED"

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_3
    :try_start_1
    invoke-virtual {p1}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v0

    invoke-static {v0}, Lcom/app/framework/fake/delegate/AppInstrumentation;->installLifecycleHook(Landroid/app/Application;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_3
    sput-object p1, Lcom/app/framework/fake/delegate/AppInstrumentation;->sCreatingActivity:Landroid/app/Activity;

    sput-object p2, Lcom/app/framework/fake/delegate/AppInstrumentation;->sCreatingBundle:Landroid/os/Bundle;

    const/4 v0, 0x0

    :try_start_2
    invoke-super {p0, p1, p2}, Lcom/app/framework/fake/delegate/BaseInstrumentationDelegate;->callActivityOnCreate(Landroid/app/Activity;Landroid/os/Bundle;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    sput-object v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sCreatingActivity:Landroid/app/Activity;

    sput-object v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sCreatingBundle:Landroid/os/Bundle;

    return-void

    :catchall_2
    move-exception p1

    sput-object v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sCreatingActivity:Landroid/app/Activity;

    sput-object v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sCreatingBundle:Landroid/os/Bundle;

    throw p1
.end method

.method public callActivityOnCreate(Landroid/app/Activity;Landroid/os/Bundle;Landroid/os/PersistableBundle;)V
    .locals 1

    .line 2
    invoke-direct {p0, p1}, Lcom/app/framework/fake/delegate/AppInstrumentation;->checkActivity(Landroid/app/Activity;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    invoke-virtual {p1}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v0

    invoke-static {v0}, Lcom/app/framework/fake/delegate/AppInstrumentation;->installLifecycleHook(Landroid/app/Application;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    sput-object p1, Lcom/app/framework/fake/delegate/AppInstrumentation;->sCreatingActivity:Landroid/app/Activity;

    sput-object p2, Lcom/app/framework/fake/delegate/AppInstrumentation;->sCreatingBundle:Landroid/os/Bundle;

    const/4 v0, 0x0

    :try_start_1
    invoke-super {p0, p1, p2, p3}, Lcom/app/framework/fake/delegate/BaseInstrumentationDelegate;->callActivityOnCreate(Landroid/app/Activity;Landroid/os/Bundle;Landroid/os/PersistableBundle;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    sput-object v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sCreatingActivity:Landroid/app/Activity;

    sput-object v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sCreatingBundle:Landroid/os/Bundle;

    return-void

    :catchall_1
    move-exception p1

    sput-object v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sCreatingActivity:Landroid/app/Activity;

    sput-object v0, Lcom/app/framework/fake/delegate/AppInstrumentation;->sCreatingBundle:Landroid/os/Bundle;

    throw p1
.end method

.method public callApplicationOnCreate(Landroid/app/Application;)V
    .locals 0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    :cond_0
    invoke-direct {p0}, Lcom/app/framework/fake/delegate/AppInstrumentation;->checkHCallback()V

    invoke-super {p0, p1}, Lcom/app/framework/fake/delegate/BaseInstrumentationDelegate;->callApplicationOnCreate(Landroid/app/Application;)V

    return-void
.end method

.method public injectHook()V
    .locals 3

    :try_start_0
    invoke-direct {p0}, Lcom/app/framework/fake/delegate/AppInstrumentation;->getCurrInstrumentation()Landroid/app/Instrumentation;

    move-result-object v0

    if-eq v0, p0, :cond_1

    invoke-direct {p0, v0}, Lcom/app/framework/fake/delegate/AppInstrumentation;->checkInstrumentation(Landroid/app/Instrumentation;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iput-object v0, p0, Lcom/app/framework/fake/delegate/BaseInstrumentationDelegate;->mBaseInstrumentation:Landroid/app/Instrumentation;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->mainThread()Ljava/lang/Object;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/oOoOoooo;

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOoOoooo;

    invoke-interface {v0, p0}, Lcom/ninja/engine/oOoOoooo;->_set_mInstrumentation(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    return-void

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_2
    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    invoke-direct {p0}, Lcom/app/framework/fake/delegate/AppInstrumentation;->getCurrInstrumentation()Landroid/app/Instrumentation;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/fake/delegate/AppInstrumentation;->checkInstrumentation(Landroid/app/Instrumentation;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public newActivity(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/app/Activity;
    .locals 1

    :try_start_0
    invoke-super {p0, p1, p2, p3}, Lcom/app/framework/fake/delegate/BaseInstrumentationDelegate;->newActivity(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/app/Activity;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    iget-object v0, p0, Lcom/app/framework/fake/delegate/BaseInstrumentationDelegate;->mBaseInstrumentation:Landroid/app/Instrumentation;

    invoke-virtual {v0, p1, p2, p3}, Landroid/app/Instrumentation;->newActivity(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/app/Activity;

    move-result-object p1

    return-object p1
.end method

.method public newApplication(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Context;)Landroid/app/Application;
    .locals 1

    invoke-static {p3}, Lcom/app/framework/utils/compat/ContextCompat;->fix(Landroid/content/Context;)V

    invoke-static {}, Lcom/app/framework/app/BActivityThread;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object v0

    invoke-virtual {v0, p3}, Lcom/app/framework/app/BActivityThread;->loadXposed(Landroid/content/Context;)V

    invoke-super {p0, p1, p2, p3}, Lcom/app/framework/fake/delegate/BaseInstrumentationDelegate;->newApplication(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Context;)Landroid/app/Application;

    move-result-object p1

    return-object p1
.end method
