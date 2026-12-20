.class public Lcom/app/framework/core/system/permission/XiaomiPermissionManager;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final POST_NOTIFICATIONS:Ljava/lang/String; = "android.permission.POST_NOTIFICATIONS"

.field private static final TAG:Ljava/lang/String; = "XiaomiPermissionManager"

.field private static final XIAOMI_AUTOSTART_PERMISSION:Ljava/lang/String; = "miui.permission.USE_INTERNAL_GENERAL_API"

.field private static final XIAOMI_AUTOSTART_SETTINGS:Ljava/lang/String; = "miui.intent.action.OP_AUTO_START"

.field private static final XIAOMI_BACKGROUND_RUNNING:Ljava/lang/String; = "miui.permission.RUN_IN_BACKGROUND"

.field private static final XIAOMI_BATTERY_OPTIMIZATION:Ljava/lang/String; = "miui.permission.OPTIMIZE_POWER"

.field private static final XIAOMI_BATTERY_SETTINGS:Ljava/lang/String; = "miui.intent.action.POWER_HIDE_MODE_APP_LIST"

.field private static final XIAOMI_NOTIFICATION_PERMISSION:Ljava/lang/String; = "miui.permission.POST_NOTIFICATIONS"

.field private static final XIAOMI_NOTIFICATION_SETTINGS:Ljava/lang/String; = "miui.intent.action.NOTIFICATION_SETTINGS"

.field private static final sInstance:Lcom/app/framework/core/system/permission/XiaomiPermissionManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;

    invoke-direct {v0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;-><init>()V

    sput-object v0, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->sInstance:Lcom/app/framework/core/system/permission/XiaomiPermissionManager;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private createNotificationChannels()V
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-ge v0, v1, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "notification"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;

    if-nez v0, :cond_1

    return-void

    :cond_1
    :try_start_0
    invoke-static {}, Lcom/ninja/engine/oO0oOOo;->OooO00o()V

    const-string v1, "blackbox_main"

    const-string v2, "BlackBox Core"

    const/4 v3, 0x4

    invoke-static {v1, v2, v3}, Lcom/ninja/engine/o0OOo000;->OooO00o(Ljava/lang/String;Ljava/lang/CharSequence;I)Landroid/app/NotificationChannel;

    move-result-object v1

    const-string v2, "Core BlackBox functionality notifications"

    invoke-static {v1, v2}, Lcom/ninja/engine/oO0oOO0o;->OooO00o(Landroid/app/NotificationChannel;Ljava/lang/String;)V

    const/4 v2, 0x1

    invoke-static {v1, v2}, Lcom/ninja/engine/o0OOo0O0;->OooO00o(Landroid/app/NotificationChannel;Z)V

    invoke-static {v1, v2}, Lcom/ninja/engine/oO0oOOOO;->OooO00o(Landroid/app/NotificationChannel;Z)V

    invoke-static {v1, v2}, Lcom/ninja/engine/o0OOo0O;->OooO00o(Landroid/app/NotificationChannel;Z)V

    invoke-static {v0, v1}, Lcom/ninja/engine/o0OOo0Oo;->OooO00o(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;)V

    invoke-static {}, Lcom/ninja/engine/oO0oOOo;->OooO00o()V

    const-string v1, "blackbox_background"

    const-string v2, "BlackBox Background"

    const/4 v3, 0x2

    invoke-static {v1, v2, v3}, Lcom/ninja/engine/o0OOo000;->OooO00o(Ljava/lang/String;Ljava/lang/CharSequence;I)Landroid/app/NotificationChannel;

    move-result-object v1

    const-string v2, "Background service notifications"

    invoke-static {v1, v2}, Lcom/ninja/engine/oO0oOO0o;->OooO00o(Landroid/app/NotificationChannel;Ljava/lang/String;)V

    const/4 v2, 0x0

    invoke-static {v1, v2}, Lcom/ninja/engine/o0OOo0O0;->OooO00o(Landroid/app/NotificationChannel;Z)V

    invoke-static {v1, v2}, Lcom/ninja/engine/oO0oOOOO;->OooO00o(Landroid/app/NotificationChannel;Z)V

    invoke-static {v1, v2}, Lcom/ninja/engine/o0OOo0O;->OooO00o(Landroid/app/NotificationChannel;Z)V

    invoke-static {v0, v1}, Lcom/ninja/engine/o0OOo0Oo;->OooO00o(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private disableBatteryOptimization()V
    .locals 9

    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x2

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x17

    if-ge v3, v4, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v3

    :try_start_0
    const-string v4, "power"

    invoke-virtual {v3, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/os/PowerManager;

    if-nez v4, :cond_1

    return-void

    :cond_1
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-static {v4, v3}, Lcom/ninja/engine/DK;->OooO00o(Landroid/os/PowerManager;Ljava/lang/String;)Z

    move-result v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    if-nez v5, :cond_2

    :try_start_1
    const-class v5, Landroid/os/PowerManager;

    const-string v6, "setIgnoreBatteryOptimizations"

    new-array v7, v2, [Ljava/lang/Class;

    const-class v8, Ljava/lang/String;

    aput-object v8, v7, v1

    sget-object v8, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v8, v7, v0

    invoke-virtual {v5, v6, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    new-array v2, v2, [Ljava/lang/Object;

    aput-object v3, v2, v1

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    aput-object v1, v2, v0

    invoke-virtual {v5, v4, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_0

    :catch_1
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_2
    :goto_0
    return-void
.end method

.method public static get()Lcom/app/framework/core/system/permission/XiaomiPermissionManager;
    .locals 1

    sget-object v0, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->sInstance:Lcom/app/framework/core/system/permission/XiaomiPermissionManager;

    return-object v0
.end method

.method private grantPermissionThroughReflection(Ljava/lang/String;)V
    .locals 10

    const/4 v0, 0x2

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x3

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v5

    const-class v6, Landroid/content/pm/PackageManager;

    const-string v7, "grantRuntimePermission"

    new-array v8, v3, [Ljava/lang/Class;

    const-class v9, Ljava/lang/String;

    aput-object v9, v8, v2

    aput-object v9, v8, v1

    sget-object v9, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v9, v8, v0

    invoke-virtual {v6, v7, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    invoke-static {}, Landroid/os/Process;->myUserHandle()Landroid/os/UserHandle;

    move-result-object v7

    invoke-virtual {v7}, Landroid/os/UserHandle;->hashCode()I

    move-result v7

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    new-array v3, v3, [Ljava/lang/Object;

    aput-object v4, v3, v2

    aput-object p1, v3, v1

    aput-object v7, v3, v0

    invoke-virtual {v6, v5, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method


# virtual methods
.method public areAllPermissionsGranted()Z
    .locals 2

    invoke-virtual {p0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->isNotificationPermissionGranted()Z

    move-result v0

    invoke-virtual {p0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->isXiaomiBackgroundPermissionGranted()Z

    move-result v1

    if-eqz v0, :cond_0

    if-eqz v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public getPermissionStatusSummary()Ljava/lang/String;
    .locals 6

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Permission Status Summary:\n"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x21

    const-string v3, "\n"

    const-string v4, "DENIED"

    const-string v5, "GRANTED"

    if-lt v1, v2, :cond_1

    const-string v1, "\u2022 POST_NOTIFICATIONS: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->isNotificationPermissionGranted()Z

    move-result v1

    if-eqz v1, :cond_0

    move-object v1, v5

    goto :goto_0

    :cond_0
    move-object v1, v4

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_1
    const-string v1, "\u2022 POST_NOTIFICATIONS: NOT_REQUIRED (Android < 12)\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_1
    invoke-virtual {p0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->isXiaomiDevice()Z

    move-result v1

    if-eqz v1, :cond_5

    const-string v1, "\u2022 Xiaomi Autostart: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->isXiaomiBackgroundPermissionGranted()Z

    move-result v1

    if-eqz v1, :cond_2

    move-object v4, v5

    :cond_2
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\n\u2022 Xiaomi Battery Optimization: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->isXiaomiBackgroundPermissionGranted()Z

    move-result v1

    if-eqz v1, :cond_3

    const-string v1, "DISABLED"

    goto :goto_2

    :cond_3
    const-string v1, "ENABLED"

    :goto_2
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\n\u2022 Xiaomi Background Running: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->isXiaomiBackgroundPermissionGranted()Z

    move-result v1

    if-eqz v1, :cond_4

    const-string v1, "ALLOWED"

    goto :goto_3

    :cond_4
    const-string v1, "RESTRICTED"

    :goto_3
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_4

    :cond_5
    const-string v1, "\u2022 Xiaomi Permissions: NOT_APPLICABLE\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public grantAllRequiredPermissions()V
    .locals 0

    invoke-virtual {p0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->grantNotificationPermission()V

    invoke-virtual {p0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->grantXiaomiBackgroundPermissions()V

    invoke-direct {p0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->createNotificationChannels()V

    return-void
.end method

.method public grantNotificationPermission()V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-ge v0, v1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->isNotificationPermissionGranted()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    :try_start_0
    const-string v0, "android.permission.POST_NOTIFICATIONS"

    invoke-direct {p0, v0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->grantPermissionThroughReflection(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method public grantXiaomiBackgroundPermissions()V
    .locals 1

    invoke-virtual {p0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->isXiaomiDevice()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->isXiaomiBackgroundPermissionGranted()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    :try_start_0
    const-string v0, "miui.permission.USE_INTERNAL_GENERAL_API"

    invoke-direct {p0, v0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->grantPermissionThroughReflection(Ljava/lang/String;)V

    const-string v0, "miui.permission.OPTIMIZE_POWER"

    invoke-direct {p0, v0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->grantPermissionThroughReflection(Ljava/lang/String;)V

    const-string v0, "miui.permission.RUN_IN_BACKGROUND"

    invoke-direct {p0, v0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->grantPermissionThroughReflection(Ljava/lang/String;)V

    const-string v0, "miui.permission.POST_NOTIFICATIONS"

    invoke-direct {p0, v0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->grantPermissionThroughReflection(Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->disableBatteryOptimization()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method public isNotificationPermissionGranted()Z
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    const/4 v2, 0x1

    if-ge v0, v1, :cond_0

    return v2

    :cond_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "android.permission.POST_NOTIFICATIONS"

    invoke-static {v0, v1}, Lcom/ninja/engine/oO0O0oO;->OooO00o(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    return v2
.end method

.method public isXiaomiBackgroundPermissionGranted()Z
    .locals 4

    invoke-virtual {p0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->isXiaomiDevice()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    const/4 v2, 0x0

    :try_start_0
    const-string v3, "miui.permission.USE_INTERNAL_GENERAL_API"

    invoke-static {v0, v3}, Lcom/ninja/engine/oO0O0oO;->OooO00o(Landroid/content/Context;Ljava/lang/String;)I

    move-result v3

    if-eqz v3, :cond_1

    return v2

    :cond_1
    const-string v3, "miui.permission.OPTIMIZE_POWER"

    invoke-static {v0, v3}, Lcom/ninja/engine/oO0O0oO;->OooO00o(Landroid/content/Context;Ljava/lang/String;)I

    move-result v3

    if-eqz v3, :cond_2

    return v2

    :cond_2
    const-string v3, "miui.permission.RUN_IN_BACKGROUND"

    invoke-static {v0, v3}, Lcom/ninja/engine/oO0O0oO;->OooO00o(Landroid/content/Context;Ljava/lang/String;)I

    move-result v3

    if-eqz v3, :cond_3

    return v2

    :cond_3
    const-string v3, "miui.permission.POST_NOTIFICATIONS"

    invoke-static {v0, v3}, Lcom/ninja/engine/oO0O0oO;->OooO00o(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v0, :cond_4

    return v2

    :cond_4
    return v1

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    return v2
.end method

.method public isXiaomiDevice()Z
    .locals 2

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isMIUI()Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    const-string v1, "xiaomi"

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Landroid/os/Build;->BRAND:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Landroid/os/Build;->DISPLAY:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    const-string v1, "hyperos"

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public openNotificationSettings()V
    .locals 5

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    :try_start_0
    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1a

    if-lt v2, v3, :cond_0

    const-string v2, "android.settings.APP_NOTIFICATION_SETTINGS"

    invoke-virtual {v1, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const-string v2, "android.provider.extra.APP_PACKAGE"

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_0
    const-string v2, "android.settings.APPLICATION_DETAILS_SETTINGS"

    invoke-virtual {v1, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const-string v2, "package"

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    invoke-static {v2, v3, v4}, Landroid/net/Uri;->fromParts(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    :goto_0
    const/high16 v2, 0x10000000

    invoke-virtual {v1, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_2
    return-void
.end method

.method public openXiaomiPermissionSettings()V
    .locals 6

    invoke-virtual {p0}, Lcom/app/framework/core/system/permission/XiaomiPermissionManager;->isXiaomiDevice()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    const/high16 v1, 0x10000000

    :try_start_0
    new-instance v2, Landroid/content/Intent;

    const-string v3, "miui.intent.action.OP_AUTO_START"

    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-virtual {v0, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :try_start_1
    new-instance v2, Landroid/content/Intent;

    const-string v3, "android.settings.APPLICATION_DETAILS_SETTINGS"

    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v3, "package"

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    invoke-static {v3, v4, v5}, Landroid/net/Uri;->fromParts(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    invoke-virtual {v2, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-virtual {v0, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_1
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method
