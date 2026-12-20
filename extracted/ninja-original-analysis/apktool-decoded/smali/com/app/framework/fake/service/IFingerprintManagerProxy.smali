.class public Lcom/app/framework/fake/service/IFingerprintManagerProxy;
.super Lcom/app/framework/fake/hook/BinderInvocationStub;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v0

    const-string v1, "fingerprint"

    invoke-interface {v0, v1}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/fake/hook/BinderInvocationStub;-><init>(Landroid/os/IBinder;)V

    return-void
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x0

    const-class v2, Lcom/ninja/engine/KO;

    invoke-static {v2, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/KO;

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v1

    const-string v2, "fingerprint"

    invoke-interface {v1, v2}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ninja/engine/KO;->asInterface(Landroid/os/IBinder;)Landroid/os/IInterface;

    move-result-object v0

    return-object v0
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    const-string p1, "fingerprint"

    invoke-virtual {p0, p1}, Lcom/app/framework/fake/hook/BinderInvocationStub;->replaceSystemService(Ljava/lang/String;)V

    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public onBindMethod()V
    .locals 2

    invoke-super {p0}, Lcom/app/framework/fake/hook/BinderInvocationStub;->onBindMethod()V

    new-instance v0, Lcom/app/framework/fake/service/base/PkgMethodProxy;

    const-string v1, "isHardwareDetected"

    invoke-direct {v0, v1}, Lcom/app/framework/fake/service/base/PkgMethodProxy;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/PkgMethodProxy;

    const-string v1, "hasEnrolledFingerprints"

    invoke-direct {v0, v1}, Lcom/app/framework/fake/service/base/PkgMethodProxy;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/PkgMethodProxy;

    const-string v1, "authenticate"

    invoke-direct {v0, v1}, Lcom/app/framework/fake/service/base/PkgMethodProxy;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/PkgMethodProxy;

    const-string v1, "cancelAuthentication"

    invoke-direct {v0, v1}, Lcom/app/framework/fake/service/base/PkgMethodProxy;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/PkgMethodProxy;

    const-string v1, "getEnrolledFingerprints"

    invoke-direct {v0, v1}, Lcom/app/framework/fake/service/base/PkgMethodProxy;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    new-instance v0, Lcom/app/framework/fake/service/base/PkgMethodProxy;

    const-string v1, "getAuthenticatorId"

    invoke-direct {v0, v1}, Lcom/app/framework/fake/service/base/PkgMethodProxy;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->addMethodHook(Lcom/app/framework/fake/hook/MethodHook;)V

    return-void
.end method
