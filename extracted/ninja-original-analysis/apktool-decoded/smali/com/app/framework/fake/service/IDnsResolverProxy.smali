.class public Lcom/app/framework/fake/service/IDnsResolverProxy;
.super Lcom/app/framework/fake/hook/BinderInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/IDnsResolverProxy$GetDnsResolverStats;,
        Lcom/app/framework/fake/service/IDnsResolverProxy$SetDnsQueryTimeout;,
        Lcom/app/framework/fake/service/IDnsResolverProxy$IsNetworkValidated;,
        Lcom/app/framework/fake/service/IDnsResolverProxy$SetDnsServersForNetwork;,
        Lcom/app/framework/fake/service/IDnsResolverProxy$SetPrivateDnsConfiguration;,
        Lcom/app/framework/fake/service/IDnsResolverProxy$ResolveDns;
    }
.end annotation


# static fields
.field public static final DNS_RESOLVER_SERVICE:Ljava/lang/String; = "dnsresolver"

.field public static final TAG:Ljava/lang/String; = "IDnsResolverProxy"


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v0

    const-string v1, "dnsresolver"

    invoke-interface {v0, v1}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/fake/hook/BinderInvocationStub;-><init>(Landroid/os/IBinder;)V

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

    :try_start_0
    const-string p1, "dnsresolver"

    invoke-virtual {p0, p1}, Lcom/app/framework/fake/hook/BinderInvocationStub;->replaceSystemService(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
