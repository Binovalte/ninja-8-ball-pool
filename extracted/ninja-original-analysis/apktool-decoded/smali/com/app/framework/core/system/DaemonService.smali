.class public Lcom/app/framework/core/system/DaemonService;
.super Landroid/app/Service;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/core/system/DaemonService$DaemonInnerService;
    }
.end annotation


# static fields
.field private static final CHANNEL_DESCRIPTION:Ljava/lang/String; = "Keeps BlackBox core services running"

.field private static final CHANNEL_ID:Ljava/lang/String; = "blackbox_daemon_channel"

.field private static final CHANNEL_NAME:Ljava/lang/String; = "BlackBox Daemon Service"

.field private static final NOTIFY_ID:I

.field public static final TAG:Ljava/lang/String; = "DaemonService"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    sput v0, Lcom/app/framework/core/system/DaemonService;->NOTIFY_ID:I

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    return-void
.end method

.method public static bridge synthetic OooO00o()I
    .locals 1

    .line 1
    sget v0, Lcom/app/framework/core/system/DaemonService;->NOTIFY_ID:I

    return v0
.end method

.method private createNotification()Landroid/app/Notification;
    .locals 2

    :try_start_0
    new-instance v0, Lcom/ninja/engine/ra$OooOOO;

    const-string v1, "blackbox_daemon_channel"

    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/ra$OooOOO;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v1, "BlackBox Core"

    invoke-virtual {v0, v1}, Lcom/ninja/engine/ra$OooOOO;->Oooo0oo(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v0

    const-string v1, "Core services are running"

    invoke-virtual {v0, v1}, Lcom/ninja/engine/ra$OooOOO;->Oooo0oO(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v0

    const v1, 0x108009b

    invoke-virtual {v0, v1}, Lcom/ninja/engine/ra$OooOOO;->o00oO0O(I)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v0

    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Lcom/ninja/engine/ra$OooOOO;->o0OoOo0(I)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/ninja/engine/ra$OooOOO;->OoooooO(Z)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/ninja/engine/ra$OooOOO;->OooOoo(Z)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/ra$OooOOO;->OooO0oo()Landroid/app/Notification;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    const/4 v0, 0x0

    return-object v0
.end method

.method private createNotificationChannel()V
    .locals 3

    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    invoke-static {}, Lcom/ninja/engine/oO0oOOo;->OooO00o()V

    const-string v0, "blackbox_daemon_channel"

    const-string v1, "BlackBox Daemon Service"

    const/4 v2, 0x2

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/o0OOo000;->OooO00o(Ljava/lang/String;Ljava/lang/CharSequence;I)Landroid/app/NotificationChannel;

    move-result-object v0

    const-string v1, "Keeps BlackBox core services running"

    invoke-static {v0, v1}, Lcom/ninja/engine/oO0oOO0o;->OooO00o(Landroid/app/NotificationChannel;Ljava/lang/String;)V

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/ninja/engine/o0OOo0O;->OooO00o(Landroid/app/NotificationChannel;Z)V

    const/4 v2, 0x0

    invoke-static {v0, v2, v2}, Lcom/ninja/engine/oO0oOOO;->OooO00o(Landroid/app/NotificationChannel;Landroid/net/Uri;Landroid/media/AudioAttributes;)V

    invoke-static {v0, v1}, Lcom/ninja/engine/oO0oOOOO;->OooO00o(Landroid/app/NotificationChannel;Z)V

    const-class v1, Landroid/app/NotificationManager;

    invoke-static {p0, v1}, Lcom/ninja/engine/oO0oOOo0;->OooO00o(Landroid/app/Service;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/NotificationManager;

    if-eqz v1, :cond_0

    invoke-static {v1, v0}, Lcom/ninja/engine/o0OOo0Oo;->OooO00o(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_0
    :goto_0
    return-void
.end method

.method private startForegroundService()Z
    .locals 3

    const/4 v0, 0x0

    :try_start_0
    invoke-direct {p0}, Lcom/app/framework/core/system/DaemonService;->createNotification()Landroid/app/Notification;

    move-result-object v1

    if-eqz v1, :cond_0

    sget v2, Lcom/app/framework/core/system/DaemonService;->NOTIFY_ID:I

    invoke-virtual {p0, v2, v1}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v0, 0x1

    return v0

    :catch_0
    move-exception v1

    goto :goto_0

    :cond_0
    return v0

    :goto_0
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    return v0
.end method


# virtual methods
.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public onCreate()V
    .locals 1

    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isOreo()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0}, Lcom/app/framework/core/system/DaemonService;->createNotificationChannel()V

    :cond_0
    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    return-void
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 0

    const/4 p1, 0x1

    :try_start_0
    new-instance p2, Landroid/content/Intent;

    const-class p3, Lcom/app/framework/core/system/DaemonService$DaemonInnerService;

    invoke-direct {p2, p0, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isOreo()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-direct {p0}, Lcom/app/framework/core/system/DaemonService;->startForegroundService()Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    move-exception p2

    goto :goto_0

    :cond_0
    return p1

    :goto_0
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    return p1
.end method
