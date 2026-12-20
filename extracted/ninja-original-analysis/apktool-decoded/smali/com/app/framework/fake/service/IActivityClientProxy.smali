.class public Lcom/app/framework/fake/service/IActivityClientProxy;
.super Lcom/app/framework/fake/hook/ClassInvocationStub;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ScanClass;
    value = {
        Lcom/app/framework/fake/service/ActivityManagerCommonProxy;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/IActivityClientProxy$SetTaskDescription;,
        Lcom/app/framework/fake/service/IActivityClientProxy$ActivityDestroyed;,
        Lcom/app/framework/fake/service/IActivityClientProxy$ActivityResumed;,
        Lcom/app/framework/fake/service/IActivityClientProxy$FinishActivity;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "IActivityClientProxy"


# instance fields
.field private final who:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;-><init>()V

    iput-object p1, p0, Lcom/app/framework/fake/service/IActivityClientProxy;->who:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public getProxyInvocation()Ljava/lang/Object;
    .locals 1

    invoke-super {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->getProxyInvocation()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public getWho()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/app/framework/fake/service/IActivityClientProxy;->who:Ljava/lang/Object;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-class v0, Lcom/ninja/engine/hN;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/hN;

    invoke-interface {v0}, Lcom/ninja/engine/hN;->getInstance()Ljava/lang/Object;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/QM;

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/QM;

    invoke-interface {v0}, Lcom/ninja/engine/QM;->INTERFACE_SINGLETON()Ljava/lang/Object;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/UD;

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/UD;

    invoke-interface {v0}, Lcom/ninja/engine/UD;->get()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    const-class p1, Lcom/ninja/engine/hN;

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/hN;

    invoke-interface {p1}, Lcom/ninja/engine/hN;->getInstance()Ljava/lang/Object;

    move-result-object p1

    const-class v0, Lcom/ninja/engine/QM;

    invoke-static {v0, p1, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/QM;

    invoke-interface {p1}, Lcom/ninja/engine/QM;->INTERFACE_SINGLETON()Ljava/lang/Object;

    move-result-object p1

    const-class v0, Lcom/ninja/engine/UD;

    invoke-static {v0, p1, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/UD;

    invoke-interface {p1, p2}, Lcom/ninja/engine/UD;->_set_mInstance(Ljava/lang/Object;)V

    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public onlyProxy(Z)V
    .locals 0

    invoke-super {p0, p1}, Lcom/app/framework/fake/hook/ClassInvocationStub;->onlyProxy(Z)V

    return-void
.end method
