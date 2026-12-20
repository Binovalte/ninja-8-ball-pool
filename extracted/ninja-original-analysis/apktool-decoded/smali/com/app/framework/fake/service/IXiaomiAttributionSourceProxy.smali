.class public Lcom/app/framework/fake/service/IXiaomiAttributionSourceProxy;
.super Lcom/app/framework/fake/hook/ClassInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/IXiaomiAttributionSourceProxy$FromParcel;,
        Lcom/app/framework/fake/service/IXiaomiAttributionSourceProxy$EnforceCallingUidAndPid;,
        Lcom/app/framework/fake/service/IXiaomiAttributionSourceProxy$EnforceCallingUid;,
        Lcom/app/framework/fake/service/IXiaomiAttributionSourceProxy$AttributionSourceConstructor;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "IXiaomiAttributionSourceProxy"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;-><init>()V

    return-void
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
