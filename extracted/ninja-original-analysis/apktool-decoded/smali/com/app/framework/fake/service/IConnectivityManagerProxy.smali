.class public Lcom/app/framework/fake/service/IConnectivityManagerProxy;
.super Lcom/app/framework/fake/hook/BinderInvocationStub;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ScanClass;
    value = {
        Lcom/app/framework/fake/service/VpnCommonProxy;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString19;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString18;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString17;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString16;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString15;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString14;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString13;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString12;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString11;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString10;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString9;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString8;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString7;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString6;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString5;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString4;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString3;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString2;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithString;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithInt;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoWithNetwork;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$UnregisterNetworkCallback;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$RegisterNetworkCallbackWithRequest;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkForType;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$IsActiveNetworkMetered;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$RemoveDefaultNetworkActiveListener;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$AddDefaultNetworkActiveListener;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfoForUid;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetActiveNetworkInfoForUid;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$RegisterDefaultNetworkCallback;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$RegisterNetworkCallback;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$RequestNetwork;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$IsNetworkValidated;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetDnsServers;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$IsPrivateDnsActive;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetPrivateDnsServerName;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetLinkProperties;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetActiveNetwork;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkCapabilities;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetAllNetworkInfo;,
        Lcom/app/framework/fake/service/IConnectivityManagerProxy$GetNetworkInfo;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "IConnectivityManagerProxy"


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v0

    const-string v1, "connectivity"

    invoke-interface {v0, v1}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/fake/hook/BinderInvocationStub;-><init>(Landroid/os/IBinder;)V

    return-void
.end method

.method public static bridge synthetic OooO00o()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {}, Lcom/app/framework/fake/service/IConnectivityManagerProxy;->createLinkProperties()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public static bridge synthetic OooO0O0()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {}, Lcom/app/framework/fake/service/IConnectivityManagerProxy;->createNetworkCapabilities()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public static bridge synthetic OooO0OO(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/app/framework/fake/service/IConnectivityManagerProxy;->createNetworkInfo(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic OooO0Oo()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {}, Lcom/app/framework/fake/service/IConnectivityManagerProxy;->createNetworkInfoArray()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method private static createLinkProperties()Ljava/lang/Object;
    .locals 9

    const/4 v0, 0x0

    const/4 v1, 0x1

    const/4 v2, 0x0

    :try_start_0
    const-string v3, "android.net.LinkProperties"

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v3, v2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    const-string v5, "8.8.8.8"

    invoke-static {v5}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v5, "8.8.4.4"

    invoke-static {v5}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    const-string v6, "setDnsServers"

    new-array v7, v1, [Ljava/lang/Class;

    const-class v8, Ljava/util/List;

    aput-object v8, v7, v0

    invoke-virtual {v5, v6, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    new-array v1, v1, [Ljava/lang/Object;

    aput-object v4, v1, v0

    invoke-virtual {v5, v3, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    :goto_0
    return-object v3

    :catch_1
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    return-object v2
.end method

.method private static createNetworkCapabilities()Ljava/lang/Object;
    .locals 8

    const/4 v0, 0x0

    const/4 v1, 0x1

    const/4 v2, 0x0

    :try_start_0
    const-string v3, "android.net.NetworkCapabilities"

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v3, v2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    :try_start_1
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    const-string v5, "addTransportType"

    new-array v6, v1, [Ljava/lang/Class;

    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v7, v6, v0

    invoke-virtual {v4, v5, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-array v6, v1, [Ljava/lang/Object;

    aput-object v5, v6, v0

    invoke-virtual {v4, v3, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-array v6, v1, [Ljava/lang/Object;

    aput-object v5, v6, v0

    invoke-virtual {v4, v3, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v4

    :try_start_2
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    :goto_0
    :try_start_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    const-string v5, "addCapability"

    new-array v6, v1, [Ljava/lang/Class;

    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v7, v6, v0

    invoke-virtual {v4, v5, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    const/16 v5, 0xc

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-array v6, v1, [Ljava/lang/Object;

    aput-object v5, v6, v0

    invoke-virtual {v4, v3, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v5, 0x10

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-array v6, v1, [Ljava/lang/Object;

    aput-object v5, v6, v0

    invoke-virtual {v4, v3, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v5, 0xe

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-array v6, v1, [Ljava/lang/Object;

    aput-object v5, v6, v0

    invoke-virtual {v4, v3, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v5, 0xd

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-array v6, v1, [Ljava/lang/Object;

    aput-object v5, v6, v0

    invoke-virtual {v4, v3, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v5, 0xf

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-array v6, v1, [Ljava/lang/Object;

    aput-object v5, v6, v0

    invoke-virtual {v4, v3, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v5, 0x14

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-array v1, v1, [Ljava/lang/Object;

    aput-object v5, v1, v0

    invoke-virtual {v4, v3, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_1

    :catch_1
    move-exception v0

    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    :goto_1
    return-object v3

    :catch_2
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    return-object v2
.end method

.method private static createNetworkInfo(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .locals 10

    const/4 v0, 0x4

    const/4 v1, 0x3

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x1

    const-class v5, Ljava/lang/String;

    const/4 v6, 0x0

    :try_start_0
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v8, 0x1e

    if-lt v7, v8, :cond_0

    invoke-static {}, Lcom/ninja/engine/ooOO0oOo;->OooO00o()V

    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/ooOO0oOO;->OooO00o(IILjava/lang/String;Ljava/lang/String;)Landroid/net/NetworkInfo;

    move-result-object p0

    sget-object p1, Landroid/net/NetworkInfo$DetailedState;->CONNECTED:Landroid/net/NetworkInfo$DetailedState;

    invoke-static {p0, p1, v6, v6}, Lcom/ninja/engine/ooOO0oO;->OooO00o(Landroid/net/NetworkInfo;Landroid/net/NetworkInfo$DetailedState;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    goto :goto_0

    :cond_0
    :try_start_1
    const-string v7, "android.net.NetworkInfo"

    invoke-static {v7}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v7

    new-array v8, v0, [Ljava/lang/Class;

    sget-object v9, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v9, v8, v3

    aput-object v9, v8, v4

    aput-object v5, v8, v2

    aput-object v5, v8, v1

    invoke-virtual {v7, v8}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v8

    invoke-virtual {v8, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    new-array v0, v0, [Ljava/lang/Object;

    aput-object p0, v0, v3

    aput-object p1, v0, v4

    aput-object p2, v0, v2

    aput-object p3, v0, v1

    invoke-virtual {v8, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    const-string p1, "setDetailedState"

    new-array p2, v1, [Ljava/lang/Class;

    const-class p3, Landroid/net/NetworkInfo$DetailedState;

    aput-object p3, p2, v3

    aput-object v5, p2, v4

    aput-object v5, p2, v2

    invoke-virtual {v7, p1, p2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    new-array p2, v1, [Ljava/lang/Object;

    sget-object p3, Landroid/net/NetworkInfo$DetailedState;->CONNECTED:Landroid/net/NetworkInfo$DetailedState;

    aput-object p3, p2, v3

    aput-object v6, p2, v4

    aput-object v6, p2, v2

    invoke-virtual {p1, p0, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    return-object p0

    :catch_1
    move-exception p0

    :try_start_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-object v6

    :goto_0
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    return-object v6
.end method

.method private static createNetworkInfoArray()Ljava/lang/Object;
    .locals 15

    const/4 v0, 0x4

    const/4 v1, 0x3

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    const-class v5, Ljava/lang/String;

    :try_start_0
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/16 v7, 0x1e

    const-string v8, "MOBILE"

    const-string v9, "WIFI"

    const-string v10, ""

    const/4 v11, 0x0

    if-lt v6, v7, :cond_0

    :try_start_1
    invoke-static {}, Lcom/ninja/engine/ooOO0oOo;->OooO00o()V

    invoke-static {v3, v4, v9, v10}, Lcom/ninja/engine/ooOO0oOO;->OooO00o(IILjava/lang/String;Ljava/lang/String;)Landroid/net/NetworkInfo;

    move-result-object v0

    sget-object v1, Landroid/net/NetworkInfo$DetailedState;->CONNECTED:Landroid/net/NetworkInfo$DetailedState;

    invoke-static {v0, v1, v11, v11}, Lcom/ninja/engine/ooOO0oO;->OooO00o(Landroid/net/NetworkInfo;Landroid/net/NetworkInfo$DetailedState;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Lcom/ninja/engine/ooOO0oOo;->OooO00o()V

    invoke-static {v4, v4, v8, v10}, Lcom/ninja/engine/ooOO0oOO;->OooO00o(IILjava/lang/String;Ljava/lang/String;)Landroid/net/NetworkInfo;

    move-result-object v5

    invoke-static {v5, v1, v11, v11}, Lcom/ninja/engine/ooOO0oO;->OooO00o(Landroid/net/NetworkInfo;Landroid/net/NetworkInfo$DetailedState;Ljava/lang/String;Ljava/lang/String;)V

    new-array v1, v2, [Landroid/net/NetworkInfo;

    aput-object v0, v1, v4

    aput-object v5, v1, v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object v1

    :catch_0
    move-exception v0

    goto/16 :goto_0

    :cond_0
    :try_start_2
    const-string v6, "android.net.NetworkInfo"

    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    new-array v7, v0, [Ljava/lang/Class;

    sget-object v12, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v12, v7, v4

    aput-object v12, v7, v3

    aput-object v5, v7, v2

    aput-object v5, v7, v1

    invoke-virtual {v6, v7}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v7

    invoke-virtual {v7, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    new-array v14, v0, [Ljava/lang/Object;

    aput-object v12, v14, v4

    aput-object v13, v14, v3

    aput-object v9, v14, v2

    aput-object v10, v14, v1

    invoke-virtual {v7, v14}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    const-string v12, "setDetailedState"

    new-array v13, v1, [Ljava/lang/Class;

    const-class v14, Landroid/net/NetworkInfo$DetailedState;

    aput-object v14, v13, v4

    aput-object v5, v13, v3

    aput-object v5, v13, v2

    invoke-virtual {v6, v12, v13}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    sget-object v12, Landroid/net/NetworkInfo$DetailedState;->CONNECTED:Landroid/net/NetworkInfo$DetailedState;

    new-array v13, v1, [Ljava/lang/Object;

    aput-object v12, v13, v4

    aput-object v11, v13, v3

    aput-object v11, v13, v2

    invoke-virtual {v5, v9, v13}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    new-array v0, v0, [Ljava/lang/Object;

    aput-object v13, v0, v4

    aput-object v14, v0, v3

    aput-object v8, v0, v2

    aput-object v10, v0, v1

    invoke-virtual {v7, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    new-array v1, v1, [Ljava/lang/Object;

    aput-object v12, v1, v4

    aput-object v11, v1, v3

    aput-object v11, v1, v2

    invoke-virtual {v5, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v6, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/Object;

    invoke-static {v1, v4, v9}, Ljava/lang/reflect/Array;->set(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-static {v1, v3, v0}, Ljava/lang/reflect/Array;->set(Ljava/lang/Object;ILjava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    return-object v1

    :catch_1
    move-exception v0

    :try_start_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    new-array v0, v4, [Ljava/lang/Object;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    return-object v0

    :goto_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    new-array v0, v4, [Ljava/lang/Object;

    return-object v0
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x0

    const-class v2, Lcom/ninja/engine/OooO0oo;

    invoke-static {v2, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/OooO0oo;

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v1

    const-string v2, "connectivity"

    invoke-interface {v1, v2}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ninja/engine/OooO0oo;->asInterface(Landroid/os/IBinder;)Landroid/os/IInterface;

    move-result-object v0

    return-object v0
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    const-string p1, "connectivity"

    invoke-virtual {p0, p1}, Lcom/app/framework/fake/hook/BinderInvocationStub;->replaceSystemService(Ljava/lang/String;)V

    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
