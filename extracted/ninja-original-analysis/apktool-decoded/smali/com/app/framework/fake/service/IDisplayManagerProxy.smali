.class public Lcom/app/framework/fake/service/IDisplayManagerProxy;
.super Lcom/app/framework/fake/hook/ClassInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/IDisplayManagerProxy$CreateVirtualDisplay;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;-><init>()V

    return-void
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 3

    const-class v0, Lcom/ninja/engine/pT;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/pT;

    invoke-interface {v0}, Lcom/ninja/engine/pT;->getInstance()Ljava/lang/Object;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/YS;

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/YS;

    invoke-interface {v0}, Lcom/ninja/engine/YS;->mDm()Landroid/os/IInterface;

    move-result-object v0

    return-object v0
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    const-class p1, Lcom/ninja/engine/pT;

    const/4 p2, 0x0

    const/4 v0, 0x0

    invoke-static {p1, p2, v0}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/pT;

    invoke-interface {p1}, Lcom/ninja/engine/pT;->getInstance()Ljava/lang/Object;

    move-result-object p1

    const-class p2, Lcom/ninja/engine/YS;

    invoke-static {p2, p1, v0}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/YS;

    invoke-virtual {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->getProxyInvocation()Ljava/lang/Object;

    move-result-object p2

    invoke-interface {p1, p2}, Lcom/ninja/engine/YS;->_set_mDm(Ljava/lang/Object;)V

    return-void
.end method

.method public isBadEnv()Z
    .locals 3

    const-class v0, Lcom/ninja/engine/pT;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/pT;

    invoke-interface {v0}, Lcom/ninja/engine/pT;->getInstance()Ljava/lang/Object;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/YS;

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/YS;

    invoke-interface {v0}, Lcom/ninja/engine/YS;->mDm()Landroid/os/IInterface;

    move-result-object v0

    invoke-virtual {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->getProxyInvocation()Ljava/lang/Object;

    move-result-object v1

    if-eq v0, v1, :cond_0

    const/4 v2, 0x1

    :cond_0
    return v2
.end method
