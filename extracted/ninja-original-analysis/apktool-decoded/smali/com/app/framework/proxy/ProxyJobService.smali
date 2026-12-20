.class public Lcom/app/framework/proxy/ProxyJobService;
.super Landroid/app/job/JobService;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/proxy/ProxyJobService$P49;,
        Lcom/app/framework/proxy/ProxyJobService$P48;,
        Lcom/app/framework/proxy/ProxyJobService$P47;,
        Lcom/app/framework/proxy/ProxyJobService$P46;,
        Lcom/app/framework/proxy/ProxyJobService$P45;,
        Lcom/app/framework/proxy/ProxyJobService$P44;,
        Lcom/app/framework/proxy/ProxyJobService$P43;,
        Lcom/app/framework/proxy/ProxyJobService$P42;,
        Lcom/app/framework/proxy/ProxyJobService$P41;,
        Lcom/app/framework/proxy/ProxyJobService$P40;,
        Lcom/app/framework/proxy/ProxyJobService$P39;,
        Lcom/app/framework/proxy/ProxyJobService$P38;,
        Lcom/app/framework/proxy/ProxyJobService$P37;,
        Lcom/app/framework/proxy/ProxyJobService$P36;,
        Lcom/app/framework/proxy/ProxyJobService$P35;,
        Lcom/app/framework/proxy/ProxyJobService$P34;,
        Lcom/app/framework/proxy/ProxyJobService$P33;,
        Lcom/app/framework/proxy/ProxyJobService$P32;,
        Lcom/app/framework/proxy/ProxyJobService$P31;,
        Lcom/app/framework/proxy/ProxyJobService$P30;,
        Lcom/app/framework/proxy/ProxyJobService$P29;,
        Lcom/app/framework/proxy/ProxyJobService$P28;,
        Lcom/app/framework/proxy/ProxyJobService$P27;,
        Lcom/app/framework/proxy/ProxyJobService$P26;,
        Lcom/app/framework/proxy/ProxyJobService$P25;,
        Lcom/app/framework/proxy/ProxyJobService$P24;,
        Lcom/app/framework/proxy/ProxyJobService$P23;,
        Lcom/app/framework/proxy/ProxyJobService$P22;,
        Lcom/app/framework/proxy/ProxyJobService$P21;,
        Lcom/app/framework/proxy/ProxyJobService$P20;,
        Lcom/app/framework/proxy/ProxyJobService$P19;,
        Lcom/app/framework/proxy/ProxyJobService$P18;,
        Lcom/app/framework/proxy/ProxyJobService$P17;,
        Lcom/app/framework/proxy/ProxyJobService$P16;,
        Lcom/app/framework/proxy/ProxyJobService$P15;,
        Lcom/app/framework/proxy/ProxyJobService$P14;,
        Lcom/app/framework/proxy/ProxyJobService$P13;,
        Lcom/app/framework/proxy/ProxyJobService$P12;,
        Lcom/app/framework/proxy/ProxyJobService$P11;,
        Lcom/app/framework/proxy/ProxyJobService$P10;,
        Lcom/app/framework/proxy/ProxyJobService$P9;,
        Lcom/app/framework/proxy/ProxyJobService$P8;,
        Lcom/app/framework/proxy/ProxyJobService$P7;,
        Lcom/app/framework/proxy/ProxyJobService$P6;,
        Lcom/app/framework/proxy/ProxyJobService$P5;,
        Lcom/app/framework/proxy/ProxyJobService$P4;,
        Lcom/app/framework/proxy/ProxyJobService$P3;,
        Lcom/app/framework/proxy/ProxyJobService$P2;,
        Lcom/app/framework/proxy/ProxyJobService$P1;,
        Lcom/app/framework/proxy/ProxyJobService$P0;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "StubJobService"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/job/JobService;-><init>()V

    return-void
.end method


# virtual methods
.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    invoke-super {p0, p1}, Landroid/app/job/JobService;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    invoke-static {}, Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;->get()Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    return-void
.end method

.method public onDestroy()V
    .locals 1

    invoke-super {p0}, Landroid/app/job/JobService;->onDestroy()V

    invoke-static {}, Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;->get()Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;->onDestroy()V

    return-void
.end method

.method public onLowMemory()V
    .locals 1

    invoke-super {p0}, Landroid/app/job/JobService;->onLowMemory()V

    invoke-static {}, Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;->get()Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;->onLowMemory()V

    return-void
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 0

    const/4 p1, 0x2

    return p1
.end method

.method public onStartJob(Landroid/app/job/JobParameters;)Z
    .locals 1

    invoke-static {}, Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;->get()Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;->onStartJob(Landroid/app/job/JobParameters;)Z

    move-result p1

    return p1
.end method

.method public onStopJob(Landroid/app/job/JobParameters;)Z
    .locals 1

    invoke-static {}, Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;->get()Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;->onStopJob(Landroid/app/job/JobParameters;)Z

    move-result p1

    return p1
.end method

.method public onTrimMemory(I)V
    .locals 1

    invoke-super {p0, p1}, Landroid/app/job/JobService;->onTrimMemory(I)V

    invoke-static {}, Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;->get()Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/app/framework/app/dispatcher/AppJobServiceDispatcher;->onTrimMemory(I)V

    return-void
.end method
