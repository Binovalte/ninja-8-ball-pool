.class public Lcom/app/framework/proxy/ProxyService;
.super Landroid/app/Service;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/proxy/ProxyService$P49;,
        Lcom/app/framework/proxy/ProxyService$P48;,
        Lcom/app/framework/proxy/ProxyService$P47;,
        Lcom/app/framework/proxy/ProxyService$P46;,
        Lcom/app/framework/proxy/ProxyService$P45;,
        Lcom/app/framework/proxy/ProxyService$P44;,
        Lcom/app/framework/proxy/ProxyService$P43;,
        Lcom/app/framework/proxy/ProxyService$P42;,
        Lcom/app/framework/proxy/ProxyService$P41;,
        Lcom/app/framework/proxy/ProxyService$P40;,
        Lcom/app/framework/proxy/ProxyService$P39;,
        Lcom/app/framework/proxy/ProxyService$P38;,
        Lcom/app/framework/proxy/ProxyService$P37;,
        Lcom/app/framework/proxy/ProxyService$P36;,
        Lcom/app/framework/proxy/ProxyService$P35;,
        Lcom/app/framework/proxy/ProxyService$P34;,
        Lcom/app/framework/proxy/ProxyService$P33;,
        Lcom/app/framework/proxy/ProxyService$P32;,
        Lcom/app/framework/proxy/ProxyService$P31;,
        Lcom/app/framework/proxy/ProxyService$P30;,
        Lcom/app/framework/proxy/ProxyService$P29;,
        Lcom/app/framework/proxy/ProxyService$P28;,
        Lcom/app/framework/proxy/ProxyService$P27;,
        Lcom/app/framework/proxy/ProxyService$P26;,
        Lcom/app/framework/proxy/ProxyService$P25;,
        Lcom/app/framework/proxy/ProxyService$P24;,
        Lcom/app/framework/proxy/ProxyService$P23;,
        Lcom/app/framework/proxy/ProxyService$P22;,
        Lcom/app/framework/proxy/ProxyService$P21;,
        Lcom/app/framework/proxy/ProxyService$P20;,
        Lcom/app/framework/proxy/ProxyService$P19;,
        Lcom/app/framework/proxy/ProxyService$P18;,
        Lcom/app/framework/proxy/ProxyService$P17;,
        Lcom/app/framework/proxy/ProxyService$P16;,
        Lcom/app/framework/proxy/ProxyService$P15;,
        Lcom/app/framework/proxy/ProxyService$P14;,
        Lcom/app/framework/proxy/ProxyService$P13;,
        Lcom/app/framework/proxy/ProxyService$P12;,
        Lcom/app/framework/proxy/ProxyService$P11;,
        Lcom/app/framework/proxy/ProxyService$P10;,
        Lcom/app/framework/proxy/ProxyService$P9;,
        Lcom/app/framework/proxy/ProxyService$P8;,
        Lcom/app/framework/proxy/ProxyService$P7;,
        Lcom/app/framework/proxy/ProxyService$P6;,
        Lcom/app/framework/proxy/ProxyService$P5;,
        Lcom/app/framework/proxy/ProxyService$P4;,
        Lcom/app/framework/proxy/ProxyService$P3;,
        Lcom/app/framework/proxy/ProxyService$P2;,
        Lcom/app/framework/proxy/ProxyService$P1;,
        Lcom/app/framework/proxy/ProxyService$P0;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "StubService"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    return-void
.end method

.method private showNotification()V
    .locals 4

    new-instance v0, Lcom/ninja/engine/ra$OooOOO;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ".base_proxy"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/ra$OooOOO;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Lcom/ninja/engine/ra$OooOOO;->o0OoOo0(I)Lcom/ninja/engine/ra$OooOOO;

    move-result-object v0

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isOreo()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    invoke-virtual {v0}, Lcom/ninja/engine/ra$OooOOO;->OooO0oo()Landroid/app/Notification;

    move-result-object v0

    invoke-virtual {p0, v1, v0}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    invoke-static {}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->get()Lcom/app/framework/app/dispatcher/AppServiceDispatcher;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;

    move-result-object p1

    return-object p1
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    invoke-super {p0, p1}, Landroid/app/Service;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    invoke-static {}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->get()Lcom/app/framework/app/dispatcher/AppServiceDispatcher;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    return-void
.end method

.method public onDestroy()V
    .locals 1

    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    invoke-static {}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->get()Lcom/app/framework/app/dispatcher/AppServiceDispatcher;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->onDestroy()V

    return-void
.end method

.method public onLowMemory()V
    .locals 1

    invoke-super {p0}, Landroid/app/Service;->onLowMemory()V

    invoke-static {}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->get()Lcom/app/framework/app/dispatcher/AppServiceDispatcher;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->onLowMemory()V

    return-void
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 1

    invoke-static {}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->get()Lcom/app/framework/app/dispatcher/AppServiceDispatcher;

    move-result-object v0

    invoke-virtual {v0, p1, p2, p3}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->onStartCommand(Landroid/content/Intent;II)I

    const/4 p1, 0x2

    return p1
.end method

.method public onTrimMemory(I)V
    .locals 1

    invoke-super {p0, p1}, Landroid/app/Service;->onTrimMemory(I)V

    invoke-static {}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->get()Lcom/app/framework/app/dispatcher/AppServiceDispatcher;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->onTrimMemory(I)V

    return-void
.end method

.method public onUnbind(Landroid/content/Intent;)Z
    .locals 1

    invoke-static {}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->get()Lcom/app/framework/app/dispatcher/AppServiceDispatcher;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->onUnbind(Landroid/content/Intent;)Z

    const/4 p1, 0x0

    return p1
.end method
