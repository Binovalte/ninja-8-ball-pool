.class public Lcom/app/framework/fake/service/VpnCommonProxy$establishVpn;
.super Lcom/app/framework/fake/hook/MethodHook;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ProxyMethod;
    value = "establishVpn"
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/fake/service/VpnCommonProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "establishVpn"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/MethodHook;-><init>()V

    return-void
.end method

.method private handlePackage(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lcom/app/framework/app/BActivityThread;->getAppPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getHostPkg()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    return-void
.end method


# virtual methods
.method public hook(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    const/4 v0, 0x0

    aget-object v1, p3, v0

    const-class v2, Lcom/ninja/engine/nR;

    invoke-static {v2, v1, v0}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/nR;

    const-class v1, Lcom/app/framework/proxy/ProxyVpnService;

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ninja/engine/nR;->_set_user(Ljava/lang/Object;)V

    invoke-interface {v0}, Lcom/ninja/engine/nR;->allowedApplications()Ljava/util/List;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/app/framework/fake/service/VpnCommonProxy$establishVpn;->handlePackage(Ljava/util/List;)V

    invoke-interface {v0}, Lcom/ninja/engine/nR;->disallowedApplications()Ljava/util/List;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/fake/service/VpnCommonProxy$establishVpn;->handlePackage(Ljava/util/List;)V

    invoke-virtual {p2, p1, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
