.class public Lcom/app/framework/fake/service/IXiaomiSettingsProxy;
.super Lcom/app/framework/fake/hook/ClassInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/IXiaomiSettingsProxy$GlobalGetString;,
        Lcom/app/framework/fake/service/IXiaomiSettingsProxy$GlobalGetStringForUser;,
        Lcom/app/framework/fake/service/IXiaomiSettingsProxy$GetInt;,
        Lcom/app/framework/fake/service/IXiaomiSettingsProxy$GetIntForUser;,
        Lcom/app/framework/fake/service/IXiaomiSettingsProxy$GetString;,
        Lcom/app/framework/fake/service/IXiaomiSettingsProxy$GetStringForUser;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "IXiaomiSettingsProxy"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;-><init>()V

    return-void
.end method

.method public static bridge synthetic OooO00o()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/app/framework/fake/service/IXiaomiSettingsProxy;->getSafeDefaultForXiaomiSettings()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static bridge synthetic OooO0O0()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/app/framework/fake/service/IXiaomiSettingsProxy;->getSafeDefaultIntForXiaomiSettings()I

    move-result v0

    return v0
.end method

.method private static getSafeDefaultForXiaomiSettings()Ljava/lang/String;
    .locals 1

    const-string v0, ""

    return-object v0
.end method

.method private static getSafeDefaultIntForXiaomiSettings()I
    .locals 1

    const/4 v0, 0x0

    return v0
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
