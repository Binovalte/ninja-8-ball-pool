.class public Lcom/app/framework/fake/service/IXiaomiMiuiServicesProxy;
.super Lcom/app/framework/fake/hook/ClassInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/IXiaomiMiuiServicesProxy$OplusOverScrollerExtImpl;,
        Lcom/app/framework/fake/service/IXiaomiMiuiServicesProxy$OplusScrollToTopManager;,
        Lcom/app/framework/fake/service/IXiaomiMiuiServicesProxy$HandWritingStubImpl;,
        Lcom/app/framework/fake/service/IXiaomiMiuiServicesProxy$ForceDarkHelperStubImpl;,
        Lcom/app/framework/fake/service/IXiaomiMiuiServicesProxy$MiuiDownscaleImpl;,
        Lcom/app/framework/fake/service/IXiaomiMiuiServicesProxy$MiuiMonitorThread;,
        Lcom/app/framework/fake/service/IXiaomiMiuiServicesProxy$MiuiForceDarkConfig;,
        Lcom/app/framework/fake/service/IXiaomiMiuiServicesProxy$MiuiCameraCoveredManager;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "IXiaomiMiuiServicesProxy"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;-><init>()V

    return-void
.end method

.method public static bridge synthetic OooO00o()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {}, Lcom/app/framework/fake/service/IXiaomiMiuiServicesProxy;->createSafeMiuiCameraManagerForXiaomi()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method private static createSafeMiuiCameraManagerForXiaomi()Ljava/lang/Object;
    .locals 3

    const/4 v0, 0x0

    :try_start_0
    const-string v1, "android.provider.MiuiSettings$SettingsCloudData$CloudData"

    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    invoke-virtual {v1, v0}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v1, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object v0

    :catch_0
    move-exception v1

    :try_start_2
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    return-object v0

    :catch_1
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    return-object v0
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    invoke-static {}, Lcom/app/framework/util/XiaomiDeviceDetector;->isXiaomiDevice()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {}, Lcom/app/framework/util/XiaomiDeviceDetector;->getDeviceModel()Ljava/lang/String;

    invoke-static {}, Lcom/app/framework/util/XiaomiDeviceDetector;->getMiuiVersion()Ljava/lang/String;

    :cond_0
    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
