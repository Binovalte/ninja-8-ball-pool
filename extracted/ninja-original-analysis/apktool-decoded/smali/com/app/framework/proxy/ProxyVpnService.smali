.class public Lcom/app/framework/proxy/ProxyVpnService;
.super Landroid/net/VpnService;
.source "SourceFile"


# static fields
.field private static final CHANNEL_ID:Ljava/lang/String; = "BlackBoxVPN"

.field private static final NOTIFICATION_ID:I = 0x3e9

.field private static final TAG:Ljava/lang/String; = "ProxyVpnService"


# instance fields
.field private mIsEstablished:Z

.field private mNetworkThread:Ljava/lang/Thread;

.field private mVpnInterface:Landroid/os/ParcelFileDescriptor;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroid/net/VpnService;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/app/framework/proxy/ProxyVpnService;->mVpnInterface:Landroid/os/ParcelFileDescriptor;

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/app/framework/proxy/ProxyVpnService;->mIsEstablished:Z

    iput-object v0, p0, Lcom/app/framework/proxy/ProxyVpnService;->mNetworkThread:Ljava/lang/Thread;

    return-void
.end method

.method public static bridge synthetic OooO00o(Lcom/app/framework/proxy/ProxyVpnService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/app/framework/proxy/ProxyVpnService;->mIsEstablished:Z

    return p0
.end method

.method public static bridge synthetic OooO0O0(Lcom/app/framework/proxy/ProxyVpnService;)Landroid/os/ParcelFileDescriptor;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/app/framework/proxy/ProxyVpnService;->mVpnInterface:Landroid/os/ParcelFileDescriptor;

    return-object p0
.end method

.method public static bridge synthetic OooO0OO(Lcom/app/framework/proxy/ProxyVpnService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/app/framework/proxy/ProxyVpnService;->reestablishVpn()V

    return-void
.end method

.method private createNotification()Landroid/app/Notification;
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    const-string v0, "BlackBoxVPN"

    invoke-static {p0, v0}, Lcom/ninja/engine/ti;->OooO00o(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Notification$Builder;

    move-result-object v0

    goto :goto_0

    :cond_0
    new-instance v0, Landroid/app/Notification$Builder;

    invoke-direct {v0, p0}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;)V

    :goto_0
    const-string v1, "BlackBox VPN Active"

    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v0

    const-string v1, "Managing network access for sandboxed apps"

    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v0

    const v1, 0x108009b

    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    move-result-object v0

    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setPriority(I)Landroid/app/Notification$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    move-result-object v0

    return-object v0
.end method

.method private createNotificationChannel()V
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    const-string v0, "BlackBox VPN Service"

    const/4 v1, 0x2

    const-string v2, "BlackBoxVPN"

    invoke-static {v2, v0, v1}, Lcom/ninja/engine/o0OOo000;->OooO00o(Ljava/lang/String;Ljava/lang/CharSequence;I)Landroid/app/NotificationChannel;

    move-result-object v0

    const-string v1, "VPN service for BlackBox network access"

    invoke-static {v0, v1}, Lcom/ninja/engine/oO0oOO0o;->OooO00o(Landroid/app/NotificationChannel;Ljava/lang/String;)V

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/ninja/engine/o0OOo0O;->OooO00o(Landroid/app/NotificationChannel;Z)V

    const-class v1, Landroid/app/NotificationManager;

    invoke-static {p0, v1}, Lcom/ninja/engine/si;->OooO00o(Landroid/net/VpnService;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/NotificationManager;

    if-eqz v1, :cond_0

    invoke-static {v1, v0}, Lcom/ninja/engine/o0OOo0Oo;->OooO00o(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;)V

    :cond_0
    return-void
.end method

.method private reestablishVpn()V
    .locals 2

    :try_start_0
    invoke-direct {p0}, Lcom/app/framework/proxy/ProxyVpnService;->stopVpn()V

    const-wide/16 v0, 0x3e8

    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    invoke-virtual {p0}, Lcom/app/framework/proxy/ProxyVpnService;->establishVpn()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private startNetworkHandling()V
    .locals 3

    iget-object v0, p0, Lcom/app/framework/proxy/ProxyVpnService;->mNetworkThread:Ljava/lang/Thread;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/app/framework/proxy/ProxyVpnService;->mNetworkThread:Ljava/lang/Thread;

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_0
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcom/app/framework/proxy/ProxyVpnService$2;

    invoke-direct {v1, p0}, Lcom/app/framework/proxy/ProxyVpnService$2;-><init>(Lcom/app/framework/proxy/ProxyVpnService;)V

    const-string v2, "BlackBoxNetworkHandler"

    invoke-direct {v0, v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    iput-object v0, p0, Lcom/app/framework/proxy/ProxyVpnService;->mNetworkThread:Ljava/lang/Thread;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method private stopVpn()V
    .locals 2

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/app/framework/proxy/ProxyVpnService;->mIsEstablished:Z

    iget-object v0, p0, Lcom/app/framework/proxy/ProxyVpnService;->mNetworkThread:Ljava/lang/Thread;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    iput-object v1, p0, Lcom/app/framework/proxy/ProxyVpnService;->mNetworkThread:Ljava/lang/Thread;

    :cond_0
    iget-object v0, p0, Lcom/app/framework/proxy/ProxyVpnService;->mVpnInterface:Landroid/os/ParcelFileDescriptor;

    if-eqz v0, :cond_1

    :try_start_0
    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->close()V

    iput-object v1, p0, Lcom/app/framework/proxy/ProxyVpnService;->mVpnInterface:Landroid/os/ParcelFileDescriptor;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public establishVpn()V
    .locals 9

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const/4 v2, 0x0

    const-wide/16 v3, 0x1388

    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    sub-long/2addr v5, v0

    cmp-long v7, v5, v3

    if-lez v7, :cond_0

    return-void

    :cond_0
    new-instance v5, Landroid/net/VpnService$Builder;

    invoke-direct {v5, p0}, Landroid/net/VpnService$Builder;-><init>(Landroid/net/VpnService;)V

    const-string v6, "BlackBox VPN"

    invoke-virtual {v5, v6}, Landroid/net/VpnService$Builder;->setSession(Ljava/lang/String;)Landroid/net/VpnService$Builder;

    const-string v6, "10.0.0.2"

    const/16 v7, 0x20

    invoke-virtual {v5, v6, v7}, Landroid/net/VpnService$Builder;->addAddress(Ljava/lang/String;I)Landroid/net/VpnService$Builder;

    const-string v6, "0.0.0.0"

    invoke-virtual {v5, v6, v2}, Landroid/net/VpnService$Builder;->addRoute(Ljava/lang/String;I)Landroid/net/VpnService$Builder;

    const-string v6, "8.8.8.8"

    invoke-virtual {v5, v6}, Landroid/net/VpnService$Builder;->addDnsServer(Ljava/lang/String;)Landroid/net/VpnService$Builder;

    const-string v6, "8.8.4.4"

    invoke-virtual {v5, v6}, Landroid/net/VpnService$Builder;->addDnsServer(Ljava/lang/String;)Landroid/net/VpnService$Builder;

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/net/VpnService$Builder;->addAllowedApplication(Ljava/lang/String;)Landroid/net/VpnService$Builder;

    const-string v6, "BlackBox Internet Access"

    invoke-virtual {v5, v6}, Landroid/net/VpnService$Builder;->setSession(Ljava/lang/String;)Landroid/net/VpnService$Builder;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    sub-long/2addr v6, v0

    cmp-long v8, v6, v3

    if-lez v8, :cond_1

    return-void

    :cond_1
    invoke-virtual {v5}, Landroid/net/VpnService$Builder;->establish()Landroid/os/ParcelFileDescriptor;

    move-result-object v5

    iput-object v5, p0, Lcom/app/framework/proxy/ProxyVpnService;->mVpnInterface:Landroid/os/ParcelFileDescriptor;

    if-eqz v5, :cond_2

    const/4 v5, 0x1

    iput-boolean v5, p0, Lcom/app/framework/proxy/ProxyVpnService;->mIsEstablished:Z

    invoke-direct {p0}, Lcom/app/framework/proxy/ProxyVpnService;->startNetworkHandling()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v5

    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/Throwable;->printStackTrace()V

    iput-boolean v2, p0, Lcom/app/framework/proxy/ProxyVpnService;->mIsEstablished:Z

    :cond_2
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    sub-long/2addr v5, v0

    cmp-long v0, v5, v3

    if-lez v0, :cond_3

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    :cond_3
    return-void
.end method

.method public getVpnInterface()Landroid/os/ParcelFileDescriptor;
    .locals 1

    iget-object v0, p0, Lcom/app/framework/proxy/ProxyVpnService;->mVpnInterface:Landroid/os/ParcelFileDescriptor;

    return-object v0
.end method

.method public isEstablished()Z
    .locals 1

    iget-boolean v0, p0, Lcom/app/framework/proxy/ProxyVpnService;->mIsEstablished:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/app/framework/proxy/ProxyVpnService;->mVpnInterface:Landroid/os/ParcelFileDescriptor;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public onCreate()V
    .locals 0

    invoke-super {p0}, Landroid/net/VpnService;->onCreate()V

    invoke-direct {p0}, Lcom/app/framework/proxy/ProxyVpnService;->createNotificationChannel()V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-super {p0}, Landroid/net/VpnService;->onDestroy()V

    invoke-direct {p0}, Lcom/app/framework/proxy/ProxyVpnService;->stopVpn()V

    return-void
.end method

.method public onRevoke()V
    .locals 0

    invoke-super {p0}, Landroid/net/VpnService;->onRevoke()V

    invoke-direct {p0}, Lcom/app/framework/proxy/ProxyVpnService;->stopVpn()V

    return-void
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 0

    :try_start_0
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x22

    const/16 p3, 0x3e9

    if-lt p1, p2, :cond_0

    invoke-direct {p0}, Lcom/app/framework/proxy/ProxyVpnService;->createNotification()Landroid/app/Notification;

    move-result-object p1

    const/high16 p2, 0x40000000    # 2.0f

    invoke-static {p0, p3, p1, p2}, Lcom/ninja/engine/ri;->OooO00o(Landroid/net/VpnService;ILandroid/app/Notification;I)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_0
    invoke-direct {p0}, Lcom/app/framework/proxy/ProxyVpnService;->createNotification()Landroid/app/Notification;

    move-result-object p1

    invoke-virtual {p0, p3, p1}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    :goto_0
    new-instance p1, Ljava/lang/Thread;

    new-instance p2, Lcom/app/framework/proxy/ProxyVpnService$1;

    invoke-direct {p2, p0}, Lcom/app/framework/proxy/ProxyVpnService$1;-><init>(Lcom/app/framework/proxy/ProxyVpnService;)V

    const-string p3, "VPNEstablishment"

    invoke-direct {p1, p2, p3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p1, 0x1

    return p1

    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    const/4 p1, 0x2

    return p1
.end method

.method public onTrimMemory(I)V
    .locals 0

    invoke-super {p0, p1}, Landroid/net/VpnService;->onTrimMemory(I)V

    return-void
.end method
